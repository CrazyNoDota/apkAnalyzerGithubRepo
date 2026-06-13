package R1;

import android.graphics.Region;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class j extends SurfaceView implements io.flutter.embedding.engine.renderer.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f1510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final F f1511i;

    public j(AbstractActivityC0099d abstractActivityC0099d, boolean z3) {
        super(abstractActivityC0099d, null);
        this.f1508f = false;
        this.f1509g = false;
        F f2 = new F(new i(this), this, this.f1510h);
        this.f1511i = f2;
        if (z3) {
            getHolder().setFormat(-2);
            setZOrderOnTop(true);
        }
        getHolder().addCallback(f2);
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void a(io.flutter.embedding.engine.renderer.j jVar) {
        io.flutter.embedding.engine.renderer.j jVar2 = this.f1510h;
        if (jVar2 != null) {
            jVar2.j();
        }
        this.f1510h = jVar;
        this.f1511i.e.r(jVar);
        d();
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void b() {
        if (this.f1510h == null) {
            Log.w("FlutterSurfaceView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f1509g = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void c() {
        if (this.f1510h == null) {
            Log.w("FlutterSurfaceView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            io.flutter.embedding.engine.renderer.j jVar = this.f1510h;
            if (jVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            jVar.j();
        }
        this.f1511i.e.p();
        this.f1510h = null;
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void d() {
        if (this.f1510h == null) {
            Log.w("FlutterSurfaceView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        this.f1511i.e.a();
        if (this.f1508f) {
            e();
        }
        this.f1509g = false;
    }

    public final void e() {
        if (this.f1510h == null || getHolder() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getHolder() are non-null.");
        }
        io.flutter.embedding.engine.renderer.j jVar = this.f1510h;
        Surface surface = getHolder().getSurface();
        boolean z3 = this.f1509g;
        if (!z3) {
            jVar.j();
        }
        jVar.f3764c = surface;
        FlutterJNI flutterJNI = jVar.f3762a;
        if (z3) {
            flutterJNI.onSurfaceWindowChanged(surface);
        } else {
            flutterJNI.onSurfaceCreated(surface);
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (getAlpha() < 1.0f) {
            return false;
        }
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int i3 = iArr[0];
        region.op(i3, iArr[1], (getRight() + i3) - getLeft(), (getBottom() + iArr[1]) - getTop(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public io.flutter.embedding.engine.renderer.j getAttachedRenderer() {
        return this.f1510h;
    }
}
