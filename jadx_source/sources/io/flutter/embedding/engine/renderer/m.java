package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$GLTextureConsumer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.o;

/* JADX INFO: loaded from: classes.dex */
public final class m implements TextureRegistry$SurfaceProducer, TextureRegistry$GLTextureConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3772d;
    public Surface e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f3773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f3774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FlutterJNI f3775h;

    public m(long j3, Handler handler, FlutterJNI flutterJNI, g gVar) {
        this.f3769a = j3;
        this.f3774g = handler;
        this.f3775h = flutterJNI;
        this.f3773f = gVar;
    }

    public final void finalize() throws Throwable {
        try {
            if (this.f3772d) {
                return;
            }
            release();
            this.f3774g.post(new h(this.f3769a, this.f3775h));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getForcedNewSurface() {
        this.e = null;
        return getSurface();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getHeight() {
        return this.f3771c;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getSurface() {
        Surface surface = this.e;
        if (surface == null || !surface.isValid()) {
            this.e = new Surface(this.f3773f.f3740b.surfaceTexture());
        }
        return this.e;
    }

    @Override // io.flutter.view.TextureRegistry$GLTextureConsumer
    public final SurfaceTexture getSurfaceTexture() {
        return this.f3773f.f3740b.surfaceTexture();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getWidth() {
        return this.f3770b;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final boolean handlesCropAndRotation() {
        return true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final long id() {
        return this.f3769a;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void release() {
        this.f3773f.release();
        this.e.release();
        this.e = null;
        this.f3772d = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void scheduleFrame() {
        this.f3775h.markTextureFrameAvailable(this.f3769a);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setCallback(o oVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setSize(int i3, int i4) {
        this.f3770b = i3;
        this.f3771c = i4;
        this.f3773f.f3740b.surfaceTexture().setDefaultBufferSize(i3, i4);
    }
}
