package R1;

import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class l extends TextureView implements io.flutter.embedding.engine.renderer.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f1515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Surface f1516i;

    @Override // io.flutter.embedding.engine.renderer.l
    public final void a(io.flutter.embedding.engine.renderer.j jVar) {
        io.flutter.embedding.engine.renderer.j jVar2 = this.f1515h;
        if (jVar2 != null) {
            jVar2.j();
        }
        this.f1515h = jVar;
        d();
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void b() {
        if (this.f1515h == null) {
            Log.w("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f1514g = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void c() {
        if (this.f1515h == null) {
            Log.w("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            io.flutter.embedding.engine.renderer.j jVar = this.f1515h;
            if (jVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            jVar.j();
            Surface surface = this.f1516i;
            if (surface != null) {
                surface.release();
                this.f1516i = null;
            }
        }
        this.f1515h = null;
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void d() {
        if (this.f1515h == null) {
            Log.w("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (this.f1513f) {
            e();
        }
        this.f1514g = false;
    }

    public final void e() {
        if (this.f1515h == null || getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        Surface surface = this.f1516i;
        if (surface != null) {
            surface.release();
            this.f1516i = null;
        }
        Surface surface2 = new Surface(getSurfaceTexture());
        this.f1516i = surface2;
        io.flutter.embedding.engine.renderer.j jVar = this.f1515h;
        boolean z3 = this.f1514g;
        if (!z3) {
            jVar.j();
        }
        jVar.f3764c = surface2;
        FlutterJNI flutterJNI = jVar.f3762a;
        if (z3) {
            flutterJNI.onSurfaceWindowChanged(surface2);
        } else {
            flutterJNI.onSurfaceCreated(surface2);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public io.flutter.embedding.engine.renderer.j getAttachedRenderer() {
        return this.f1515h;
    }

    public void setRenderSurface(Surface surface) {
        this.f1516i = surface;
    }
}
