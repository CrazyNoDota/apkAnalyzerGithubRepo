package io.flutter.plugin.platform;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class x implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.g f3925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SurfaceTexture f3926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Surface f3927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3928i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3929j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3930k = false;

    public x(io.flutter.embedding.engine.renderer.g gVar) {
        w wVar = new w(this);
        this.f3925f = gVar;
        this.f3926g = gVar.f3740b.surfaceTexture();
        gVar.f3742d = wVar;
    }

    @Override // io.flutter.plugin.platform.h
    public final long b() {
        return this.f3925f.f3739a;
    }

    @Override // io.flutter.plugin.platform.h
    public final void e(int i3, int i4) {
        this.f3928i = i3;
        this.f3929j = i4;
        SurfaceTexture surfaceTexture = this.f3926g;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i3, i4);
        }
    }

    @Override // io.flutter.plugin.platform.h
    public final int getHeight() {
        return this.f3929j;
    }

    @Override // io.flutter.plugin.platform.h
    public final Surface getSurface() {
        Surface surface = this.f3927h;
        if (surface == null || this.f3930k) {
            if (surface != null) {
                surface.release();
                this.f3927h = null;
            }
            this.f3927h = new Surface(this.f3926g);
            this.f3930k = false;
        }
        SurfaceTexture surfaceTexture = this.f3926g;
        if (surfaceTexture == null || surfaceTexture.isReleased()) {
            return null;
        }
        return this.f3927h;
    }

    @Override // io.flutter.plugin.platform.h
    public final int getWidth() {
        return this.f3928i;
    }

    @Override // io.flutter.plugin.platform.h
    public final void release() {
        this.f3926g = null;
        Surface surface = this.f3927h;
        if (surface != null) {
            surface.release();
            this.f3927h = null;
        }
    }
}
