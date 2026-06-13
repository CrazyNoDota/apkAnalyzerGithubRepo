package io.flutter.plugin.platform;

import android.media.Image;
import android.media.ImageReader;
import android.util.Log;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import p071T.C0760z;

/* JADX INFO: renamed from: io.flutter.plugin.platform.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1480b implements ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0760z f4023a;

    public C1480b(C0760z c0760z) {
        this.f4023a = c0760z;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireLatestImage;
        try {
            imageAcquireLatestImage = imageReader.acquireLatestImage();
        } catch (IllegalStateException e) {
            Log.e("ImageReaderPlatformViewRenderTarget", "onImageAvailable acquireLatestImage failed: " + e);
            imageAcquireLatestImage = null;
        }
        if (imageAcquireLatestImage == null) {
            return;
        }
        ((TextureRegistry$ImageTextureEntry) this.f4023a.f1882h).pushImage(imageAcquireLatestImage);
    }
}
