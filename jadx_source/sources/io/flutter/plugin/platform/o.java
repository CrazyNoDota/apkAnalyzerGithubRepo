package io.flutter.plugin.platform;

import android.view.Surface;
import android.view.SurfaceControl;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class o {
    public static /* synthetic */ Surface d(SurfaceControl surfaceControl) {
        return new Surface(surfaceControl);
    }

    public static /* synthetic */ SurfaceControl.Builder e() {
        return new SurfaceControl.Builder();
    }

    public static /* bridge */ /* synthetic */ SurfaceControl.Transaction f(Object obj) {
        return (SurfaceControl.Transaction) obj;
    }
}
