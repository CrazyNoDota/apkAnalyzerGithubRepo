package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import p003A2.AbstractC0010h;
import p040K1.C0448c;
import p071T.AbstractC0754t;
import p071T.C0722C;
import p071T.C0745k;
import p071T.C0755u;
import p071T.C0760z;
import p128k.AbstractC1664d0;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: p */
    public final int f2740p;

    /* JADX INFO: renamed from: q */
    public final C0448c f2741q;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.f2740p = -1;
        new SparseIntArray();
        new SparseIntArray();
        C0448c c0448c = new C0448c(15);
        this.f2741q = c0448c;
        new Rect();
        int i5 = AbstractC0754t.m1364w(context, attributeSet, i3, i4).f1858c;
        if (i5 == this.f2740p) {
            return;
        }
        if (i5 < 1) {
            throw new IllegalArgumentException(AbstractC0010h.m15j("Span count should be at least 1. Provided ", i5));
        }
        this.f2740p = i5;
        ((SparseIntArray) c0448c.f1015g).clear();
        m1372H();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: Q */
    public final void mo2141Q(boolean z3) {
        if (z3) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo2141Q(false);
    }

    /* JADX INFO: renamed from: R */
    public final int m2142R(C0760z c0760z, C0722C c0722c, int i3) {
        boolean z3 = c0722c.f1763c;
        C0448c c0448c = this.f2741q;
        if (!z3) {
            int i4 = this.f2740p;
            c0448c.getClass();
            return C0448c.m917w(i3, i4);
        }
        RecyclerView recyclerView = (RecyclerView) c0760z.f1885k;
        if (i3 < 0 || i3 >= recyclerView.f2779c0.m1344a()) {
            StringBuilder sbM3554d = AbstractC1664d0.m3554d(i3, "invalid position ", ". State item count is ");
            sbM3554d.append(recyclerView.f2779c0.m1344a());
            sbM3554d.append(recyclerView.m2158h());
            throw new IndexOutOfBoundsException(sbM3554d.toString());
        }
        int iM440q = !recyclerView.f2779c0.f1763c ? i3 : recyclerView.f2786h.m440q(i3, 0);
        if (iM440q != -1) {
            int i5 = this.f2740p;
            c0448c.getClass();
            return C0448c.m917w(iM440q, i5);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i3);
        return 0;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: d */
    public final boolean mo1377d(C0755u c0755u) {
        return c0755u instanceof C0745k;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p071T.AbstractC0754t
    /* JADX INFO: renamed from: l */
    public final C0755u mo1384l() {
        return this.f2742h == 0 ? new C0745k(-2, -1) : new C0745k(-1, -2);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: m */
    public final C0755u mo1385m(Context context, AttributeSet attributeSet) {
        return new C0745k(context, attributeSet);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: n */
    public final C0755u mo1386n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0745k((ViewGroup.MarginLayoutParams) layoutParams) : new C0745k(layoutParams);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: q */
    public final int mo1389q(C0760z c0760z, C0722C c0722c) {
        if (this.f2742h == 1) {
            return this.f2740p;
        }
        if (c0722c.m1344a() < 1) {
            return 0;
        }
        return m2142R(c0760z, c0722c, c0722c.m1344a() - 1) + 1;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: x */
    public final int mo1394x(C0760z c0760z, C0722C c0722c) {
        if (this.f2742h == 0) {
            return this.f2740p;
        }
        if (c0722c.m1344a() < 1) {
            return 0;
        }
        return m2142R(c0760z, c0722c, c0722c.m1344a() - 1) + 1;
    }
}
