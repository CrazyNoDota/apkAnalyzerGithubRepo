package io.flutter.embedding.engine.renderer;

import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: io.flutter.embedding.engine.renderer.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1456e {

    /* JADX INFO: renamed from: a */
    public final ImageReader f3904a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f3905b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public boolean f3906c = false;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ FlutterRenderer$ImageReaderSurfaceProducer f3907d;

    public C1456e(FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer, ImageReader imageReader) {
        this.f3907d = flutterRenderer$ImageReaderSurfaceProducer;
        this.f3904a = imageReader;
        imageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: io.flutter.embedding.engine.renderer.d
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader2) {
                Image imageAcquireLatestImage;
                C1456e c1456e = this.f3903a;
                c1456e.getClass();
                try {
                    imageAcquireLatestImage = imageReader2.acquireLatestImage();
                } catch (IllegalStateException e) {
                    Log.e("ImageReaderSurfaceProducer", "onImageAvailable acquireLatestImage failed: " + e);
                    imageAcquireLatestImage = null;
                }
                if (imageAcquireLatestImage == null) {
                    return;
                }
                FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer2 = c1456e.f3907d;
                if (flutterRenderer$ImageReaderSurfaceProducer2.released || c1456e.f3906c) {
                    imageAcquireLatestImage.close();
                } else {
                    flutterRenderer$ImageReaderSurfaceProducer2.onImage(imageReader2, imageAcquireLatestImage);
                }
            }
        }, new Handler(Looper.getMainLooper()));
    }
}
