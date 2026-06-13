package R1;

import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes.dex */
public final class i implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f1507a;

    public i(j jVar) {
        this.f1507a = jVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
        j jVar = this.f1507a;
        io.flutter.embedding.engine.renderer.j jVar2 = jVar.f1510h;
        if (jVar2 == null || jVar.f1509g) {
            return;
        }
        if (jVar2 == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        jVar2.f3762a.onSurfaceChanged(i4, i5);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        j jVar = this.f1507a;
        jVar.f1508f = true;
        if ((jVar.f1510h == null || jVar.f1509g) ? false : true) {
            jVar.e();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        j jVar = this.f1507a;
        boolean z3 = false;
        jVar.f1508f = false;
        io.flutter.embedding.engine.renderer.j jVar2 = jVar.f1510h;
        if (jVar2 != null && !jVar.f1509g) {
            z3 = true;
        }
        if (z3) {
            if (jVar2 == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            jVar2.j();
        }
    }
}
