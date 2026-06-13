package p066R1;

import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.C1461j;
import io.flutter.embedding.engine.renderer.InterfaceC1463l;

/* JADX INFO: renamed from: R1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0665l extends TextureView implements InterfaceC1463l {

    /* JADX INFO: renamed from: f */
    public boolean f1578f;

    /* JADX INFO: renamed from: g */
    public boolean f1579g;

    /* JADX INFO: renamed from: h */
    public C1461j f1580h;

    /* JADX INFO: renamed from: i */
    public Surface f1581i;

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    /* JADX INFO: renamed from: a */
    public final void mo1238a(C1461j c1461j) {
        C1461j c1461j2 = this.f1580h;
        if (c1461j2 != null) {
            c1461j2.m3093j();
        }
        this.f1580h = c1461j;
        mo1241d();
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    /* JADX INFO: renamed from: b */
    public final void mo1239b() {
        if (this.f1580h == null) {
            Log.w("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f1579g = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    /* JADX INFO: renamed from: c */
    public final void mo1240c() {
        if (this.f1580h == null) {
            Log.w("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            C1461j c1461j = this.f1580h;
            if (c1461j == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            c1461j.m3093j();
            Surface surface = this.f1581i;
            if (surface != null) {
                surface.release();
                this.f1581i = null;
            }
        }
        this.f1580h = null;
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    /* JADX INFO: renamed from: d */
    public final void mo1241d() {
        if (this.f1580h == null) {
            Log.w("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (this.f1578f) {
            m1245e();
        }
        this.f1579g = false;
    }

    /* JADX INFO: renamed from: e */
    public final void m1245e() {
        if (this.f1580h == null || getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        Surface surface = this.f1581i;
        if (surface != null) {
            surface.release();
            this.f1581i = null;
        }
        Surface surface2 = new Surface(getSurfaceTexture());
        this.f1581i = surface2;
        C1461j c1461j = this.f1580h;
        boolean z3 = this.f1579g;
        if (!z3) {
            c1461j.m3093j();
        }
        c1461j.f3936c = surface2;
        FlutterJNI flutterJNI = c1461j.f3934a;
        if (z3) {
            flutterJNI.onSurfaceWindowChanged(surface2);
        } else {
            flutterJNI.onSurfaceCreated(surface2);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    public C1461j getAttachedRenderer() {
        return this.f1580h;
    }

    public void setRenderSurface(Surface surface) {
        this.f1581i = surface;
    }
}
