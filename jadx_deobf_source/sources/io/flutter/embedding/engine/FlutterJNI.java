package io.flutter.embedding.engine;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.util.Size;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.View;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.C1461j;
import io.flutter.embedding.engine.renderer.InterfaceC1462k;
import io.flutter.embedding.engine.renderer.SurfaceTextureWrapper;
import io.flutter.plugin.platform.AbstractC1493o;
import io.flutter.plugin.platform.C1481c;
import io.flutter.plugin.platform.C1494p;
import io.flutter.plugin.platform.C1495q;
import io.flutter.plugin.platform.InterfaceC1485g;
import io.flutter.plugin.platform.ViewOnFocusChangeListenerC1489k;
import io.flutter.view.C1506a;
import io.flutter.view.C1510e;
import io.flutter.view.C1512g;
import io.flutter.view.C1523r;
import io.flutter.view.ChoreographerFrameCallbackC1522q;
import io.flutter.view.EnumC1509d;
import io.flutter.view.FlutterCallbackInformation;
import io.flutter.view.TextureRegistry$ImageConsumer;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p003A2.AbstractC0010h;
import p004B.AbstractC0032J;
import p004B.C0050c;
import p024G0.C0214f;
import p028H0.C0248b;
import p033I1.C0271C;
import p033I1.RunnableC0272D;
import p066R1.C0661h;
import p066R1.C0667n;
import p066R1.C0668o;
import p069S1.InterfaceC0703b;
import p069S1.InterfaceC0711j;
import p069S1.InterfaceC0712k;
import p073T1.C0767d;
import p073T1.C0769f;
import p073T1.C0773j;
import p073T1.InterfaceC0774k;
import p076U1.InterfaceC0783a;
import p082W1.C0815b;
import p098b2.C1024a;
import p098b2.C1041r;
import p098b2.InterfaceC1029f;
import p102c2.C1053a;
import p128k.AbstractC1664d0;
import p140n0.C1886a;
import p180y1.C2169d;

/* JADX INFO: loaded from: classes.dex */
public class FlutterJNI {
    private static final String TAG = "FlutterJNI";
    private static InterfaceC0712k asyncWaitForVsyncDelegate = null;
    private static float displayDensity = -1.0f;
    private static float displayHeight = -1.0f;
    private static float displayWidth = -1.0f;
    private static boolean initCalled = false;
    private static boolean loadLibraryCalled = false;
    private static boolean prefetchDefaultFontManagerCalled = false;
    private static float refreshRateFPS = 60.0f;
    private static String vmServiceUri;
    private InterfaceC0711j accessibilityDelegate;
    private InterfaceC0783a deferredComponentManager;
    private C1053a localizationPlugin;
    private Long nativeShellHolderId;
    private InterfaceC0774k platformMessageHandler;
    private C1495q platformViewsController;
    private C1494p platformViewsController2;
    private ReentrantReadWriteLock shellHolderLock = new ReentrantReadWriteLock();
    private final Set<InterfaceC0703b> engineLifecycleListeners = new CopyOnWriteArraySet();
    private final Set<InterfaceC1462k> flutterUiDisplayListeners = new CopyOnWriteArraySet();
    private final Looper mainLooper = Looper.getMainLooper();

