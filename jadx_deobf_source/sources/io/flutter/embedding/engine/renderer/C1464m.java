package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.InterfaceC1520o;
import io.flutter.view.TextureRegistry$GLTextureConsumer;
import io.flutter.view.TextureRegistry$SurfaceProducer;

/* JADX INFO: renamed from: io.flutter.embedding.engine.renderer.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1464m implements TextureRegistry$SurfaceProducer, TextureRegistry$GLTextureConsumer {

    /* JADX INFO: renamed from: a */
    public final long f3942a;

    /* JADX INFO: renamed from: b */
    public int f3943b;

    /* JADX INFO: renamed from: c */
    public int f3944c;

    /* JADX INFO: renamed from: d */
    public boolean f3945d;

    /* JADX INFO: renamed from: e */
    public Surface f3946e;

    /* JADX INFO: renamed from: f */
    public final C1458g f3947f;

    /* JADX INFO: renamed from: g */
    public final Handler f3948g;

    /* JADX INFO: renamed from: h */
    public final FlutterJNI f3949h;

    public C1464m(long j3, Handler handler, FlutterJNI flutterJNI, C1458g c1458g) {
        this.f3942a = j3;
        this.f3948g = handler;
        this.f3949h = flutterJNI;
        this.f3947f = c1458g;
    }

    public final void finalize() throws Throwable {
        try {
            if (this.f3945d) {
                return;
            }
            release();
            this.f3948g.post(new RunnableC1459h(this.f3942a, this.f3949h));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getForcedNewSurface() {
        this.f3946e = null;
        return getSurface();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getHeight() {
        return this.f3944c;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getSurface() {
        Surface surface = this.f3946e;
        if (surface == null || !surface.isValid()) {
            this.f3946e = new Surface(this.f3947f.f3910b.surfaceTexture());
        }
        return this.f3946e;
    }

    @Override // io.flutter.view.TextureRegistry$GLTextureConsumer
    public final SurfaceTexture getSurfaceTexture() {
        return this.f3947f.f3910b.surfaceTexture();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getWidth() {
        return this.f3943b;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final boolean handlesCropAndRotation() {
        return true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    /* JADX INFO: renamed from: id */
    public final long mo3081id() {
        return this.f3942a;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void release() {
        this.f3947f.release();
        this.f3946e.release();
        this.f3946e = null;
        this.f3945d = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void scheduleFrame() {
        this.f3949h.markTextureFrameAvailable(this.f3942a);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setCallback(InterfaceC1520o interfaceC1520o) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setSize(int i3, int i4) {
        this.f3943b = i3;
        this.f3944c = i4;
        this.f3947f.f3910b.surfaceTexture().setDefaultBufferSize(i3, i4);
    }
}
