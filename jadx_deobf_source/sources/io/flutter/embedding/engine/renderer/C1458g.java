package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import io.flutter.view.InterfaceC1518m;
import io.flutter.view.InterfaceC1519n;
import io.flutter.view.TextureRegistry$SurfaceTextureEntry;

/* JADX INFO: renamed from: io.flutter.embedding.engine.renderer.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1458g implements TextureRegistry$SurfaceTextureEntry, InterfaceC1519n {

    /* JADX INFO: renamed from: a */
    public final long f3909a;

    /* JADX INFO: renamed from: b */
    public final SurfaceTextureWrapper f3910b;

    /* JADX INFO: renamed from: c */
    public boolean f3911c;

    /* JADX INFO: renamed from: d */
    public InterfaceC1519n f3912d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1461j f3913e;

    public C1458g(C1461j c1461j, long j3, SurfaceTexture surfaceTexture) {
        this.f3913e = c1461j;
        this.f3909a = j3;
        SurfaceTextureWrapper surfaceTextureWrapper = new SurfaceTextureWrapper(surfaceTexture, new RunnableC1453b(this, 1));
        this.f3910b = surfaceTextureWrapper;
        surfaceTextureWrapper.surfaceTexture().setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: io.flutter.embedding.engine.renderer.f
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                C1458g c1458g = this.f3908a;
                if (c1458g.f3911c) {
                    return;
                }
                C1461j c1461j2 = c1458g.f3913e;
                if (c1461j2.f3934a.isAttached()) {
                    c1458g.f3910b.markDirty();
                    c1461j2.f3934a.scheduleFrame();
                }
            }
        }, new Handler());
    }

    public final void finalize() throws Throwable {
        try {
            if (this.f3911c) {
                return;
            }
            C1461j c1461j = this.f3913e;
            c1461j.f3938e.post(new RunnableC1459h(this.f3909a, c1461j.f3934a));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    /* JADX INFO: renamed from: id */
    public final long mo3083id() {
        return this.f3909a;
    }

    @Override // io.flutter.view.InterfaceC1519n
    public final void onTrimMemory(int i3) {
        InterfaceC1519n interfaceC1519n = this.f3912d;
        if (interfaceC1519n != null) {
            interfaceC1519n.onTrimMemory(i3);
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void release() {
        if (this.f3911c) {
            return;
        }
        this.f3910b.release();
        C1461j c1461j = this.f3913e;
        c1461j.f3934a.unregisterTexture(this.f3909a);
        c1461j.m3091h(this);
        this.f3911c = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnFrameConsumedListener(InterfaceC1518m interfaceC1518m) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnTrimMemoryListener(InterfaceC1519n interfaceC1519n) {
        this.f3912d = interfaceC1519n;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final SurfaceTexture surfaceTexture() {
        return this.f3910b.surfaceTexture();
    }
}
