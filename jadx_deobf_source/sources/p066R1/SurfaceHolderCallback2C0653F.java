package p066R1;

import android.os.Build;
import android.view.SurfaceHolder;
import io.flutter.embedding.engine.renderer.C1461j;
import p008C.C0087k;
import p040K1.C0448c;

/* JADX INFO: renamed from: R1.F */
/* JADX INFO: loaded from: classes.dex */
public final class SurfaceHolderCallback2C0653F implements SurfaceHolder.Callback2 {

    /* JADX INFO: renamed from: a */
    public final C0663j f1531a;

    /* JADX INFO: renamed from: b */
    public C1461j f1532b;

    /* JADX INFO: renamed from: c */
    public final SurfaceHolderCallbackC0662i f1533c;

    /* JADX INFO: renamed from: d */
    public final C0658e f1534d = new C0658e(2, this);

    /* JADX INFO: renamed from: e */
    public final InterfaceC0652E f1535e;

    public SurfaceHolderCallback2C0653F(SurfaceHolderCallbackC0662i surfaceHolderCallbackC0662i, C0663j c0663j, C1461j c1461j) {
        boolean z3 = Build.VERSION.SDK_INT < 26;
        this.f1535e = z3 ? new C0087k(11, this) : new C0448c(12, this);
        this.f1533c = surfaceHolderCallbackC0662i;
        this.f1532b = c1461j;
        this.f1531a = c0663j;
        if (z3) {
            c0663j.setAlpha(0.0f);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
        SurfaceHolderCallbackC0662i surfaceHolderCallbackC0662i = this.f1533c;
        if (surfaceHolderCallbackC0662i != null) {
            surfaceHolderCallbackC0662i.surfaceChanged(surfaceHolder, i3, i4, i5);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        SurfaceHolderCallbackC0662i surfaceHolderCallbackC0662i = this.f1533c;
        if (surfaceHolderCallbackC0662i != null) {
            surfaceHolderCallbackC0662i.surfaceCreated(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        SurfaceHolderCallbackC0662i surfaceHolderCallbackC0662i = this.f1533c;
        if (surfaceHolderCallbackC0662i != null) {
            surfaceHolderCallbackC0662i.surfaceDestroyed(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        C1461j c1461j = this.f1532b;
        if (c1461j == null) {
            return;
        }
        c1461j.m3084a(new C0651D(this, runnable));
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
