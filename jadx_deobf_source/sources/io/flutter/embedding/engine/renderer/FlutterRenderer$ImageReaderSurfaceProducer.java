package io.flutter.embedding.engine.renderer;

import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.view.Surface;
import io.flutter.view.InterfaceC1519n;
import io.flutter.view.InterfaceC1520o;
import io.flutter.view.TextureRegistry$ImageConsumer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p008C.AbstractC0079c;

/* JADX INFO: loaded from: classes.dex */
final class FlutterRenderer$ImageReaderSurfaceProducer implements TextureRegistry$SurfaceProducer, TextureRegistry$ImageConsumer, InterfaceC1519n {
    private static final boolean CLEANUP_ON_MEMORY_PRESSURE = true;
    private static final int MAX_DEQUEUED_IMAGES = 2;
    private static final int MAX_IMAGES = 7;
    private static final String TAG = "ImageReaderSurfaceProducer";
    private static final boolean VERBOSE_LOGS = false;
    private static final boolean trimOnMemoryPressure = true;
    InterfaceC1520o callback;

    /* JADX INFO: renamed from: id */
    private final long f3894id;
    private boolean released;
    final /* synthetic */ C1461j this$0;
    private boolean ignoringFence = VERBOSE_LOGS;
    private int requestedWidth = 1;
    private int requestedHeight = 1;
    private boolean createNewReader = true;
    boolean notifiedDestroy = VERBOSE_LOGS;
    private long lastDequeueTime = 0;
    private long lastQueueTime = 0;
    private long lastScheduleTime = 0;
    private int numTrims = 0;
    private final Object lock = new Object();
    private final ArrayDeque<C1456e> imageReaderQueue = new ArrayDeque<>();
    private final HashMap<ImageReader, C1456e> perImageReaders = new HashMap<>();
    private ArrayList<C1454c> lastDequeuedImage = new ArrayList<>();
    private C1456e lastReaderDequeuedFrom = null;

    public FlutterRenderer$ImageReaderSurfaceProducer(C1461j c1461j, long j3) {
        this.this$0 = c1461j;
        this.f3894id = j3;
    }

