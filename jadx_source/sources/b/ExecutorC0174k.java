package b;

import F0.u;
import I1.D;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: b.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC0174k implements Executor, ViewTreeObserver.OnDrawListener, Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f2719g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0175l f2721i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2718f = SystemClock.uptimeMillis() + 10000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2720h = false;

    public ExecutorC0174k(AbstractActivityC0175l abstractActivityC0175l) {
        this.f2721i = abstractActivityC0175l;
    }

    public final void a(View view) {
        if (this.f2720h) {
            return;
        }
        this.f2720h = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f2719g = runnable;
        View decorView = this.f2721i.getWindow().getDecorView();
        if (!this.f2720h) {
            decorView.postOnAnimation(new D(6, this));
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z3;
        Runnable runnable = this.f2719g;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f2718f) {
                this.f2720h = false;
                this.f2721i.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f2719g = null;
        u uVar = this.f2721i.f2729n;
        synchronized (uVar.f308b) {
            z3 = uVar.f307a;
        }
        if (z3) {
            this.f2720h = false;
            this.f2721i.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2721i.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
