package androidx.recyclerview.widget;

import A2.h;
import K1.c;
import T.C;
import T.C0112k;
import T.t;
import T.u;
import T.z;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import k.d0;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2613p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f2614q;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.f2613p = -1;
        new SparseIntArray();
        new SparseIntArray();
        c cVar = new c(15);
        this.f2614q = cVar;
        new Rect();
        int i5 = t.w(context, attributeSet, i3, i4).f1774c;
        if (i5 == this.f2613p) {
            return;
        }
        if (i5 < 1) {
            throw new IllegalArgumentException(h.j("Span count should be at least 1. Provided ", i5));
        }
        this.f2613p = i5;
        ((SparseIntArray) cVar.f970g).clear();
        H();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q(boolean z3) {
        if (z3) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.Q(false);
    }

    public final int R(z zVar, C c3, int i3) {
        boolean z3 = c3.f1687c;
        c cVar = this.f2614q;
        if (!z3) {
            int i4 = this.f2613p;
            cVar.getClass();
            return c.w(i3, i4);
        }
        RecyclerView recyclerView = (RecyclerView) zVar.f1799k;
        if (i3 < 0 || i3 >= recyclerView.f2651c0.a()) {
            StringBuilder sbD = d0.d(i3, "invalid position ", ". State item count is ");
            sbD.append(recyclerView.f2651c0.a());
            sbD.append(recyclerView.h());
            throw new IndexOutOfBoundsException(sbD.toString());
        }
        int iQ = !recyclerView.f2651c0.f1687c ? i3 : recyclerView.f2657h.q(i3, 0);
        if (iQ != -1) {
            int i5 = this.f2613p;
            cVar.getClass();
            return c.w(iQ, i5);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i3);
        return 0;
    }

    @Override // T.t
    public final boolean d(u uVar) {
        return uVar instanceof C0112k;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, T.t
    public final u l() {
        return this.f2615h == 0 ? new C0112k(-2, -1) : new C0112k(-1, -2);
    }

    @Override // T.t
    public final u m(Context context, AttributeSet attributeSet) {
        return new C0112k(context, attributeSet);
    }

    @Override // T.t
    public final u n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0112k((ViewGroup.MarginLayoutParams) layoutParams) : new C0112k(layoutParams);
    }

    @Override // T.t
    public final int q(z zVar, C c3) {
        if (this.f2615h == 1) {
            return this.f2613p;
        }
        if (c3.a() < 1) {
            return 0;
        }
        return R(zVar, c3, c3.a() - 1) + 1;
    }

    @Override // T.t
    public final int x(z zVar, C c3) {
        if (this.f2615h == 0) {
            return this.f2613p;
        }
        if (c3.a() < 1) {
            return 0;
        }
        return R(zVar, c3, c3.a() - 1) + 1;
    }
}
