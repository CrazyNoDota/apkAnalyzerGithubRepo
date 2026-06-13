package p071T;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import p004B.AbstractC0024B;

/* JADX INFO: renamed from: T.E */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0724E implements Runnable {

    /* JADX INFO: renamed from: f */
    public int f1766f;

    /* JADX INFO: renamed from: g */
    public int f1767g;

    /* JADX INFO: renamed from: h */
    public OverScroller f1768h;

    /* JADX INFO: renamed from: i */
    public Interpolator f1769i;

    /* JADX INFO: renamed from: j */
    public boolean f1770j;

    /* JADX INFO: renamed from: k */
    public boolean f1771k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ RecyclerView f1772l;

    public RunnableC0724E(RecyclerView recyclerView) {
        this.f1772l = recyclerView;
        InterpolatorC0749o interpolatorC0749o = RecyclerView.f2753p0;
        this.f1769i = interpolatorC0749o;
        this.f1770j = false;
        this.f1771k = false;
        this.f1768h = new OverScroller(recyclerView.getContext(), interpolatorC0749o);
    }

    /* JADX INFO: renamed from: a */
    public final void m1345a() {
        if (this.f1770j) {
            this.f1771k = true;
            return;
        }
        RecyclerView recyclerView = this.f1772l;
        recyclerView.removeCallbacks(this);
        Field field = AbstractC0024B.f28a;
        recyclerView.postOnAnimation(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.f1772l;
        if (recyclerView.f2797n == null) {
            recyclerView.removeCallbacks(this);
            this.f1768h.abortAnimation();
            return;
        }
        this.f1771k = false;
        this.f1770j = true;
        recyclerView.m2154d();
        OverScroller overScroller = this.f1768h;
        recyclerView.f2797n.getClass();
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i3 = currX - this.f1766f;
            int i4 = currY - this.f1767g;
            this.f1766f = currX;
            this.f1767g = currY;
            RecyclerView recyclerView2 = this.f1772l;
            int[] iArr = recyclerView.f2789i0;
            if (recyclerView2.m2156f(i3, i4, iArr, null, 1)) {
                i3 -= iArr[0];
                i4 -= iArr[1];
            }
            if (!recyclerView.f2798o.isEmpty()) {
                recyclerView.invalidate();
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.m2153c(i3, i4);
            }
            recyclerView.m2157g(null, 1);
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z3 = (i3 == 0 && i4 == 0) || (i3 != 0 && recyclerView.f2797n.mo1375b() && i3 == 0) || (i4 != 0 && recyclerView.f2797n.mo1376c() && i4 == 0);
            if (overScroller.isFinished() || !(z3 || recyclerView.m2160k())) {
                recyclerView.setScrollState(0);
                C0742h c0742h = recyclerView.f2778b0;
                c0742h.getClass();
                c0742h.f1844c = 0;
                recyclerView.m2168s(1);
            } else {
                m1345a();
                RunnableC0744j runnableC0744j = recyclerView.f2777a0;
                if (runnableC0744j != null) {
                    runnableC0744j.m1360a(recyclerView, i3, i4);
                }
            }
        }
        this.f1770j = false;
        if (this.f1771k) {
            m1345a();
        }
    }
}