    private static void asyncWaitForVsync(long j3) {
        InterfaceC0712k interfaceC0712k = asyncWaitForVsyncDelegate;
        if (interfaceC0712k == null) {
            throw new IllegalStateException("An AsyncWaitForVsyncDelegate must be registered with FlutterJNI before asyncWaitForVsync() is invoked.");
        }
        C1506a c1506a = (C1506a) interfaceC0712k;
        c1506a.getClass();
        Choreographer choreographer = Choreographer.getInstance();
        C1523r c1523r = (C1523r) c1506a.f4128a;
        ChoreographerFrameCallbackC1522q choreographerFrameCallbackC1522q = c1523r.f4264c;
        if (choreographerFrameCallbackC1522q != null) {
            choreographerFrameCallbackC1522q.f4258a = j3;
            c1523r.f4264c = null;
        } else {
            choreographerFrameCallbackC1522q = new ChoreographerFrameCallbackC1522q(c1523r, j3);
        }
        choreographer.postFrameCallback(choreographerFrameCallbackC1522q);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [S1.i] */
    public static Bitmap decodeImage(ByteBuffer byteBuffer, final long j3) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                return ImageDecoder.decodeBitmap(ImageDecoder.createSource(byteBuffer), new ImageDecoder.OnHeaderDecodedListener() { // from class: S1.i
                    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                        FlutterJNI.lambda$decodeImage$1(j3, imageDecoder, imageInfo, source);
                    }
                });
            } catch (IOException e) {
                Log.e(TAG, "Failed to decode image", e);
            }
        }
        return null;
    }

    private void ensureAttachedToNative() {
        if (this.nativeShellHolderId == null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is not attached to native.");
        }
    }

    private void ensureNotAttachedToNative() {
        if (this.nativeShellHolderId != null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is attached to native.");
        }
    }

    private void ensureRunningOnMainThread() {
        if (Looper.myLooper() == this.mainLooper) {
            return;
        }
        throw new RuntimeException("Methods marked with @UiThread must be executed on the main thread. Current thread: " + Thread.currentThread().getName());
    }

    public static String getVMServiceUri() {
        return vmServiceUri;
    }

    private void handlePlatformMessageResponse(int i3, ByteBuffer byteBuffer) {
        InterfaceC1029f interfaceC1029f;
        InterfaceC0774k interfaceC0774k = this.platformMessageHandler;
        if (interfaceC0774k == null || (interfaceC1029f = (InterfaceC1029f) ((C0773j) interfaceC0774k).f1920k.remove(Integer.valueOf(i3))) == null) {
            return;
        }
        try {
            interfaceC1029f.mo1254a(byteBuffer);
            if (byteBuffer == null || !byteBuffer.isDirect()) {
                return;
            }
            byteBuffer.limit(0);
        } catch (Error e) {
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread.getUncaughtExceptionHandler() == null) {
                throw e;
            }
            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, e);
        } catch (Exception e3) {
            Log.e("DartMessenger", "Uncaught exception in binary message reply handler", e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$decodeImage$1(long j3, ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
        imageDecoder.setAllocator(1);
        Size size = imageInfo.getSize();
        nativeImageHeaderCallback(j3, size.getWidth(), size.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadLibrary$0(String str) {
    }

    private native long nativeAttach(FlutterJNI flutterJNI);

    private native void nativeCleanupMessageData(long j3);

    private native void nativeDeferredComponentInstallFailure(int i3, String str, boolean z3);

    private native void nativeDestroy(long j3);

    private native void nativeDispatchEmptyPlatformMessage(long j3, String str, int i3);

    private native void nativeDispatchPlatformMessage(long j3, String str, ByteBuffer byteBuffer, int i3, int i4);

    private native void nativeDispatchPointerDataPacket(long j3, ByteBuffer byteBuffer, int i3);

    private native void nativeDispatchSemanticsAction(long j3, int i3, int i4, ByteBuffer byteBuffer, int i5);

    private native boolean nativeFlutterTextUtilsIsEmoji(int i3);

    private native boolean nativeFlutterTextUtilsIsEmojiModifier(int i3);

    private native boolean nativeFlutterTextUtilsIsEmojiModifierBase(int i3);

    private native boolean nativeFlutterTextUtilsIsRegionalIndicator(int i3);

    private native boolean nativeFlutterTextUtilsIsVariationSelector(int i3);

    private native Bitmap nativeGetBitmap(long j3);

    private native boolean nativeGetIsSoftwareRenderingEnabled();

    public static native void nativeImageHeaderCallback(long j3, int i3, int i4);

    private static native void nativeInit(Context context, String[] strArr, String str, String str2, String str3, long j3, int i3);

    private native void nativeInvokePlatformMessageEmptyResponseCallback(long j3, int i3);

    private native void nativeInvokePlatformMessageResponseCallback(long j3, int i3, ByteBuffer byteBuffer, int i4);

    private native boolean nativeIsSurfaceControlEnabled(long j3);

    private native void nativeLoadDartDeferredLibrary(long j3, int i3, String[] strArr);

    @Deprecated
    public static native FlutterCallbackInformation nativeLookupCallbackInformation(long j3);

    private native void nativeMarkTextureFrameAvailable(long j3, long j4);

    private native void nativeNotifyLowMemoryWarning(long j3);

    private native void nativeOnVsync(long j3, long j4, long j5);

    private static native void nativePrefetchDefaultFontManager();

    private native void nativeRegisterImageTexture(long j3, long j4, WeakReference<TextureRegistry$ImageConsumer> weakReference, boolean z3);

    private native void nativeRegisterTexture(long j3, long j4, WeakReference<SurfaceTextureWrapper> weakReference);

    private native void nativeRunBundleAndSnapshotFromLibrary(long j3, String str, String str2, String str3, AssetManager assetManager, List<String> list, long j4);

    private native void nativeScheduleFrame(long j3);

    private native void nativeSetAccessibilityFeatures(long j3, int i3);

    private native void nativeSetSemanticsEnabled(long j3, boolean z3);

    private native void nativeSetViewportMetrics(long j3, float f2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int[] iArr, int[] iArr2, int[] iArr3);

    private native FlutterJNI nativeSpawn(long j3, String str, String str2, String str3, List<String> list, long j4);

    private native void nativeSurfaceChanged(long j3, int i3, int i4);

    private native void nativeSurfaceCreated(long j3, Surface surface);

    private native void nativeSurfaceDestroyed(long j3);

    private native void nativeSurfaceWindowChanged(long j3, Surface surface);

    private native void nativeUnregisterTexture(long j3, long j4);

    private native void nativeUpdateDisplayMetrics(long j3);

    private native void nativeUpdateJavaAssetManager(long j3, AssetManager assetManager, String str);

    private native void nativeUpdateRefreshRate(float f2);

    private void onPreEngineRestart() {
        Iterator<InterfaceC0703b> it = this.engineLifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().mo1323a();
        }
    }

    private void setApplicationLocale(String str) {
        ensureRunningOnMainThread();
        InterfaceC0711j interfaceC0711j = this.accessibilityDelegate;
        if (interfaceC0711j != null) {
            ((C1512g) ((C1506a) interfaceC0711j).f4128a).f4230m = str;
        }
    }

    private void updateCustomAccessibilityActions(ByteBuffer byteBuffer, String[] strArr) {
        ensureRunningOnMainThread();
        InterfaceC0711j interfaceC0711j = this.accessibilityDelegate;
        if (interfaceC0711j != null) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            C1512g c1512g = (C1512g) ((C1506a) interfaceC0711j).f4128a;
            c1512g.getClass();
            while (byteBuffer.hasRemaining()) {
                C1510e c1510eM3225b = c1512g.m3225b(byteBuffer.getInt());
                c1510eM3225b.f4160c = byteBuffer.getInt();
                c1510eM3225b.f4161d = C1512g.m3223d(byteBuffer, strArr);
                c1510eM3225b.f4162e = C1512g.m3223d(byteBuffer, strArr);
            }
        }
    }

    private void updateSemantics(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        ensureRunningOnMainThread();
        InterfaceC0711j interfaceC0711j = this.accessibilityDelegate;
        if (interfaceC0711j != null) {
            ((C1506a) interfaceC0711j).m3185a(byteBuffer, strArr, byteBufferArr);
        }
    }

    public boolean IsSurfaceControlEnabled() {
        return nativeIsSurfaceControlEnabled(this.nativeShellHolderId.longValue());
    }

    public void addEngineLifecycleListener(InterfaceC0703b interfaceC0703b) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.add(interfaceC0703b);
    }

    public void addIsDisplayingFlutterUiListener(InterfaceC1462k interfaceC1462k) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.add(interfaceC1462k);
    }

    public void applyTransactions() {
        C1494p c1494p = this.platformViewsController2;
        if (c1494p == null) {
            throw new RuntimeException("");
        }
        SurfaceControl.Transaction transactionM66e = AbstractC0032J.m66e();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = c1494p.f4064q;
            if (i3 >= arrayList.size()) {
                transactionM66e.apply();
                arrayList.clear();
                return;
            } else {
                transactionM66e = transactionM66e.merge(AbstractC1493o.m3152f(arrayList.get(i3)));
                i3++;
            }
        }
    }

    public void attachToNative() {
        ensureRunningOnMainThread();
        ensureNotAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeShellHolderId = Long.valueOf(performNativeAttach(this));
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void cleanupMessageData(long j3) {
        nativeCleanupMessageData(j3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0134, code lost:
    
        r4 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x013c, code lost:
    
        if (r4.hasNext() == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x013e, code lost:
    
        r5 = (java.util.Locale) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0150, code lost:
    
        if (r3.getLanguage().equals(r5.toLanguageTag()) == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0153, code lost:
    
        r4 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x015b, code lost:
    
        if (r4.hasNext() == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x015d, code lost:
    
        r5 = (java.util.Locale) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x016f, code lost:
    
        if (r3.getLanguage().equals(r5.getLanguage()) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0172, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String[] computePlatformResolvedLocale(java.lang.String[] r10) {
        /*
            Method dump skipped, instruction units count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.FlutterJNI.computePlatformResolvedLocale(java.lang.String[]):java.lang.String[]");
    }

    public FlutterOverlaySurface createOverlaySurface() {
        ensureRunningOnMainThread();
        C1495q c1495q = this.platformViewsController;
        if (c1495q == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        C1481c c1481c = new C1481c(c1495q.f4075i.getContext(), c1495q.f4075i.getWidth(), c1495q.f4075i.getHeight(), 2);
        c1481c.f4024l = c1495q.f4080n;
        int i3 = c1495q.f4087u;
        c1495q.f4087u = i3 + 1;
        c1495q.f4085s.put(i3, c1481c);
        return new FlutterOverlaySurface(i3, c1481c.getSurface());
    }

    public FlutterOverlaySurface createOverlaySurface2() {
        C1494p c1494p = this.platformViewsController2;
        if (c1494p == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        if (c1494p.f4066s == null) {
            SurfaceControl.Builder builderM3151e = AbstractC1493o.m3151e();
            builderM3151e.setBufferSize(c1494p.f4056i.getWidth(), c1494p.f4056i.getHeight());
            builderM3151e.setFormat(1);
            builderM3151e.setName("Flutter Overlay Surface");
            builderM3151e.setOpaque(false);
            builderM3151e.setHidden(false);
            SurfaceControl surfaceControlBuild = builderM3151e.build();
            SurfaceControl.Transaction transactionBuildReparentTransaction = c1494p.f4056i.getRootSurfaceControl().buildReparentTransaction(surfaceControlBuild);
            transactionBuildReparentTransaction.setLayer(surfaceControlBuild, 1000);
            transactionBuildReparentTransaction.apply();
            c1494p.f4066s = AbstractC1493o.m3150d(surfaceControlBuild);
            c1494p.f4067t = surfaceControlBuild;
        }
        return new FlutterOverlaySurface(0, c1494p.f4066s);
    }

    public SurfaceControl.Transaction createTransaction() {
        C1494p c1494p = this.platformViewsController2;
        if (c1494p == null) {
            throw new RuntimeException("");
        }
        SurfaceControl.Transaction transactionM66e = AbstractC0032J.m66e();
        c1494p.f4064q.add(transactionM66e);
        return transactionM66e;
    }

    public void deferredComponentInstallFailure(int i3, String str, boolean z3) {
        ensureRunningOnMainThread();
        nativeDeferredComponentInstallFailure(i3, str, z3);
    }

    public void destroyOverlaySurface2() {
        ensureRunningOnMainThread();
        C1494p c1494p = this.platformViewsController2;
        if (c1494p == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        Surface surface = c1494p.f4066s;
        if (surface != null) {
            surface.release();
            c1494p.f4066s = null;
            c1494p.f4067t = null;
        }
    }

    public void destroyOverlaySurfaces() {
        ensureRunningOnMainThread();
        C1495q c1495q = this.platformViewsController;
        if (c1495q == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        c1495q.m3173d();
    }

    public void detachFromNativeAndReleaseResources() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            nativeDestroy(this.nativeShellHolderId.longValue());
            this.nativeShellHolderId = null;
        } finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void dispatchEmptyPlatformMessage(String str, int i3) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchEmptyPlatformMessage(this.nativeShellHolderId.longValue(), str, i3);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i3);
    }

    public void dispatchPlatformMessage(String str, ByteBuffer byteBuffer, int i3, int i4) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            nativeDispatchPlatformMessage(this.nativeShellHolderId.longValue(), str, byteBuffer, i3, i4);
            return;
        }
        Log.w(TAG, "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + str + ". Response ID: " + i4);
    }

    public void dispatchPointerDataPacket(ByteBuffer byteBuffer, int i3) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchPointerDataPacket(this.nativeShellHolderId.longValue(), byteBuffer, i3);
    }

    public void dispatchSemanticsAction(int i3, EnumC1509d enumC1509d) {
        dispatchSemanticsAction(i3, enumC1509d, null);
    }

    public void endFrame2() {
        C1494p c1494p = this.platformViewsController2;
        if (c1494p == null) {
            throw new RuntimeException("");
        }
        SurfaceControl.Transaction transactionM66e = AbstractC0032J.m66e();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = c1494p.f4065r;
            if (i3 >= arrayList.size()) {
                arrayList.clear();
                c1494p.f4056i.invalidate();
                c1494p.f4056i.getRootSurfaceControl().applyTransactionOnDraw(transactionM66e);
                return;
            }
            transactionM66e = transactionM66e.merge(AbstractC1493o.m3152f(arrayList.get(i3)));
            i3++;
        }
    }

    public Bitmap getBitmap() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        return nativeGetBitmap(this.nativeShellHolderId.longValue());
    }

    public boolean getIsSoftwareRenderingEnabled() {
        return nativeGetIsSoftwareRenderingEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float getScaledFontSize(float r7, int r8) {
        /*
            r6 = this;
            C0.d r0 = p094a2.C0886l.f2205b
            java.lang.Object r1 = r0.f124g
            a2.k r1 = (p094a2.C0885k) r1
            java.lang.Object r2 = r0.f125h
            java.util.concurrent.ConcurrentLinkedQueue r2 = (java.util.concurrent.ConcurrentLinkedQueue) r2
            if (r1 != 0) goto L14
            java.lang.Object r1 = r2.poll()
            a2.k r1 = (p094a2.C0885k) r1
            r0.f124g = r1
        L14:
            java.lang.Object r1 = r0.f124g
            a2.k r1 = (p094a2.C0885k) r1
            if (r1 == 0) goto L27
            int r3 = r1.f2203a
            if (r3 >= r8) goto L27
            java.lang.Object r1 = r2.poll()
            a2.k r1 = (p094a2.C0885k) r1
            r0.f124g = r1
            goto L14
        L27:
            r2 = 0
            java.lang.String r3 = "Cannot find config with generation: "
            java.lang.String r4 = "SettingsChannel"
            if (r1 != 0) goto L48
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            java.lang.String r1 = java.lang.String.valueOf(r8)
            r0.append(r1)
            java.lang.String r1 = ", after exhausting the queue."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r4, r0)
        L46:
            r1 = r2
            goto L72
        L48:
            int r5 = r1.f2203a
            if (r5 == r8) goto L72
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            java.lang.String r3 = java.lang.String.valueOf(r8)
            r1.append(r3)
            java.lang.String r3 = ", the oldest config is now: "
            r1.append(r3)
            java.lang.Object r0 = r0.f124g
            a2.k r0 = (p094a2.C0885k) r0
            int r0 = r0.f2203a
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.util.Log.e(r4, r0)
            goto L46
        L72:
            if (r1 != 0) goto L75
            goto L77
        L75:
            android.util.DisplayMetrics r2 = r1.f2204b
        L77:
            if (r2 != 0) goto L98
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "getScaledFontSize called with configurationId "
            r7.<init>(r0)
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r7.append(r8)
            java.lang.String r8 = ", which can't be found."
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "FlutterJNI"
            android.util.Log.e(r8, r7)
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            return r7
        L98:
            r8 = 2
            float r7 = android.util.TypedValue.applyDimension(r8, r7, r2)
            float r8 = r2.density
            float r7 = r7 / r8
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.FlutterJNI.getScaledFontSize(float, int):float");
    }

    public void handlePlatformMessage(String str, ByteBuffer byteBuffer, int i3, long j3) {
        C0769f c0769f;
        boolean z3;
        InterfaceC0774k interfaceC0774k = this.platformMessageHandler;
        if (interfaceC0774k == null) {
            nativeCleanupMessageData(j3);
            return;
        }
        C0773j c0773j = (C0773j) interfaceC0774k;
        synchronized (c0773j.f1918i) {
            try {
                c0769f = (C0769f) c0773j.f1916g.get(str);
                z3 = c0773j.f1919j.get() && c0769f == null;
                if (z3) {
                    if (!c0773j.f1917h.containsKey(str)) {
                        c0773j.f1917h.put(str, new LinkedList());
                    }
                    ((List) c0773j.f1917h.get(str)).add(new C0767d(j3, byteBuffer, i3));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z3) {
            return;
        }
        c0773j.m1406a(str, c0769f, byteBuffer, i3, j3);
    }

    public void hideOverlaySurface2() {
        C1494p c1494p = this.platformViewsController2;
        if (c1494p == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        if (c1494p.f4067t == null) {
            return;
        }
        SurfaceControl.Transaction transactionM66e = AbstractC0032J.m66e();
        transactionM66e.setVisibility(c1494p.f4067t, false);
        transactionM66e.apply();
    }

    public void init(Context context, String[] strArr, String str, String str2, String str3, long j3, int i3) {
        if (initCalled) {
            Log.w(TAG, "FlutterJNI.init called more than once");
        }
        nativeInit(context, strArr, str, str2, str3, j3, i3);
        initCalled = true;
    }

    public void invokePlatformMessageEmptyResponseCallback(int i3) {
        this.shellHolderLock.readLock().lock();
        try {
            if (isAttached()) {
                nativeInvokePlatformMessageEmptyResponseCallback(this.nativeShellHolderId.longValue(), i3);
            } else {
                Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i3);
            }
            this.shellHolderLock.readLock().unlock();
        } catch (Throwable th) {
            this.shellHolderLock.readLock().unlock();
            throw th;
        }
    }

    public void invokePlatformMessageResponseCallback(int i3, ByteBuffer byteBuffer, int i4) {
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Expected a direct ByteBuffer.");
        }
        this.shellHolderLock.readLock().lock();
        try {
            if (isAttached()) {
                nativeInvokePlatformMessageResponseCallback(this.nativeShellHolderId.longValue(), i3, byteBuffer, i4);
            } else {
                Log.w(TAG, "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + i3);
            }
            this.shellHolderLock.readLock().unlock();
        } catch (Throwable th) {
            this.shellHolderLock.readLock().unlock();
            throw th;
        }
    }

    public boolean isAttached() {
        return this.nativeShellHolderId != null;
    }

    public boolean isCodePointEmoji(int i3) {
        return nativeFlutterTextUtilsIsEmoji(i3);
    }

    public boolean isCodePointEmojiModifier(int i3) {
        return nativeFlutterTextUtilsIsEmojiModifier(i3);
    }

    public boolean isCodePointEmojiModifierBase(int i3) {
        return nativeFlutterTextUtilsIsEmojiModifierBase(i3);
    }

    public boolean isCodePointRegionalIndicator(int i3) {
        return nativeFlutterTextUtilsIsRegionalIndicator(i3);
    }

    public boolean isCodePointVariantSelector(int i3) {
        return nativeFlutterTextUtilsIsVariationSelector(i3);
    }

    public void loadDartDeferredLibrary(int i3, String[] strArr) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeLoadDartDeferredLibrary(this.nativeShellHolderId.longValue(), i3, strArr);
    }

    public void loadLibrary(Context context) throws Throwable {
        C1024a c1024a;
        String[] strArrM615m;
        ZipFile zipFile;
        InputStream inputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (loadLibraryCalled) {
            Log.w(TAG, "FlutterJNI.loadLibrary called more than once");
        }
        C0050c c0050c = new C0050c(12);
        C0271C c0271c = new C0271C(11);
        c0271c.f549i = c0050c;
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        c0271c.m693i("Beginning load of %s...", "flutter");
        C2169d c2169d = (C2169d) c0271c.f547g;
        HashSet hashSet = (HashSet) c0271c.f546f;
        if (hashSet.contains("flutter")) {
            c0271c.m693i("%s already loaded previously!", "flutter");
        } else {
            try {
                c2169d.getClass();
                System.loadLibrary("flutter");
                hashSet.add("flutter");
                c0271c.m693i("%s (%s) was loaded normally!", "flutter", null);
            } catch (UnsatisfiedLinkError e) {
                c0271c.m693i("Loading the library normally failed: %s", Log.getStackTraceString(e));
                c0271c.m693i("%s (%s) was not loaded normally, re-linking...", "flutter", null);
                File fileM690f = c0271c.m690f(context);
                if (!fileM690f.exists()) {
                    File dir = context.getDir("lib", 0);
                    File fileM690f2 = c0271c.m690f(context);
                    c2169d.getClass();
                    File[] fileArrListFiles = dir.listFiles(new C1886a(System.mapLibraryName("flutter")));
                    if (fileArrListFiles != null) {
                        for (File file : fileArrListFiles) {
                            if (!file.getAbsolutePath().equals(fileM690f2.getAbsolutePath())) {
                                file.delete();
                            }
                        }
                    }
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (strArr.length <= 0) {
                        String str = Build.CPU_ABI2;
                        strArr = (str == null || str.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str};
                    }
                    String strMapLibraryName = System.mapLibraryName("flutter");
                    ((C0214f) c0271c.f548h).getClass();
                    try {
                        C1024a c1024aM612j = C0214f.m612j(context, strArr, strMapLibraryName, c0271c);
                        try {
                            if (c1024aM612j == null) {
                                try {
                                    strArrM615m = C0214f.m615m(context, strMapLibraryName);
                                } catch (Exception e3) {
                                    strArrM615m = new String[]{e3.toString()};
                                }
                                StringBuilder sb = new StringBuilder("Could not find '");
                                sb.append(strMapLibraryName);
                                sb.append("'. Looked for: ");
                                sb.append(Arrays.toString(strArr));
                                sb.append(", but only found: ");
                                throw new C0248b(AbstractC1664d0.m3553c(sb, Arrays.toString(strArrM615m), "."));
                            }
                            int i3 = 0;
                            while (true) {
                                int i4 = i3 + 1;
                                zipFile = (ZipFile) c1024aM612j.f2902g;
                                if (i3 < 5) {
                                    c0271c.m693i("Found %s! Extracting...", strMapLibraryName);
                                    try {
                                        if (fileM690f.exists() || fileM690f.createNewFile()) {
                                            try {
                                                inputStream2 = zipFile.getInputStream((ZipEntry) c1024aM612j.f2903h);
                                            } catch (FileNotFoundException unused) {
                                                inputStream2 = null;
                                            } catch (IOException unused2) {
                                                inputStream2 = null;
                                            } catch (Throwable th) {
                                                th = th;
                                                inputStream = null;
                                            }
                                            try {
                                                fileOutputStream2 = new FileOutputStream(fileM690f);
                                                try {
                                                    byte[] bArr = new byte[4096];
                                                    long j3 = 0;
                                                    while (true) {
                                                        int i5 = inputStream2.read(bArr);
                                                        if (i5 == -1) {
                                                            break;
                                                        }
                                                        fileOutputStream2.write(bArr, 0, i5);
                                                        j3 += (long) i5;
                                                    }
                                                    fileOutputStream2.flush();
                                                    fileOutputStream2.getFD().sync();
                                                    if (j3 == fileM690f.length()) {
                                                        C0214f.m611e(inputStream2);
                                                        C0214f.m611e(fileOutputStream2);
                                                        fileM690f.setReadable(true, false);
                                                        fileM690f.setExecutable(true, false);
                                                        fileM690f.setWritable(true);
                                                        break;
                                                    }
                                                    C0214f.m611e(inputStream2);
                                                    C0214f.m611e(fileOutputStream2);
                                                } catch (FileNotFoundException unused3) {
                                                    C0214f.m611e(inputStream2);
                                                    C0214f.m611e(fileOutputStream2);
                                                    i3 = i4;
                                                } catch (IOException unused4) {
                                                    C0214f.m611e(inputStream2);
                                                    C0214f.m611e(fileOutputStream2);
                                                    i3 = i4;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    inputStream = inputStream2;
                                                    fileOutputStream = fileOutputStream2;
                                                    C0214f.m611e(inputStream);
                                                    C0214f.m611e(fileOutputStream);
                                                    throw th;
                                                }
                                            } catch (FileNotFoundException unused5) {
                                                fileOutputStream2 = null;
                                                C0214f.m611e(inputStream2);
                                                C0214f.m611e(fileOutputStream2);
                                                i3 = i4;
                                            } catch (IOException unused6) {
                                                fileOutputStream2 = null;
                                                C0214f.m611e(inputStream2);
                                                C0214f.m611e(fileOutputStream2);
                                                i3 = i4;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                inputStream = inputStream2;
                                                fileOutputStream = null;
                                                C0214f.m611e(inputStream);
                                                C0214f.m611e(fileOutputStream);
                                                throw th;
                                            }
                                        }
                                    } catch (IOException unused7) {
                                    }
                                    i3 = i4;
                                } else if (((C0050c) c0271c.f549i) != null) {
                                    lambda$loadLibrary$0("FATAL! Couldn't extract the library from the APK!");
                                }
                            }
                            try {
                                zipFile.close();
                            } catch (IOException unused8) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            c1024a = c1024aM612j;
                            if (c1024a != null) {
                                try {
                                    ((ZipFile) c1024a.f2902g).close();
                                } catch (IOException unused9) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        c1024a = null;
                    }
                }
                String absolutePath = fileM690f.getAbsolutePath();
                c2169d.getClass();
                System.load(absolutePath);
                hashSet.add("flutter");
                c0271c.m693i("%s (%s) was re-linked!", "flutter", null);
            }
        }
        loadLibraryCalled = true;
    }

    public void markTextureFrameAvailable(long j3) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeMarkTextureFrameAvailable(this.nativeShellHolderId.longValue(), j3);
    }

    public void notifyLowMemoryWarning() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeNotifyLowMemoryWarning(this.nativeShellHolderId.longValue());
    }

    public void onBeginFrame() {
        ensureRunningOnMainThread();
        C1495q c1495q = this.platformViewsController;
        if (c1495q == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to begin the frame");
        }
        c1495q.f4090x.clear();
        c1495q.f4091y.clear();
    }

    public void onDisplayOverlaySurface(int i3, int i4, int i5, int i6, int i7) {
        ensureRunningOnMainThread();
        C1495q c1495q = this.platformViewsController;
        if (c1495q == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        SparseArray sparseArray = c1495q.f4085s;
        if (sparseArray.get(i3) == null) {
            throw new IllegalStateException(AbstractC0010h.m14i(i3, "The overlay surface (id:", ") doesn't exist"));
        }
        c1495q.m3176i();
        View view = (C1481c) sparseArray.get(i3);
        if (view.getParent() == null) {
            c1495q.f4075i.addView(view);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i6, i7);
        layoutParams.leftMargin = i4;
        layoutParams.topMargin = i5;
        view.setLayoutParams(layoutParams);
        view.setVisibility(0);
        view.bringToFront();
        c1495q.f4090x.add(Integer.valueOf(i3));
    }

    public void onDisplayPlatformView(int i3, int i4, int i5, int i6, int i7, int i8, int i9, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        C1495q c1495q = this.platformViewsController;
        if (c1495q == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        c1495q.m3176i();
        SparseArray sparseArray = c1495q.f4083q;
        InterfaceC1485g interfaceC1485g = (InterfaceC1485g) sparseArray.get(i3);
        if (interfaceC1485g == null) {
            return;
        }
        SparseArray sparseArray2 = c1495q.f4084r;
        if (sparseArray2.get(i3) == null) {
            View view = interfaceC1485g.getView();
            if (view == null) {
                throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
            }
            if (view.getParent() != null) {
                throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
            }
            Activity activity = c1495q.f4074h;
            C0815b c0815b = new C0815b(activity, activity.getResources().getDisplayMetrics().density, c1495q.f4073g);
            c0815b.setOnDescendantFocusChangeListener(new ViewOnFocusChangeListenerC1489k(c1495q, i3, 0));
            sparseArray2.put(i3, c0815b);
            view.setImportantForAccessibility(4);
            c0815b.addView(view);
            c1495q.f4075i.addView(c0815b);
        }
        C0815b c0815b2 = (C0815b) sparseArray2.get(i3);
        c0815b2.f2013f = flutterMutatorsStack;
        c0815b2.f2015h = i4;
        c0815b2.f2016i = i5;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i6, i7);
        layoutParams.leftMargin = i4;
        layoutParams.topMargin = i5;
        c0815b2.setLayoutParams(layoutParams);
        c0815b2.setWillNotDraw(false);
        c0815b2.setVisibility(0);
        c0815b2.bringToFront();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i8, i9);
        View view2 = ((InterfaceC1485g) sparseArray.get(i3)).getView();
        if (view2 != null) {
            view2.setLayoutParams(layoutParams2);
            view2.bringToFront();
        }
        c1495q.f4091y.add(Integer.valueOf(i3));
    }

    public void onDisplayPlatformView2(int i3, int i4, int i5, int i6, int i7, int i8, int i9, FlutterMutatorsStack flutterMutatorsStack) {
        ensureRunningOnMainThread();
        C1494p c1494p = this.platformViewsController2;
        if (c1494p == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        SparseArray sparseArray = c1494p.f4061n;
        InterfaceC1485g interfaceC1485g = (InterfaceC1485g) sparseArray.get(i3);
        if (interfaceC1485g == null) {
            return;
        }
        SparseArray sparseArray2 = c1494p.f4062o;
        if (sparseArray2.get(i3) == null) {
            View view = interfaceC1485g.getView();
            if (view == null) {
                throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
            }
            if (view.getParent() != null) {
                throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
            }
            Activity activity = c1494p.f4055h;
            C0815b c0815b = new C0815b(activity, activity.getResources().getDisplayMetrics().density, c1494p.f4054g);
            c0815b.setOnDescendantFocusChangeListener(new ViewOnFocusChangeListenerC1489k(c1494p, i3, 1));
            sparseArray2.put(i3, c0815b);
            view.setImportantForAccessibility(4);
            c0815b.addView(view);
            c1494p.f4056i.addView(c0815b);
        }
        C0815b c0815b2 = (C0815b) sparseArray2.get(i3);
        c0815b2.f2013f = flutterMutatorsStack;
        c0815b2.f2015h = i4;
        c0815b2.f2016i = i5;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i6, i7);
        layoutParams.leftMargin = i4;
        layoutParams.topMargin = i5;
        c0815b2.setLayoutParams(layoutParams);
        c0815b2.setWillNotDraw(false);
        c0815b2.setVisibility(0);
        c0815b2.bringToFront();
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i8, i9);
        View view2 = ((InterfaceC1485g) sparseArray.get(i3)).getView();
        if (view2 != null) {
            view2.setLayoutParams(layoutParams2);
            view2.bringToFront();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    public void onEndFrame() {
        ?? r3;
        ensureRunningOnMainThread();
        C1495q c1495q = this.platformViewsController;
        if (c1495q == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to end the frame");
        }
        boolean z3 = false;
        if (!c1495q.f4088v || !c1495q.f4091y.isEmpty()) {
            if (c1495q.f4088v) {
                C0661h c0661h = c1495q.f4075i.f1592h;
                if (c0661h != null ? c0661h.m1242e() : false) {
                    z3 = true;
                }
            }
            c1495q.m3174g(z3);
            return;
        }
        c1495q.f4088v = false;
        C0668o c0668o = c1495q.f4075i;
        RunnableC0272D runnableC0272D = new RunnableC0272D(7, c1495q);
        C0661h c0661h2 = c0668o.f1592h;
        if (c0661h2 == null || (r3 = c0668o.f1594j) == 0) {
            return;
        }
        c0668o.f1593i = r3;
        c0668o.f1594j = null;
        C1461j c1461j = c0668o.f1597m.f1692b;
        if (c1461j != null) {
            r3.mo1241d();
            c1461j.m3084a(new C0667n(c0668o, c1461j, runnableC0272D));
            return;
        }
        c0661h2.mo1240c();
        C0661h c0661h3 = c0668o.f1592h;
        if (c0661h3 != null) {
            c0661h3.f1566f.close();
            c0668o.removeView(c0668o.f1592h);
            c0668o.f1592h = null;
        }
        runnableC0272D.run();
    }

    public void onFirstFrame() {
        ensureRunningOnMainThread();
        Iterator<InterfaceC1462k> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().mo1215b();
        }
    }

    public void onRenderingStopped() {
        ensureRunningOnMainThread();
        Iterator<InterfaceC1462k> it = this.flutterUiDisplayListeners.iterator();
        while (it.hasNext()) {
            it.next().mo1214a();
        }
    }

    public void onSurfaceChanged(int i3, int i4) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceChanged(this.nativeShellHolderId.longValue(), i3, i4);
    }

    public void onSurfaceCreated(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceCreated(this.nativeShellHolderId.longValue(), surface);
    }

    public void onSurfaceDestroyed() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        onRenderingStopped();
        nativeSurfaceDestroyed(this.nativeShellHolderId.longValue());
    }

    public void onSurfaceWindowChanged(Surface surface) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSurfaceWindowChanged(this.nativeShellHolderId.longValue(), surface);
    }

    public void onVsync(long j3, long j4, long j5) {
        nativeOnVsync(j3, j4, j5);
    }

    public long performNativeAttach(FlutterJNI flutterJNI) {
        return nativeAttach(flutterJNI);
    }

    public void prefetchDefaultFontManager() {
        if (prefetchDefaultFontManagerCalled) {
            Log.w(TAG, "FlutterJNI.prefetchDefaultFontManager called more than once");
        }
        nativePrefetchDefaultFontManager();
        prefetchDefaultFontManagerCalled = true;
    }

    public void registerImageTexture(long j3, TextureRegistry$ImageConsumer textureRegistry$ImageConsumer, boolean z3) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterImageTexture(this.nativeShellHolderId.longValue(), j3, new WeakReference<>(textureRegistry$ImageConsumer), z3);
    }

    public void registerTexture(long j3, SurfaceTextureWrapper surfaceTextureWrapper) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRegisterTexture(this.nativeShellHolderId.longValue(), j3, new WeakReference<>(surfaceTextureWrapper));
    }

    public void removeEngineLifecycleListener(InterfaceC0703b interfaceC0703b) {
        ensureRunningOnMainThread();
        this.engineLifecycleListeners.remove(interfaceC0703b);
    }

    public void removeIsDisplayingFlutterUiListener(InterfaceC1462k interfaceC1462k) {
        ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.remove(interfaceC1462k);
    }

    public void requestDartDeferredLibrary(int i3) {
        Log.e(TAG, "No DeferredComponentManager found. Android setup must be completed before using split AOT deferred components.");
    }

    public void runBundleAndSnapshotFromLibrary(String str, String str2, String str3, AssetManager assetManager, List<String> list, long j3) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeRunBundleAndSnapshotFromLibrary(this.nativeShellHolderId.longValue(), str, str2, str3, assetManager, list, j3);
    }

    public void scheduleFrame() {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeScheduleFrame(this.nativeShellHolderId.longValue());
    }

    public void setAccessibilityDelegate(InterfaceC0711j interfaceC0711j) {
        ensureRunningOnMainThread();
        this.accessibilityDelegate = interfaceC0711j;
    }

    public void setAccessibilityFeatures(int i3) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setAccessibilityFeaturesInNative(i3);
        }
    }

    public void setAccessibilityFeaturesInNative(int i3) {
        nativeSetAccessibilityFeatures(this.nativeShellHolderId.longValue(), i3);
    }

    public void setAsyncWaitForVsyncDelegate(InterfaceC0712k interfaceC0712k) {
        asyncWaitForVsyncDelegate = interfaceC0712k;
    }

    public void setDeferredComponentManager(InterfaceC0783a interfaceC0783a) {
        ensureRunningOnMainThread();
        if (interfaceC0783a != null) {
            interfaceC0783a.m1463a();
        }
    }

    public void setLocalizationPlugin(C1053a c1053a) {
        ensureRunningOnMainThread();
        this.localizationPlugin = c1053a;
    }

    public void setPlatformMessageHandler(InterfaceC0774k interfaceC0774k) {
        ensureRunningOnMainThread();
        this.platformMessageHandler = interfaceC0774k;
    }

    public void setPlatformViewsController(C1495q c1495q) {
        ensureRunningOnMainThread();
        this.platformViewsController = c1495q;
    }

    public void setPlatformViewsController2(C1494p c1494p) {
        ensureRunningOnMainThread();
        this.platformViewsController2 = c1494p;
    }

    public void setRefreshRateFPS(float f2) {
        refreshRateFPS = f2;
        updateRefreshRate();
    }

    public void setSemanticsEnabled(boolean z3) {
        ensureRunningOnMainThread();
        if (isAttached()) {
            setSemanticsEnabledInNative(z3);
        }
    }

    public void setSemanticsEnabledInNative(boolean z3) {
        nativeSetSemanticsEnabled(this.nativeShellHolderId.longValue(), z3);
    }

    public void setViewportMetrics(float f2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int[] iArr, int[] iArr2, int[] iArr3) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeSetViewportMetrics(this.nativeShellHolderId.longValue(), f2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, iArr, iArr2, iArr3);
    }

    public void showOverlaySurface2() {
        C1494p c1494p = this.platformViewsController2;
        if (c1494p == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        if (c1494p.f4067t == null) {
            return;
        }
        SurfaceControl.Transaction transactionM66e = AbstractC0032J.m66e();
        transactionM66e.setVisibility(c1494p.f4067t, true);
        transactionM66e.apply();
    }

    public FlutterJNI spawn(String str, String str2, String str3, List<String> list, long j3) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        FlutterJNI flutterJNINativeSpawn = nativeSpawn(this.nativeShellHolderId.longValue(), str, str2, str3, list, j3);
        Long l3 = flutterJNINativeSpawn.nativeShellHolderId;
        if ((l3 == null || l3.longValue() == 0) ? false : true) {
            return flutterJNINativeSpawn;
        }
        throw new IllegalStateException("Failed to spawn new JNI connected shell from existing shell.");
    }

    public void swapTransactions() {
        C1494p c1494p = this.platformViewsController2;
        if (c1494p == null) {
            throw new RuntimeException("");
        }
        synchronized (c1494p) {
            try {
                c1494p.f4065r.clear();
                for (int i3 = 0; i3 < c1494p.f4064q.size(); i3++) {
                    c1494p.f4065r.add(AbstractC1493o.m3152f(c1494p.f4064q.get(i3)));
                }
                c1494p.f4064q.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterTexture(long j3) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUnregisterTexture(this.nativeShellHolderId.longValue(), j3);
    }

    public void updateDisplayMetrics(int i3, float f2, float f3, float f4) {
        displayWidth = f2;
        displayHeight = f3;
        displayDensity = f4;
        if (loadLibraryCalled) {
            nativeUpdateDisplayMetrics(this.nativeShellHolderId.longValue());
        }
    }

    public void updateJavaAssetManager(AssetManager assetManager, String str) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeUpdateJavaAssetManager(this.nativeShellHolderId.longValue(), assetManager, str);
    }

    public void updateRefreshRate() {
        if (loadLibraryCalled) {
            nativeUpdateRefreshRate(refreshRateFPS);
        }
    }

    public void dispatchSemanticsAction(int i3, EnumC1509d enumC1509d, Object obj) {
        ByteBuffer byteBufferMo2240b;
        int iPosition;
        ensureAttachedToNative();
        if (obj != null) {
            byteBufferMo2240b = C1041r.f2913a.mo2240b(obj);
            iPosition = byteBufferMo2240b.position();
        } else {
            byteBufferMo2240b = null;
            iPosition = 0;
        }
        dispatchSemanticsAction(i3, enumC1509d.f4157f, byteBufferMo2240b, iPosition);
    }

    public void dispatchSemanticsAction(int i3, int i4, ByteBuffer byteBuffer, int i5) {
        ensureRunningOnMainThread();
        ensureAttachedToNative();
        nativeDispatchSemanticsAction(this.nativeShellHolderId.longValue(), i3, i4, byteBuffer, i5);
    }
}
