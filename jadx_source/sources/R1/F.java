package R1;

import android.os.Build;
import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes.dex */
public final class F implements SurfaceHolder.Callback2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f1469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f1470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f1471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0100e f1472d = new C0100e(2, this);
    public final E e;

    public F(i iVar, j jVar, io.flutter.embedding.engine.renderer.j jVar2) {
        boolean z3 = Build.VERSION.SDK_INT < 26;
        this.e = z3 ? new C.k(11, this) : new K1.c(12, this);
        this.f1471c = iVar;
        this.f1470b = jVar2;
        this.f1469a = jVar;
        if (z3) {
            jVar.setAlpha(0.0f);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
        i iVar = this.f1471c;
        if (iVar != null) {
            iVar.surfaceChanged(surfaceHolder, i3, i4, i5);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        i iVar = this.f1471c;
        if (iVar != null) {
            iVar.surfaceCreated(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        i iVar = this.f1471c;
        if (iVar != null) {
            iVar.surfaceDestroyed(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        io.flutter.embedding.engine.renderer.j jVar = this.f1470b;
        if (jVar == null) {
            return;
        }
        jVar.a(new D(this, runnable));
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
