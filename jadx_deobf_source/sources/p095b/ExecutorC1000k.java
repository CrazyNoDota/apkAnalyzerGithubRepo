package p095b;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;
import p021F0.C0186u;
import p033I1.RunnableC0272D;

/* JADX INFO: renamed from: b.k */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC1000k implements Executor, ViewTreeObserver.OnDrawListener, Runnable {

    /* JADX INFO: renamed from: g */
    public Runnable f2852g;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AbstractActivityC1001l f2854i;

    /* JADX INFO: renamed from: f */
    public final long f2851f = SystemClock.uptimeMillis() + 10000;

    /* JADX INFO: renamed from: h */
    public boolean f2853h = false;

    public ExecutorC1000k(AbstractActivityC1001l abstractActivityC1001l) {
        this.f2854i = abstractActivityC1001l;
    }

    /* JADX INFO: renamed from: a */
    public final void m2186a(View view) {
        if (this.f2853h) {
            return;
        }
        this.f2853h = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f2852g = runnable;
        View decorView = this.f2854i.getWindow().getDecorView();
        if (!this.f2853h) {
            decorView.postOnAnimation(new RunnableC0272D(6, this));
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z3;
        Runnable runnable = this.f2852g;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f2851f) {
                this.f2853h = false;
                this.f2854i.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f2852g = null;
        C0186u c0186u = this.f2854i.f2862n;
        synchronized (c0186u.f330b) {
            z3 = c0186u.f329a;
        }
        if (z3) {
            this.f2853h = false;
            this.f2854i.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2854i.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
