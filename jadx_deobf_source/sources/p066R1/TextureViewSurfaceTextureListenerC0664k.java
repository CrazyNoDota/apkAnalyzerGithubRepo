package p066R1;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import io.flutter.embedding.engine.renderer.C1461j;

/* JADX INFO: renamed from: R1.k */
/* JADX INFO: loaded from: classes.dex */
public final class TextureViewSurfaceTextureListenerC0664k implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0665l f1577a;

    public TextureViewSurfaceTextureListenerC0664k(C0665l c0665l) {
        this.f1577a = c0665l;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
        C0665l c0665l = this.f1577a;
        c0665l.f1578f = true;
        if ((c0665l.f1580h == null || c0665l.f1579g) ? false : true) {
            c0665l.m1245e();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C0665l c0665l = this.f1577a;
        boolean z3 = false;
        c0665l.f1578f = false;
        C1461j c1461j = c0665l.f1580h;
        if (c1461j != null && !c0665l.f1579g) {
            z3 = true;
        }
        if (z3) {
            if (c1461j == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            c1461j.m3093j();
            Surface surface = c0665l.f1581i;
            if (surface != null) {
                surface.release();
                c0665l.f1581i = null;
            }
        }
        Surface surface2 = c0665l.f1581i;
        if (surface2 != null) {
            surface2.release();
            c0665l.f1581i = null;
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
        C0665l c0665l = this.f1577a;
        C1461j c1461j = c0665l.f1580h;
        if (c1461j == null || c0665l.f1579g) {
            return;
        }
        if (c1461j == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        c1461j.f3934a.onSurfaceChanged(i3, i4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
