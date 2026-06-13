package p066R1;

import android.view.SurfaceHolder;
import io.flutter.embedding.engine.renderer.C1461j;

/* JADX INFO: renamed from: R1.i */
/* JADX INFO: loaded from: classes.dex */
public final class SurfaceHolderCallbackC0662i implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0663j f1572a;

    public SurfaceHolderCallbackC0662i(C0663j c0663j) {
        this.f1572a = c0663j;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
        C0663j c0663j = this.f1572a;
        C1461j c1461j = c0663j.f1575h;
        if (c1461j == null || c0663j.f1574g) {
            return;
        }
        if (c1461j == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        c1461j.f3934a.onSurfaceChanged(i4, i5);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        C0663j c0663j = this.f1572a;
        c0663j.f1573f = true;
        if ((c0663j.f1575h == null || c0663j.f1574g) ? false : true) {
            c0663j.m1244e();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C0663j c0663j = this.f1572a;
        boolean z3 = false;
        c0663j.f1573f = false;
        C1461j c1461j = c0663j.f1575h;
        if (c1461j != null && !c0663j.f1574g) {
            z3 = true;
        }
        if (z3) {
            if (c1461j == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            c1461j.m3093j();
        }
    }
}
