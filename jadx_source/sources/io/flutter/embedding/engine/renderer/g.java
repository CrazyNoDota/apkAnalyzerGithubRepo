package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import io.flutter.view.TextureRegistry$SurfaceTextureEntry;
import io.flutter.view.n;

/* JADX INFO: loaded from: classes.dex */
public final class g implements TextureRegistry$SurfaceTextureEntry, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SurfaceTextureWrapper f3740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f3742d;
    public final /* synthetic */ j e;

    public g(j jVar, long j3, SurfaceTexture surfaceTexture) {
        this.e = jVar;
        this.f3739a = j3;
        SurfaceTextureWrapper surfaceTextureWrapper = new SurfaceTextureWrapper(surfaceTexture, new b(this, 1));
        this.f3740b = surfaceTextureWrapper;
        surfaceTextureWrapper.surfaceTexture().setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: io.flutter.embedding.engine.renderer.f
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                g gVar = this.f3738a;
                if (gVar.f3741c) {
                    return;
                }
                j jVar2 = gVar.e;
                if (jVar2.f3762a.isAttached()) {
                    gVar.f3740b.markDirty();
                    jVar2.f3762a.scheduleFrame();
                }
            }
        }, new Handler());
    }

    public final void finalize() throws Throwable {
        try {
            if (this.f3741c) {
                return;
            }
            j jVar = this.e;
            jVar.e.post(new h(this.f3739a, jVar.f3762a));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final long id() {
        return this.f3739a;
    }

    @Override // io.flutter.view.n
    public final void onTrimMemory(int i3) {
        n nVar = this.f3742d;
        if (nVar != null) {
            nVar.onTrimMemory(i3);
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void release() {
        if (this.f3741c) {
            return;
        }
        this.f3740b.release();
        j jVar = this.e;
        jVar.f3762a.unregisterTexture(this.f3739a);
        jVar.h(this);
        this.f3741c = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnFrameConsumedListener(io.flutter.view.m mVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnTrimMemoryListener(n nVar) {
        this.f3742d = nVar;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final SurfaceTexture surfaceTexture() {
        return this.f3740b.surfaceTexture();
    }
}
