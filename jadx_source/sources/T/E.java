package T;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class E implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public OverScroller f1691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Interpolator f1692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1695l;

    public E(RecyclerView recyclerView) {
        this.f1695l = recyclerView;
        InterpolatorC0116o interpolatorC0116o = RecyclerView.f2626p0;
        this.f1692i = interpolatorC0116o;
        this.f1693j = false;
        this.f1694k = false;
        this.f1691h = new OverScroller(recyclerView.getContext(), interpolatorC0116o);
    }

    public final void a() {
        if (this.f1693j) {
            this.f1694k = true;
            return;
        }
        RecyclerView recyclerView = this.f1695l;
        recyclerView.removeCallbacks(this);
        Field field = B.B.f28a;
        recyclerView.postOnAnimation(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f1695l;
        if (recyclerView.f2667n == null) {
            recyclerView.removeCallbacks(this);
            this.f1691h.abortAnimation();
            return;
        }
        this.f1694k = false;
        this.f1693j = true;
        recyclerView.d();
        OverScroller overScroller = this.f1691h;
        recyclerView.f2667n.getClass();
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i3 = currX - this.f1689f;
            int i4 = currY - this.f1690g;
            this.f1689f = currX;
            this.f1690g = currY;
            RecyclerView recyclerView2 = this.f1695l;
            int[] iArr = recyclerView.f2660i0;
            if (recyclerView2.f(i3, i4, iArr, null, 1)) {
                i3 -= iArr[0];
                i4 -= iArr[1];
            }
            if (!recyclerView.f2668o.isEmpty()) {
                recyclerView.invalidate();
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.c(i3, i4);
            }
            recyclerView.g(null, 1);
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z3 = (i3 == 0 && i4 == 0) || (i3 != 0 && recyclerView.f2667n.b() && i3 == 0) || (i4 != 0 && recyclerView.f2667n.c() && i4 == 0);
            if (overScroller.isFinished() || !(z3 || recyclerView.k())) {
                recyclerView.setScrollState(0);
                C0109h c0109h = recyclerView.f2650b0;
                c0109h.getClass();
                c0109h.f1761c = 0;
                recyclerView.s(1);
            } else {
                a();
                RunnableC0111j runnableC0111j = recyclerView.f2649a0;
                if (runnableC0111j != null) {
                    runnableC0111j.a(recyclerView, i3, i4);
                }
            }
        }
        this.f1693j = false;
        if (this.f1694k) {
            a();
        }
    }
}
