package io.flutter.view;

import android.graphics.SurfaceTexture;

/* JADX INFO: loaded from: classes.dex */
public interface TextureRegistry$SurfaceTextureEntry {
    /* JADX INFO: renamed from: id */
    /* synthetic */ long mo3083id();

    /* synthetic */ void release();

    default void setOnFrameConsumedListener(InterfaceC1518m interfaceC1518m) {
    }

    default void setOnTrimMemoryListener(InterfaceC1519n interfaceC1519n) {
    }

    SurfaceTexture surfaceTexture();
}
