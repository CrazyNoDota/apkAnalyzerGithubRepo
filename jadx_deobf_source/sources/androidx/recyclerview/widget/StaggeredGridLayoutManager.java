package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.lang.reflect.Field;
import java.util.BitSet;
import p004B.AbstractC0024B;
import p004B.C0059l;
import p009C0.RunnableC0097c;
import p056P.AbstractC0602b;
import p071T.AbstractC0754t;
import p071T.C0722C;
import p071T.C0727H;
import p071T.C0729J;
import p071T.C0730K;
import p071T.C0731L;
import p071T.C0746l;
import p071T.C0755u;
import p071T.C0760z;
import p091a.AbstractC0872a;
import p180y1.C2169d;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends AbstractC0754t {

    /* JADX INFO: renamed from: h */
    public final int f2810h;

    /* JADX INFO: renamed from: i */
    public final C0731L[] f2811i;

    /* JADX INFO: renamed from: j */
    public final AbstractC0602b f2812j;

    /* JADX INFO: renamed from: k */
    public final AbstractC0602b f2813k;

    /* JADX INFO: renamed from: l */
    public final int f2814l;

    /* JADX INFO: renamed from: m */
    public final boolean f2815m;

    /* JADX INFO: renamed from: n */
    public final boolean f2816n = false;

    /* JADX INFO: renamed from: o */
    public final C0729J f2817o;

    /* JADX INFO: renamed from: p */
    public final int f2818p;

    /* JADX INFO: renamed from: q */
    public C0730K f2819q;

    /* JADX INFO: renamed from: r */
    public final boolean f2820r;

    /* JADX INFO: renamed from: s */
    public final RunnableC0097c f2821s;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.f2810h = -1;
        this.f2815m = false;
        C0729J c0729j = new C0729J();
        this.f2817o = c0729j;
        this.f2818p = 2;
        new Rect();
        new C2169d(8, this);
        this.f2820r = true;
        this.f2821s = new RunnableC0097c(8, this);
        C0746l c0746lM1364w = AbstractC0754t.m1364w(context, attributeSet, i3, i4);
        int i5 = c0746lM1364w.f1857b;
        if (i5 != 0 && i5 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo1374a(null);
        if (i5 != this.f2814l) {
            this.f2814l = i5;
            AbstractC0602b abstractC0602b = this.f2812j;
            this.f2812j = this.f2813k;
            this.f2813k = abstractC0602b;
            m1372H();
        }
        int i6 = c0746lM1364w.f1858c;
        mo1374a(null);
        if (i6 != this.f2810h) {
            c0729j.f1779a = null;
            m1372H();
            this.f2810h = i6;
            new BitSet(this.f2810h);
            this.f2811i = new C0731L[this.f2810h];
            for (int i7 = 0; i7 < this.f2810h; i7++) {
                this.f2811i[i7] = new C0731L(this, i7);
            }
            m1372H();
        }
        boolean z3 = c0746lM1364w.f1859d;
        mo1374a(null);
        C0730K c0730k = this.f2819q;
        if (c0730k != null && c0730k.f1787h != z3) {
            c0730k.f1787h = z3;
        }
        this.f2815m = z3;
        m1372H();
        C0059l c0059l = new C0059l(1);
        c0059l.f83b = 0;
        c0059l.f84c = 0;
        this.f2812j = AbstractC0602b.m1145c(this, this.f2814l);
        this.f2813k = AbstractC0602b.m1145c(this, 1 - this.f2814l);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: A */
    public final void mo1365A(AccessibilityEvent accessibilityEvent) {
        super.mo1365A(accessibilityEvent);
        if (m1388p() > 0) {
            View viewM2174O = m2174O(false);
            View viewM2173N = m2173N(false);
            if (viewM2174O == null || viewM2173N == null) {
                return;
            }
            ((C0755u) viewM2174O.getLayoutParams()).getClass();
            throw null;
        }
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: B */
    public final void mo1366B(Parcelable parcelable) {
        if (parcelable instanceof C0730K) {
            this.f2819q = (C0730K) parcelable;
            m1372H();
        }
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: C */
    public final Parcelable mo1367C() {
        C0730K c0730k = this.f2819q;
        if (c0730k != null) {
            C0730K c0730k2 = new C0730K();
            c0730k2.f1782c = c0730k.f1782c;
            c0730k2.f1780a = c0730k.f1780a;
            c0730k2.f1781b = c0730k.f1781b;
            c0730k2.f1783d = c0730k.f1783d;
            c0730k2.f1784e = c0730k.f1784e;
            c0730k2.f1785f = c0730k.f1785f;
            c0730k2.f1787h = c0730k.f1787h;
            c0730k2.f1788i = c0730k.f1788i;
            c0730k2.f1789j = c0730k.f1789j;
            c0730k2.f1786g = c0730k.f1786g;
            return c0730k2;
        }
        C0730K c0730k3 = new C0730K();
        c0730k3.f1787h = this.f2815m;
        c0730k3.f1788i = false;
        c0730k3.f1789j = false;
        c0730k3.f1784e = 0;
        if (m1388p() > 0) {
            m2175P();
            c0730k3.f1780a = 0;
            View viewM2173N = this.f2816n ? m2173N(true) : m2174O(true);
            if (viewM2173N != null) {
                ((C0755u) viewM2173N.getLayoutParams()).getClass();
                throw null;
            }
            c0730k3.f1781b = -1;
            int i3 = this.f2810h;
            c0730k3.f1782c = i3;
            c0730k3.f1783d = new int[i3];
            for (int i4 = 0; i4 < this.f2810h; i4++) {
                C0731L c0731l = this.f2811i[i4];
                int iMo1152h = c0731l.f1791b;
                if (iMo1152h == Integer.MIN_VALUE) {
                    if (c0731l.f1790a.size() == 0) {
                        iMo1152h = Integer.MIN_VALUE;
                    } else {
                        View view = (View) c0731l.f1790a.get(0);
                        C0727H c0727h = (C0727H) view.getLayoutParams();
                        c0731l.f1791b = c0731l.f1794e.f2812j.mo1150f(view);
                        c0727h.getClass();
                        iMo1152h = c0731l.f1791b;
                    }
                }
                if (iMo1152h != Integer.MIN_VALUE) {
                    iMo1152h -= this.f2812j.mo1152h();
                }
                c0730k3.f1783d[i4] = iMo1152h;
            }
        } else {
            c0730k3.f1780a = -1;
            c0730k3.f1781b = -1;
            c0730k3.f1782c = 0;
        }
        return c0730k3;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: D */
    public final void mo1368D(int i3) {
        if (i3 == 0) {
            m2169J();
        }
    }

    /* JADX INFO: renamed from: J */
    public final boolean m2169J() {
        int i3 = this.f2810h;
        boolean z3 = this.f2816n;
        if (m1388p() == 0 || this.f2818p == 0 || !this.f1873e) {
            return false;
        }
        if (z3) {
            m2176Q();
            m2175P();
        } else {
            m2175P();
            m2176Q();
        }
        int iM1388p = m1388p();
        int i4 = iM1388p - 1;
        new BitSet(i3).set(0, i3, true);
        if (this.f2814l == 1) {
            RecyclerView recyclerView = this.f1870b;
            Field field = AbstractC0024B.f28a;
            if (recyclerView.getLayoutDirection() != 1) {
            }
        }
        if (z3) {
            iM1388p = -1;
        } else {
            i4 = 0;
        }
        if (i4 == iM1388p) {
            return false;
        }
        ((C0727H) m1387o(i4).getLayoutParams()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: K */
    public final int m2170K(C0722C c0722c) {
        if (m1388p() == 0) {
            return 0;
        }
        AbstractC0602b abstractC0602b = this.f2812j;
        boolean z3 = !this.f2820r;
        return AbstractC0872a.m1654i(c0722c, abstractC0602b, m2174O(z3), m2173N(z3), this, this.f2820r);
    }

    /* JADX INFO: renamed from: L */
    public final void m2171L(C0722C c0722c) {
        if (m1388p() == 0) {
            return;
        }
        boolean z3 = !this.f2820r;
        View viewM2174O = m2174O(z3);
        View viewM2173N = m2173N(z3);
        if (m1388p() == 0 || c0722c.m1344a() == 0 || viewM2174O == null || viewM2173N == null) {
            return;
        }
        ((C0755u) viewM2174O.getLayoutParams()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: M */
    public final int m2172M(C0722C c0722c) {
        if (m1388p() == 0) {
            return 0;
        }
        AbstractC0602b abstractC0602b = this.f2812j;
        boolean z3 = !this.f2820r;
        return AbstractC0872a.m1656j(c0722c, abstractC0602b, m2174O(z3), m2173N(z3), this, this.f2820r);
    }

    /* JADX INFO: renamed from: N */
    public final View m2173N(boolean z3) {
        int iMo1152h = this.f2812j.mo1152h();
        int iMo1151g = this.f2812j.mo1151g();
        View view = null;
        for (int iM1388p = m1388p() - 1; iM1388p >= 0; iM1388p--) {
            View viewM1387o = m1387o(iM1388p);
            int iMo1150f = this.f2812j.mo1150f(viewM1387o);
            int iMo1149e = this.f2812j.mo1149e(viewM1387o);
            if (iMo1149e > iMo1152h && iMo1150f < iMo1151g) {
                if (iMo1149e <= iMo1151g || !z3) {
                    return viewM1387o;
                }
                if (view == null) {
                    view = viewM1387o;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: O */
    public final View m2174O(boolean z3) {
        int iMo1152h = this.f2812j.mo1152h();
        int iMo1151g = this.f2812j.mo1151g();
        int iM1388p = m1388p();
        View view = null;
        for (int i3 = 0; i3 < iM1388p; i3++) {
            View viewM1387o = m1387o(i3);
            int iMo1150f = this.f2812j.mo1150f(viewM1387o);
            if (this.f2812j.mo1149e(viewM1387o) > iMo1152h && iMo1150f < iMo1151g) {
                if (iMo1150f >= iMo1152h || !z3) {
                    return viewM1387o;
                }
                if (view == null) {
                    view = viewM1387o;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: P */
    public final void m2175P() {
        if (m1388p() == 0) {
            return;
        }
        AbstractC0754t.m1363v(m1387o(0));
        throw null;
    }

    /* JADX INFO: renamed from: Q */
    public final void m2176Q() {
        int iM1388p = m1388p();
        if (iM1388p == 0) {
            return;
        }
        AbstractC0754t.m1363v(m1387o(iM1388p - 1));
        throw null;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: a */
    public final void mo1374a(String str) {
        RecyclerView recyclerView;
        if (this.f2819q != null || (recyclerView = this.f1870b) == null) {
            return;
        }
        recyclerView.m2152b(str);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: b */
    public final boolean mo1375b() {
        return this.f2814l == 0;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: c */
    public final boolean mo1376c() {
        return this.f2814l == 1;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: d */
    public final boolean mo1377d(C0755u c0755u) {
        return c0755u instanceof C0727H;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: f */
    public final int mo1378f(C0722C c0722c) {
        return m2170K(c0722c);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: g */
    public final void mo1379g(C0722C c0722c) {
        m2171L(c0722c);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: h */
    public final int mo1380h(C0722C c0722c) {
        return m2172M(c0722c);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: i */
    public final int mo1381i(C0722C c0722c) {
        return m2170K(c0722c);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: j */
    public final void mo1382j(C0722C c0722c) {
        m2171L(c0722c);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: k */
    public final int mo1383k(C0722C c0722c) {
        return m2172M(c0722c);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: l */
    public final C0755u mo1384l() {
        return this.f2814l == 0 ? new C0727H(-2, -1) : new C0727H(-1, -2);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: m */
    public final C0755u mo1385m(Context context, AttributeSet attributeSet) {
        return new C0727H(context, attributeSet);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: n */
    public final C0755u mo1386n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0727H((ViewGroup.MarginLayoutParams) layoutParams) : new C0727H(layoutParams);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: q */
    public final int mo1389q(C0760z c0760z, C0722C c0722c) {
        if (this.f2814l == 1) {
            return this.f2810h;
        }
        super.mo1389q(c0760z, c0722c);
        return 1;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: x */
    public final int mo1394x(C0760z c0760z, C0722C c0722c) {
        if (this.f2814l == 0) {
            return this.f2810h;
        }
        super.mo1394x(c0760z, c0722c);
        return 1;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: y */
    public final boolean mo1395y() {
        return this.f2818p != 0;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: z */
    public final void mo1396z(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f1870b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f2821s);
        }
        for (int i3 = 0; i3 < this.f2810h; i3++) {
            C0731L c0731l = this.f2811i[i3];
            c0731l.f1790a.clear();
            c0731l.f1791b = Integer.MIN_VALUE;
            c0731l.f1792c = Integer.MIN_VALUE;
        }
        recyclerView.requestLayout();
    }
}
