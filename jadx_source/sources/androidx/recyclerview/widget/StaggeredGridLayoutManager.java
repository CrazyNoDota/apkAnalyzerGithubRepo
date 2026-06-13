package androidx.recyclerview.widget;

import B.B;
import B.C0011l;
import C0.c;
import P.b;
import T.C;
import T.C0113l;
import T.H;
import T.J;
import T.K;
import T.L;
import T.t;
import T.u;
import T.z;
import a.AbstractC0119a;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.lang.reflect.Field;
import java.util.BitSet;
import y1.d;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final L[] f2680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f2681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f2682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f2684m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2685n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final J f2686o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2687p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public K f2688q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f2689r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f2690s;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.f2679h = -1;
        this.f2684m = false;
        J j3 = new J();
        this.f2686o = j3;
        this.f2687p = 2;
        new Rect();
        new d(8, this);
        this.f2689r = true;
        this.f2690s = new c(8, this);
        C0113l c0113lW = t.w(context, attributeSet, i3, i4);
        int i5 = c0113lW.f1773b;
        if (i5 != 0 && i5 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        a(null);
        if (i5 != this.f2683l) {
            this.f2683l = i5;
            b bVar = this.f2681j;
            this.f2681j = this.f2682k;
            this.f2682k = bVar;
            H();
        }
        int i6 = c0113lW.f1774c;
        a(null);
        if (i6 != this.f2679h) {
            j3.f1702a = null;
            H();
            this.f2679h = i6;
            new BitSet(this.f2679h);
            this.f2680i = new L[this.f2679h];
            for (int i7 = 0; i7 < this.f2679h; i7++) {
                this.f2680i[i7] = new L(this, i7);
            }
            H();
        }
        boolean z3 = c0113lW.f1775d;
        a(null);
        K k3 = this.f2688q;
        if (k3 != null && k3.f1709h != z3) {
            k3.f1709h = z3;
        }
        this.f2684m = z3;
        H();
        C0011l c0011l = new C0011l(1);
        c0011l.f77b = 0;
        c0011l.f78c = 0;
        this.f2681j = b.c(this, this.f2683l);
        this.f2682k = b.c(this, 1 - this.f2683l);
    }

    @Override // T.t
    public final void A(AccessibilityEvent accessibilityEvent) {
        super.A(accessibilityEvent);
        if (p() > 0) {
            View viewO = O(false);
            View viewN = N(false);
            if (viewO == null || viewN == null) {
                return;
            }
            ((u) viewO.getLayoutParams()).getClass();
            throw null;
        }
    }

    @Override // T.t
    public final void B(Parcelable parcelable) {
        if (parcelable instanceof K) {
            this.f2688q = (K) parcelable;
            H();
        }
    }

    @Override // T.t
    public final Parcelable C() {
        K k3 = this.f2688q;
        if (k3 != null) {
            K k4 = new K();
            k4.f1705c = k3.f1705c;
            k4.f1703a = k3.f1703a;
            k4.f1704b = k3.f1704b;
            k4.f1706d = k3.f1706d;
            k4.e = k3.e;
            k4.f1707f = k3.f1707f;
            k4.f1709h = k3.f1709h;
            k4.f1710i = k3.f1710i;
            k4.f1711j = k3.f1711j;
            k4.f1708g = k3.f1708g;
            return k4;
        }
        K k5 = new K();
        k5.f1709h = this.f2684m;
        k5.f1710i = false;
        k5.f1711j = false;
        k5.e = 0;
        if (p() > 0) {
            P();
            k5.f1703a = 0;
            View viewN = this.f2685n ? N(true) : O(true);
            if (viewN != null) {
                ((u) viewN.getLayoutParams()).getClass();
                throw null;
            }
            k5.f1704b = -1;
            int i3 = this.f2679h;
            k5.f1705c = i3;
            k5.f1706d = new int[i3];
            for (int i4 = 0; i4 < this.f2679h; i4++) {
                L l3 = this.f2680i[i4];
                int iH = l3.f1713b;
                if (iH == Integer.MIN_VALUE) {
                    if (l3.f1712a.size() == 0) {
                        iH = Integer.MIN_VALUE;
                    } else {
                        View view = (View) l3.f1712a.get(0);
                        H h3 = (H) view.getLayoutParams();
                        l3.f1713b = l3.e.f2681j.f(view);
                        h3.getClass();
                        iH = l3.f1713b;
                    }
                }
                if (iH != Integer.MIN_VALUE) {
                    iH -= this.f2681j.h();
                }
                k5.f1706d[i4] = iH;
            }
        } else {
            k5.f1703a = -1;
            k5.f1704b = -1;
            k5.f1705c = 0;
        }
        return k5;
    }

    @Override // T.t
    public final void D(int i3) {
        if (i3 == 0) {
            J();
        }
    }

    public final boolean J() {
        int i3 = this.f2679h;
        boolean z3 = this.f2685n;
        if (p() == 0 || this.f2687p == 0 || !this.e) {
            return false;
        }
        if (z3) {
            Q();
            P();
        } else {
            P();
            Q();
        }
        int iP = p();
        int i4 = iP - 1;
        new BitSet(i3).set(0, i3, true);
        if (this.f2683l == 1) {
            RecyclerView recyclerView = this.f1785b;
            Field field = B.f28a;
            if (recyclerView.getLayoutDirection() != 1) {
            }
        }
        if (z3) {
            iP = -1;
        } else {
            i4 = 0;
        }
        if (i4 == iP) {
            return false;
        }
        ((H) o(i4).getLayoutParams()).getClass();
        throw null;
    }

    public final int K(C c3) {
        if (p() == 0) {
            return 0;
        }
        b bVar = this.f2681j;
        boolean z3 = !this.f2689r;
        return AbstractC0119a.i(c3, bVar, O(z3), N(z3), this, this.f2689r);
    }

    public final void L(C c3) {
        if (p() == 0) {
            return;
        }
        boolean z3 = !this.f2689r;
        View viewO = O(z3);
        View viewN = N(z3);
        if (p() == 0 || c3.a() == 0 || viewO == null || viewN == null) {
            return;
        }
        ((u) viewO.getLayoutParams()).getClass();
        throw null;
    }

    public final int M(C c3) {
        if (p() == 0) {
            return 0;
        }
        b bVar = this.f2681j;
        boolean z3 = !this.f2689r;
        return AbstractC0119a.j(c3, bVar, O(z3), N(z3), this, this.f2689r);
    }

    public final View N(boolean z3) {
        int iH = this.f2681j.h();
        int iG = this.f2681j.g();
        View view = null;
        for (int iP = p() - 1; iP >= 0; iP--) {
            View viewO = o(iP);
            int iF = this.f2681j.f(viewO);
            int iE = this.f2681j.e(viewO);
            if (iE > iH && iF < iG) {
                if (iE <= iG || !z3) {
                    return viewO;
                }
                if (view == null) {
                    view = viewO;
                }
            }
        }
        return view;
    }

    public final View O(boolean z3) {
        int iH = this.f2681j.h();
        int iG = this.f2681j.g();
        int iP = p();
        View view = null;
        for (int i3 = 0; i3 < iP; i3++) {
            View viewO = o(i3);
            int iF = this.f2681j.f(viewO);
            if (this.f2681j.e(viewO) > iH && iF < iG) {
                if (iF >= iH || !z3) {
                    return viewO;
                }
                if (view == null) {
                    view = viewO;
                }
            }
        }
        return view;
    }

    public final void P() {
        if (p() == 0) {
            return;
        }
        t.v(o(0));
        throw null;
    }

    public final void Q() {
        int iP = p();
        if (iP == 0) {
            return;
        }
        t.v(o(iP - 1));
        throw null;
    }

    @Override // T.t
    public final void a(String str) {
        RecyclerView recyclerView;
        if (this.f2688q != null || (recyclerView = this.f1785b) == null) {
            return;
        }
        recyclerView.b(str);
    }

    @Override // T.t
    public final boolean b() {
        return this.f2683l == 0;
    }

    @Override // T.t
    public final boolean c() {
        return this.f2683l == 1;
    }

    @Override // T.t
    public final boolean d(u uVar) {
        return uVar instanceof H;
    }

    @Override // T.t
    public final int f(C c3) {
        return K(c3);
    }

    @Override // T.t
    public final void g(C c3) {
        L(c3);
    }

    @Override // T.t
    public final int h(C c3) {
        return M(c3);
    }

    @Override // T.t
    public final int i(C c3) {
        return K(c3);
    }

    @Override // T.t
    public final void j(C c3) {
        L(c3);
    }

    @Override // T.t
    public final int k(C c3) {
        return M(c3);
    }

    @Override // T.t
    public final u l() {
        return this.f2683l == 0 ? new H(-2, -1) : new H(-1, -2);
    }

    @Override // T.t
    public final u m(Context context, AttributeSet attributeSet) {
        return new H(context, attributeSet);
    }

    @Override // T.t
    public final u n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new H((ViewGroup.MarginLayoutParams) layoutParams) : new H(layoutParams);
    }

    @Override // T.t
    public final int q(z zVar, C c3) {
        if (this.f2683l == 1) {
            return this.f2679h;
        }
        super.q(zVar, c3);
        return 1;
    }

    @Override // T.t
    public final int x(z zVar, C c3) {
        if (this.f2683l == 0) {
            return this.f2679h;
        }
        super.x(zVar, c3);
        return 1;
    }

    @Override // T.t
    public final boolean y() {
        return this.f2687p != 0;
    }

    @Override // T.t
    public final void z(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f1785b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f2690s);
        }
        for (int i3 = 0; i3 < this.f2679h; i3++) {
            L l3 = this.f2680i[i3];
            l3.f1712a.clear();
            l3.f1713b = Integer.MIN_VALUE;
            l3.f1714c = Integer.MIN_VALUE;
        }
        recyclerView.requestLayout();
    }
}
