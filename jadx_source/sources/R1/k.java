package R1;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* JADX INFO: loaded from: classes.dex */
public final class k implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f1512a;

    public k(l lVar) {
        this.f1512a = lVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
        l lVar = this.f1512a;
        lVar.f1513f = true;
        if ((lVar.f1515h == null || lVar.f1514g) ? false : true) {
            lVar.e();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        l lVar = this.f1512a;
        boolean z3 = false;
        lVar.f1513f = false;
        io.flutter.embedding.engine.renderer.j jVar = lVar.f1515h;
        if (jVar != null && !lVar.f1514g) {
            z3 = true;
        }
        if (z3) {
            if (jVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            jVar.j();
            Surface surface = lVar.f1516i;
            if (surface != null) {
                surface.release();
                lVar.f1516i = null;
            }
        }
        Surface surface2 = lVar.f1516i;
        if (surface2 != null) {
            surface2.release();
            lVar.f1516i = null;
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
        l lVar = this.f1512a;
        io.flutter.embedding.engine.renderer.j jVar = lVar.f1515h;
        if (jVar == null || lVar.f1514g) {
            return;
        }
        if (jVar == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        jVar.f3762a.onSurfaceChanged(i3, i4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
