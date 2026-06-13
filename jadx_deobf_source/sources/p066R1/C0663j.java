package p066R1;

import android.graphics.Region;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.C1461j;
import io.flutter.embedding.engine.renderer.InterfaceC1463l;

/* JADX INFO: renamed from: R1.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0663j extends SurfaceView implements InterfaceC1463l {

    /* JADX INFO: renamed from: f */
    public boolean f1573f;

    /* JADX INFO: renamed from: g */
    public boolean f1574g;

    /* JADX INFO: renamed from: h */
    public C1461j f1575h;

    /* JADX INFO: renamed from: i */
    public final SurfaceHolderCallback2C0653F f1576i;

    public C0663j(AbstractActivityC0657d abstractActivityC0657d, boolean z3) {
        super(abstractActivityC0657d, null);
        this.f1573f = false;
        this.f1574g = false;
        SurfaceHolderCallback2C0653F surfaceHolderCallback2C0653F = new SurfaceHolderCallback2C0653F(new SurfaceHolderCallbackC0662i(this), this, this.f1575h);
        this.f1576i = surfaceHolderCallback2C0653F;
        if (z3) {
            getHolder().setFormat(-2);
            setZOrderOnTop(true);
        }
        getHolder().addCallback(surfaceHolderCallback2C0653F);
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    /* JADX INFO: renamed from: a */
    public final void mo1238a(C1461j c1461j) {
        C1461j c1461j2 = this.f1575h;
        if (c1461j2 != null) {
            c1461j2.m3093j();
        }
        this.f1575h = c1461j;
        this.f1576i.f1535e.mo395r(c1461j);
        mo1241d();
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    /* JADX INFO: renamed from: b */
    public final void mo1239b() {
        if (this.f1575h == null) {
            Log.w("FlutterSurfaceView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f1574g = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    /* JADX INFO: renamed from: c */
    public final void mo1240c() {
        if (this.f1575h == null) {
            Log.w("FlutterSurfaceView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            C1461j c1461j = this.f1575h;
            if (c1461j == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            c1461j.m3093j();
        }
        this.f1576i.f1535e.mo393p();
        this.f1575h = null;
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    /* JADX INFO: renamed from: d */
    public final void mo1241d() {
        if (this.f1575h == null) {
            Log.w("FlutterSurfaceView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        this.f1576i.f1535e.mo381a();
        if (this.f1573f) {
            m1244e();
        }
        this.f1574g = false;
    }

    /* JADX INFO: renamed from: e */
    public final void m1244e() {
        if (this.f1575h == null || getHolder() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getHolder() are non-null.");
        }
        C1461j c1461j = this.f1575h;
        Surface surface = getHolder().getSurface();
        boolean z3 = this.f1574g;
        if (!z3) {
            c1461j.m3093j();
        }
        c1461j.f3936c = surface;
        FlutterJNI flutterJNI = c1461j.f3934a;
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

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1463l
    public C1461j getAttachedRenderer() {
        return this.f1575h;
    }
}
