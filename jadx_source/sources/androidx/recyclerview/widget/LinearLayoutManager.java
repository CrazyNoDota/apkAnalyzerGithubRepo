package androidx.recyclerview.widget;

import A2.h;
import G0.f;
import P.b;
import T.C;
import T.C0113l;
import T.C0114m;
import T.t;
import T.u;
import a.AbstractC0119a;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f2616i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f2617j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f2618k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2619l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2620m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2621n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0114m f2622o = null;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.f2615h = 1;
        this.f2618k = false;
        C0113l c0113l = new C0113l(0);
        c0113l.f1773b = -1;
        c0113l.f1774c = Integer.MIN_VALUE;
        c0113l.f1775d = false;
        c0113l.e = false;
        C0113l c0113lW = t.w(context, attributeSet, i3, i4);
        int i5 = c0113lW.f1773b;
        if (i5 != 0 && i5 != 1) {
            throw new IllegalArgumentException(h.j("invalid orientation:", i5));
        }
        a(null);
        if (i5 != this.f2615h || this.f2617j == null) {
            this.f2617j = b.c(this, i5);
            this.f2615h = i5;
            H();
        }
        boolean z3 = c0113lW.f1775d;
        a(null);
        if (z3 != this.f2618k) {
            this.f2618k = z3;
            H();
        }
        Q(c0113lW.e);
    }

    @Override // T.t
    public final void A(AccessibilityEvent accessibilityEvent) {
        super.A(accessibilityEvent);
        if (p() > 0) {
            View viewP = P(0, p(), false);
            if (viewP != null) {
                ((u) viewP.getLayoutParams()).getClass();
                throw null;
            }
            accessibilityEvent.setFromIndex(-1);
            View viewP2 = P(p() - 1, -1, false);
            if (viewP2 == null) {
                accessibilityEvent.setToIndex(-1);
            } else {
                ((u) viewP2.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    @Override // T.t
    public final void B(Parcelable parcelable) {
        if (parcelable instanceof C0114m) {
            this.f2622o = (C0114m) parcelable;
            H();
        }
    }

    @Override // T.t
    public final Parcelable C() {
        C0114m c0114m = this.f2622o;
        if (c0114m != null) {
            C0114m c0114m2 = new C0114m();
            c0114m2.f1776a = c0114m.f1776a;
            c0114m2.f1777b = c0114m.f1777b;
            c0114m2.f1778c = c0114m.f1778c;
            return c0114m2;
        }
        C0114m c0114m3 = new C0114m();
        if (p() <= 0) {
            c0114m3.f1776a = -1;
            return c0114m3;
        }
        M();
        boolean z3 = this.f2619l;
        c0114m3.f1778c = z3;
        if (!z3) {
            t.v(o(z3 ? p() - 1 : 0));
            throw null;
        }
        View viewO = o(z3 ? 0 : p() - 1);
        c0114m3.f1777b = this.f2617j.g() - this.f2617j.e(viewO);
        t.v(viewO);
        throw null;
    }

    public final int J(C c3) {
        if (p() == 0) {
            return 0;
        }
        M();
        b bVar = this.f2617j;
        boolean z3 = !this.f2621n;
        return AbstractC0119a.i(c3, bVar, O(z3), N(z3), this, this.f2621n);
    }

    public final void K(C c3) {
        if (p() == 0) {
            return;
        }
        M();
        boolean z3 = !this.f2621n;
        View viewO = O(z3);
        View viewN = N(z3);
        if (p() == 0 || c3.a() == 0 || viewO == null || viewN == null) {
            return;
        }
        ((u) viewO.getLayoutParams()).getClass();
        throw null;
    }

    public final int L(C c3) {
        if (p() == 0) {
            return 0;
        }
        M();
        b bVar = this.f2617j;
        boolean z3 = !this.f2621n;
        return AbstractC0119a.j(c3, bVar, O(z3), N(z3), this, this.f2621n);
    }

    public final void M() {
        if (this.f2616i == null) {
            this.f2616i = new f(7);
        }
    }

    public final View N(boolean z3) {
        return this.f2619l ? P(0, p(), z3) : P(p() - 1, -1, z3);
    }

    public final View O(boolean z3) {
        return this.f2619l ? P(p() - 1, -1, z3) : P(0, p(), z3);
    }

    public final View P(int i3, int i4, boolean z3) {
        M();
        int i5 = z3 ? 24579 : 320;
        return this.f2615h == 0 ? this.f1786c.p(i3, i4, i5, 320) : this.f1787d.p(i3, i4, i5, 320);
    }

    public void Q(boolean z3) {
        a(null);
        if (this.f2620m == z3) {
            return;
        }
        this.f2620m = z3;
        H();
    }

    @Override // T.t
    public final void a(String str) {
        RecyclerView recyclerView;
        if (this.f2622o != null || (recyclerView = this.f1785b) == null) {
            return;
        }
        recyclerView.b(str);
    }

    @Override // T.t
    public final boolean b() {
        return this.f2615h == 0;
    }

    @Override // T.t
    public final boolean c() {
        return this.f2615h == 1;
    }

    @Override // T.t
    public final int f(C c3) {
        return J(c3);
    }

    @Override // T.t
    public final void g(C c3) {
        K(c3);
    }

    @Override // T.t
    public final int h(C c3) {
        return L(c3);
    }

    @Override // T.t
    public final int i(C c3) {
        return J(c3);
    }

    @Override // T.t
    public final void j(C c3) {
        K(c3);
    }

    @Override // T.t
    public final int k(C c3) {
        return L(c3);
    }

    @Override // T.t
    public u l() {
        return new u(-2, -2);
    }

    @Override // T.t
    public final boolean y() {
        return true;
    }

    @Override // T.t
    public final void z(RecyclerView recyclerView) {
    }
}
