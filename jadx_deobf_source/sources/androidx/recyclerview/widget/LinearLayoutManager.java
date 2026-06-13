package androidx.recyclerview.widget;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import p003A2.AbstractC0010h;
import p024G0.C0214f;
import p056P.AbstractC0602b;
import p071T.AbstractC0754t;
import p071T.C0722C;
import p071T.C0746l;
import p071T.C0747m;
import p071T.C0755u;
import p091a.AbstractC0872a;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends AbstractC0754t {

    /* JADX INFO: renamed from: h */
    public final int f2742h;

    /* JADX INFO: renamed from: i */
    public C0214f f2743i;

    /* JADX INFO: renamed from: j */
    public final AbstractC0602b f2744j;

    /* JADX INFO: renamed from: k */
    public final boolean f2745k;

    /* JADX INFO: renamed from: l */
    public final boolean f2746l = false;

    /* JADX INFO: renamed from: m */
    public boolean f2747m = false;

    /* JADX INFO: renamed from: n */
    public final boolean f2748n = true;

    /* JADX INFO: renamed from: o */
    public C0747m f2749o = null;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.f2742h = 1;
        this.f2745k = false;
        C0746l c0746l = new C0746l(0);
        c0746l.f1857b = -1;
        c0746l.f1858c = Integer.MIN_VALUE;
        c0746l.f1859d = false;
        c0746l.f1860e = false;
        C0746l c0746lM1364w = AbstractC0754t.m1364w(context, attributeSet, i3, i4);
        int i5 = c0746lM1364w.f1857b;
        if (i5 != 0 && i5 != 1) {
            throw new IllegalArgumentException(AbstractC0010h.m15j("invalid orientation:", i5));
        }
        mo1374a(null);
        if (i5 != this.f2742h || this.f2744j == null) {
            this.f2744j = AbstractC0602b.m1145c(this, i5);
            this.f2742h = i5;
            m1372H();
        }
        boolean z3 = c0746lM1364w.f1859d;
        mo1374a(null);
        if (z3 != this.f2745k) {
            this.f2745k = z3;
            m1372H();
        }
        mo2141Q(c0746lM1364w.f1860e);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: A */
    public final void mo1365A(AccessibilityEvent accessibilityEvent) {
        super.mo1365A(accessibilityEvent);
        if (m1388p() > 0) {
            View viewM2149P = m2149P(0, m1388p(), false);
            if (viewM2149P != null) {
                ((C0755u) viewM2149P.getLayoutParams()).getClass();
                throw null;
            }
            accessibilityEvent.setFromIndex(-1);
            View viewM2149P2 = m2149P(m1388p() - 1, -1, false);
            if (viewM2149P2 == null) {
                accessibilityEvent.setToIndex(-1);
            } else {
                ((C0755u) viewM2149P2.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: B */
    public final void mo1366B(Parcelable parcelable) {
        if (parcelable instanceof C0747m) {
            this.f2749o = (C0747m) parcelable;
            m1372H();
        }
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: C */
    public final Parcelable mo1367C() {
        C0747m c0747m = this.f2749o;
        if (c0747m != null) {
            C0747m c0747m2 = new C0747m();
            c0747m2.f1861a = c0747m.f1861a;
            c0747m2.f1862b = c0747m.f1862b;
            c0747m2.f1863c = c0747m.f1863c;
            return c0747m2;
        }
        C0747m c0747m3 = new C0747m();
        if (m1388p() <= 0) {
            c0747m3.f1861a = -1;
            return c0747m3;
        }
        m2146M();
        boolean z3 = this.f2746l;
        c0747m3.f1863c = z3;
        if (!z3) {
            AbstractC0754t.m1363v(m1387o(z3 ? m1388p() - 1 : 0));
            throw null;
        }
        View viewM1387o = m1387o(z3 ? 0 : m1388p() - 1);
        c0747m3.f1862b = this.f2744j.mo1151g() - this.f2744j.mo1149e(viewM1387o);
        AbstractC0754t.m1363v(viewM1387o);
        throw null;
    }

    /* JADX INFO: renamed from: J */
    public final int m2143J(C0722C c0722c) {
        if (m1388p() == 0) {
            return 0;
        }
        m2146M();
        AbstractC0602b abstractC0602b = this.f2744j;
        boolean z3 = !this.f2748n;
        return AbstractC0872a.m1654i(c0722c, abstractC0602b, m2148O(z3), m2147N(z3), this, this.f2748n);
    }

    /* JADX INFO: renamed from: K */
    public final void m2144K(C0722C c0722c) {
        if (m1388p() == 0) {
            return;
        }
        m2146M();
        boolean z3 = !this.f2748n;
        View viewM2148O = m2148O(z3);
        View viewM2147N = m2147N(z3);
        if (m1388p() == 0 || c0722c.m1344a() == 0 || viewM2148O == null || viewM2147N == null) {
            return;
        }
        ((C0755u) viewM2148O.getLayoutParams()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: L */
    public final int m2145L(C0722C c0722c) {
        if (m1388p() == 0) {
            return 0;
        }
        m2146M();
        AbstractC0602b abstractC0602b = this.f2744j;
        boolean z3 = !this.f2748n;
        return AbstractC0872a.m1656j(c0722c, abstractC0602b, m2148O(z3), m2147N(z3), this, this.f2748n);
    }

    /* JADX INFO: renamed from: M */
    public final void m2146M() {
        if (this.f2743i == null) {
            this.f2743i = new C0214f(7);
        }
    }

    /* JADX INFO: renamed from: N */
    public final View m2147N(boolean z3) {
        return this.f2746l ? m2149P(0, m1388p(), z3) : m2149P(m1388p() - 1, -1, z3);
    }

    /* JADX INFO: renamed from: O */
    public final View m2148O(boolean z3) {
        return this.f2746l ? m2149P(m1388p() - 1, -1, z3) : m2149P(0, m1388p(), z3);
    }

    /* JADX INFO: renamed from: P */
    public final View m2149P(int i3, int i4, boolean z3) {
        m2146M();
        int i5 = z3 ? 24579 : 320;
        return this.f2742h == 0 ? this.f1871c.m4041p(i3, i4, i5, 320) : this.f1872d.m4041p(i3, i4, i5, 320);
    }

    /* JADX INFO: renamed from: Q */
    public void mo2141Q(boolean z3) {
        mo1374a(null);
        if (this.f2747m == z3) {
            return;
        }
        this.f2747m = z3;
        m1372H();
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: a */
    public final void mo1374a(String str) {
        RecyclerView recyclerView;
        if (this.f2749o != null || (recyclerView = this.f1870b) == null) {
            return;
        }
        recyclerView.m2152b(str);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: b */
    public final boolean mo1375b() {
        return this.f2742h == 0;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: c */
    public final boolean mo1376c() {
        return this.f2742h == 1;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: f */
    public final int mo1378f(C0722C c0722c) {
        return m2143J(c0722c);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: g */
    public final void mo1379g(C0722C c0722c) {
        m2144K(c0722c);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: h */
    public final int mo1380h(C0722C c0722c) {
        return m2145L(c0722c);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: i */
    public final int mo1381i(C0722C c0722c) {
        return m2143J(c0722c);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: j */
    public final void mo1382j(C0722C c0722c) {
        m2144K(c0722c);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: k */
    public final int mo1383k(C0722C c0722c) {
        return m2145L(c0722c);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: l */
    public C0755u mo1384l() {
        return new C0755u(-2, -2);
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: y */
    public final boolean mo1395y() {
        return true;
    }

    @Override // p071T.AbstractC0754t
    /* JADX INFO: renamed from: z */
    public final void mo1396z(RecyclerView recyclerView) {
    }
}
