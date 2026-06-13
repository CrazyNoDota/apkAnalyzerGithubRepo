package io.flutter.plugin.platform;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import io.flutter.embedding.engine.renderer.C1458g;

/* JADX INFO: renamed from: io.flutter.plugin.platform.x */
/* JADX INFO: loaded from: classes.dex */
public final class C1502x implements InterfaceC1486h {

    /* JADX INFO: renamed from: f */
    public final C1458g f4105f;

    /* JADX INFO: renamed from: g */
    public SurfaceTexture f4106g;

    /* JADX INFO: renamed from: h */
    public Surface f4107h;

    /* JADX INFO: renamed from: i */
    public int f4108i = 0;

    /* JADX INFO: renamed from: j */
    public int f4109j = 0;

    /* JADX INFO: renamed from: k */
    public boolean f4110k = false;

    public C1502x(C1458g c1458g) {
        C1501w c1501w = new C1501w(this);
        this.f4105f = c1458g;
        this.f4106g = c1458g.f3910b.surfaceTexture();
        c1458g.f3912d = c1501w;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    /* JADX INFO: renamed from: b */
    public final long mo1398b() {
        return this.f4105f.f3909a;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    /* JADX INFO: renamed from: e */
    public final void mo1400e(int i3, int i4) {
        this.f4108i = i3;
        this.f4109j = i4;
        SurfaceTexture surfaceTexture = this.f4106g;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i3, i4);
        }
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public final int getHeight() {
        return this.f4109j;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public final Surface getSurface() {
        Surface surface = this.f4107h;
        if (surface == null || this.f4110k) {
            if (surface != null) {
                surface.release();
                this.f4107h = null;
            }
            this.f4107h = new Surface(this.f4106g);
            this.f4110k = false;
        }
        SurfaceTexture surfaceTexture = this.f4106g;
        if (surfaceTexture == null || surfaceTexture.isReleased()) {
            return null;
        }
        return this.f4107h;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public final int getWidth() {
        return this.f4108i;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1486h
    public final void release() {
        this.f4106g = null;
        Surface surface = this.f4107h;
        if (surface != null) {
            surface.release();
            this.f4107h = null;
        }
    }
}
