package io.flutter.plugin.platform;

import android.view.Surface;
import android.view.SurfaceControl;

/* JADX INFO: renamed from: io.flutter.plugin.platform.o */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1493o {
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Surface m3150d(SurfaceControl surfaceControl) {
        return new Surface(surfaceControl);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ SurfaceControl.Builder m3151e() {
        return new SurfaceControl.Builder();
    }

    /* JADX INFO: renamed from: f */
    public static /* bridge */ /* synthetic */ SurfaceControl.Transaction m3152f(Object obj) {
        return (SurfaceControl.Transaction) obj;
    }
}
