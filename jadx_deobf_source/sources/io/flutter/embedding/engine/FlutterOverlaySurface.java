package io.flutter.embedding.engine;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public class FlutterOverlaySurface {

    /* JADX INFO: renamed from: id */
    private final int f3893id;
    private final Surface surface;

    public FlutterOverlaySurface(int i3, Surface surface) {
        this.f3893id = i3;
        this.surface = surface;
    }

    public int getId() {
        return this.f3893id;
    }

    public Surface getSurface() {
        return this.surface;
    }
}