    private void cleanup() {
        synchronized (this.lock) {
            try {
                for (C1456e c1456e : this.perImageReaders.values()) {
                    if (this.lastReaderDequeuedFrom == c1456e) {
                        this.lastReaderDequeuedFrom = null;
                    }
                    c1456e.f3906c = true;
                    c1456e.f3904a.close();
                    c1456e.f3905b.clear();
                }
                this.perImageReaders.clear();
                if (this.lastDequeuedImage.size() > 0) {
                    Iterator<C1454c> it = this.lastDequeuedImage.iterator();
                    while (it.hasNext()) {
                        it.next().f3901a.close();
                    }
                    this.lastDequeuedImage.clear();
                }
                C1456e c1456e2 = this.lastReaderDequeuedFrom;
                if (c1456e2 != null) {
                    c1456e2.f3906c = true;
                    c1456e2.f3904a.close();
                    c1456e2.f3905b.clear();
                    this.lastReaderDequeuedFrom = null;
                }
                this.imageReaderQueue.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private ImageReader createImageReader29() {
        return ImageReader.newInstance(this.requestedWidth, this.requestedHeight, 34, 7, 256L);
    }

    private ImageReader createImageReader33() {
        AbstractC0079c.m305h();
        ImageReader.Builder builderM300c = AbstractC0079c.m300c(this.requestedWidth, this.requestedHeight);
        builderM300c.setMaxImages(7);
        builderM300c.setImageFormat(34);
        builderM300c.setUsage(256L);
        return builderM300c.build();
    }

    private C1456e getActiveReader() {
        synchronized (this.lock) {
            try {
                if (!this.createNewReader) {
                    C1456e c1456ePeekLast = this.imageReaderQueue.peekLast();
                    if (c1456ePeekLast.f3904a.getSurface().isValid()) {
                        return c1456ePeekLast;
                    }
                }
                this.createNewReader = VERBOSE_LOGS;
                return getOrCreatePerImageReader(createImageReader());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private C1456e getOrCreatePerImageReader(ImageReader imageReader) {
        C1456e c1456e = this.perImageReaders.get(imageReader);
        if (c1456e != null) {
            return c1456e;
        }
        C1456e c1456eCreatePerImageReader = createPerImageReader(imageReader);
        this.perImageReaders.put(imageReader, c1456eCreatePerImageReader);
        this.imageReaderQueue.add(c1456eCreatePerImageReader);
        return c1456eCreatePerImageReader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$dequeueImage$0() {
        if (this.released) {
            return;
        }
        this.this$0.f3934a.scheduleFrame();
    }

    private void maybeWaitOnFence(Image image) {
        if (image == null || this.ignoringFence) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            waitOnFence(image);
        } else {
            this.ignoringFence = true;
        }
    }

    private void releaseInternal() {
        cleanup();
        this.released = true;
        this.this$0.m3091h(this);
        this.this$0.f3940g.remove(this);
    }

    private void waitOnFence(Image image) {
        try {
            image.getFence().awaitForever();
        } catch (IOException unused) {
        }
    }

    @Override // io.flutter.view.TextureRegistry$ImageConsumer
    public Image acquireLatestImage() {
        C1454c c1454cDequeueImage = dequeueImage();
        if (c1454cDequeueImage == null) {
            return null;
        }
        Image image = c1454cDequeueImage.f3901a;
        maybeWaitOnFence(image);
        return image;
    }

    public ImageReader createImageReader() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            return createImageReader33();
        }
        if (i3 >= 29) {
            return createImageReader29();
        }
        throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
    }

    public C1456e createPerImageReader(ImageReader imageReader) {
        return new C1456e(this, imageReader);
    }

    public double deltaMillis(long j3) {
        return j3 / 1000000.0d;
    }

    public C1454c dequeueImage() {
        C1454c c1454c;
        boolean z3;
        synchronized (this.lock) {
            try {
                Iterator<C1456e> it = this.imageReaderQueue.iterator();
                c1454c = null;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    z3 = VERBOSE_LOGS;
                    if (!zHasNext) {
                        break;
                    }
                    C1456e next = it.next();
                    ArrayDeque arrayDeque = next.f3905b;
                    C1454c c1454c2 = arrayDeque.isEmpty() ? null : (C1454c) arrayDeque.removeFirst();
                    if (c1454c2 == null) {
                        c1454c = c1454c2;
                    } else {
                        while (this.lastDequeuedImage.size() > 2) {
                            this.lastDequeuedImage.remove(0).f3901a.close();
                        }
                        this.lastDequeuedImage.add(c1454c2);
                        this.lastReaderDequeuedFrom = next;
                        c1454c = c1454c2;
                    }
                }
                pruneImageReaderQueue();
                Iterator<C1456e> it2 = this.imageReaderQueue.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (!it2.next().f3905b.isEmpty()) {
                        z3 = true;
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z3) {
            this.this$0.f3938e.post(new RunnableC1453b(this, 0));
        }
        return c1454c;
    }

    public void disableFenceForTest() {
        this.ignoringFence = true;
    }

    public void finalize() throws Throwable {
        try {
            if (this.released) {
                return;
            }
            releaseInternal();
            C1461j c1461j = this.this$0;
            c1461j.f3938e.post(new RunnableC1459h(this.f3894id, c1461j.f3934a));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public Surface getForcedNewSurface() {
        this.createNewReader = true;
        return getSurface();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public int getHeight() {
        return this.requestedHeight;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public Surface getSurface() {
        return getActiveReader().f3904a.getSurface();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public int getWidth() {
        return this.requestedWidth;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public boolean handlesCropAndRotation() {
        return VERBOSE_LOGS;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    /* JADX INFO: renamed from: id */
    public long mo3081id() {
        return this.f3894id;
    }

    public int numImageReaders() {
        int size;
        synchronized (this.lock) {
            size = this.imageReaderQueue.size();
        }
        return size;
    }

    public int numImages() {
        int size;
        synchronized (this.lock) {
            try {
                Iterator<C1456e> it = this.imageReaderQueue.iterator();
                size = 0;
                while (it.hasNext()) {
                    size += it.next().f3905b.size();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return size;
    }

    public int numTrims() {
        int i3;
        synchronized (this.lock) {
            i3 = this.numTrims;
        }
        return i3;
    }

    public void onImage(ImageReader imageReader, Image image) {
        C1454c c1454c;
        synchronized (this.lock) {
            C1456e orCreatePerImageReader = getOrCreatePerImageReader(imageReader);
            if (orCreatePerImageReader.f3906c) {
                c1454c = null;
            } else {
                FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = orCreatePerImageReader.f3907d;
                System.nanoTime();
                C1454c c1454c2 = new C1454c(flutterRenderer$ImageReaderSurfaceProducer, image);
                ArrayDeque arrayDeque = orCreatePerImageReader.f3905b;
                arrayDeque.add(c1454c2);
                while (arrayDeque.size() > 2) {
                    ((C1454c) arrayDeque.removeFirst()).f3901a.close();
                }
                c1454c = c1454c2;
            }
        }
        if (c1454c == null) {
            return;
        }
        this.this$0.f3934a.scheduleFrame();
    }

    @Override // io.flutter.view.InterfaceC1519n
    public void onTrimMemory(int i3) {
        if (i3 < 40) {
            return;
        }
        synchronized (this.lock) {
            this.numTrims++;
        }
        cleanup();
        this.createNewReader = true;
    }

    public int pendingDequeuedImages() {
        return this.lastDequeuedImage.size();
    }

    public void pruneImageReaderQueue() {
        C1456e c1456ePeekFirst;
        while (this.imageReaderQueue.size() > 1 && (c1456ePeekFirst = this.imageReaderQueue.peekFirst()) != null) {
            ArrayDeque arrayDeque = c1456ePeekFirst.f3905b;
            if (!arrayDeque.isEmpty() || c1456ePeekFirst.f3907d.lastReaderDequeuedFrom == c1456ePeekFirst) {
                return;
            }
            this.imageReaderQueue.removeFirst();
            HashMap<ImageReader, C1456e> map = this.perImageReaders;
            ImageReader imageReader = c1456ePeekFirst.f3904a;
            map.remove(imageReader);
            c1456ePeekFirst.f3906c = true;
            imageReader.close();
            arrayDeque.clear();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public void release() {
        if (this.released) {
            return;
        }
        releaseInternal();
        C1461j c1461j = this.this$0;
        c1461j.f3934a.unregisterTexture(this.f3894id);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public void scheduleFrame() {
        this.this$0.f3934a.scheduleFrame();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public void setCallback(InterfaceC1520o interfaceC1520o) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public void setSize(int i3, int i4) {
        int iMax = Math.max(1, i3);
        int iMax2 = Math.max(1, i4);
        if (this.requestedWidth == iMax && this.requestedHeight == iMax2) {
            return;
        }
        this.createNewReader = true;
        this.requestedHeight = iMax2;
        this.requestedWidth = iMax;
    }
}
