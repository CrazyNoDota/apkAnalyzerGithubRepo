package T;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0.d f1784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f1785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z1.g f1786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z1.g f1787d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1789g;

    public t() {
        K1.c cVar = new K1.c(16, this);
        C.k kVar = new C.k(14, this);
        this.f1786c = new z1.g((N) cVar);
        this.f1787d = new z1.g((N) kVar);
        this.e = false;
    }

    public static int e(int i3, int i4, int i5) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i4, i5) : size : Math.min(size, Math.max(i4, i5));
    }

    public static void v(View view) {
        ((u) view.getLayoutParams()).getClass();
        throw null;
    }

    public static C0113l w(Context context, AttributeSet attributeSet, int i3, int i4) {
        C0113l c0113l = new C0113l(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, S.a.f1617a, i3, i4);
        c0113l.f1773b = typedArrayObtainStyledAttributes.getInt(0, 1);
        c0113l.f1774c = typedArrayObtainStyledAttributes.getInt(9, 1);
        c0113l.f1775d = typedArrayObtainStyledAttributes.getBoolean(8, false);
        c0113l.e = typedArrayObtainStyledAttributes.getBoolean(10, false);
        typedArrayObtainStyledAttributes.recycle();
        return c0113l;
    }

    public void A(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f1785b;
        z zVar = recyclerView.f2654f;
        C c3 = recyclerView.f2651c0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z3 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f1785b.canScrollVertically(-1) && !this.f1785b.canScrollHorizontally(-1) && !this.f1785b.canScrollHorizontally(1)) {
            z3 = false;
        }
        accessibilityEvent.setScrollable(z3);
        this.f1785b.getClass();
    }

    public abstract void B(Parcelable parcelable);

    public abstract Parcelable C();

    public final void E() {
        int iP = p() - 1;
        if (iP < 0) {
            return;
        }
        RecyclerView.j(o(iP));
        throw null;
    }

    public final void F(z zVar) {
        int size = ((ArrayList) zVar.f1796h).size();
        int i3 = size - 1;
        ArrayList arrayList = (ArrayList) zVar.f1796h;
        if (i3 >= 0) {
            arrayList.get(i3).getClass();
            throw new ClassCastException();
        }
        arrayList.clear();
        if (size > 0) {
            this.f1785b.invalidate();
        }
    }

    public final boolean G(RecyclerView recyclerView, View view, Rect rect, boolean z3, boolean z4) {
        int iS = s();
        int iU = u();
        int iT = this.f1788f - t();
        int iR = this.f1789g - r();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i3 = left - iS;
        int iMin = Math.min(0, i3);
        int i4 = top - iU;
        int iMin2 = Math.min(0, i4);
        int i5 = iWidth - iT;
        int iMax = Math.max(0, i5);
        int iMax2 = Math.max(0, iHeight - iR);
        RecyclerView recyclerView2 = this.f1785b;
        Field field = B.B.f28a;
        if (recyclerView2.getLayoutDirection() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i3, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i5);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i4, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i6 = iArr[0];
        int i7 = iArr[1];
        if (z4) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iS2 = s();
            int iU2 = u();
            int iT2 = this.f1788f - t();
            int iR2 = this.f1789g - r();
            Rect rect2 = this.f1785b.f2665l;
            int[] iArr2 = RecyclerView.f2623m0;
            u uVar = (u) focusedChild.getLayoutParams();
            Rect rect3 = uVar.f1790a;
            rect2.set((focusedChild.getLeft() - rect3.left) - ((ViewGroup.MarginLayoutParams) uVar).leftMargin, (focusedChild.getTop() - rect3.top) - ((ViewGroup.MarginLayoutParams) uVar).topMargin, focusedChild.getRight() + rect3.right + ((ViewGroup.MarginLayoutParams) uVar).rightMargin, focusedChild.getBottom() + rect3.bottom + ((ViewGroup.MarginLayoutParams) uVar).bottomMargin);
            if (rect2.left - i6 >= iT2 || rect2.right - i6 <= iS2 || rect2.top - i7 >= iR2 || rect2.bottom - i7 <= iU2) {
                return false;
            }
        }
        if (i6 == 0 && i7 == 0) {
            return false;
        }
        if (z3) {
            recyclerView.scrollBy(i6, i7);
            return true;
        }
        recyclerView.r(i6, i7);
        return true;
    }

    public final void H() {
        RecyclerView recyclerView = this.f1785b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public final void I(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f1785b = null;
            this.f1784a = null;
            this.f1788f = 0;
            this.f1789g = 0;
            return;
        }
        this.f1785b = recyclerView;
        this.f1784a = recyclerView.f2659i;
        this.f1788f = recyclerView.getWidth();
        this.f1789g = recyclerView.getHeight();
    }

    public abstract void a(String str);

    public abstract boolean b();

    public abstract boolean c();

    public boolean d(u uVar) {
        return uVar != null;
    }

    public abstract int f(C c3);

    public abstract void g(C c3);

    public abstract int h(C c3);

    public abstract int i(C c3);

    public abstract void j(C c3);

    public abstract int k(C c3);

    public abstract u l();

    public u m(Context context, AttributeSet attributeSet) {
        return new u(context, attributeSet);
    }

    public u n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof u ? new u((u) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new u((ViewGroup.MarginLayoutParams) layoutParams) : new u(layoutParams);
    }

    public final View o(int i3) {
        C0.d dVar = this.f1784a;
        if (dVar == null) {
            return null;
        }
        int i4 = -1;
        if (i3 >= 0) {
            int childCount = ((RecyclerView) ((C.k) dVar.f116h).f99g).getChildCount();
            int i5 = i3;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                C0103b c0103b = (C0103b) dVar.f115g;
                int iA = i3 - (i5 - c0103b.a(i5));
                if (iA == 0) {
                    i4 = i5;
                    while (c0103b.b(i4)) {
                        i4++;
                    }
                } else {
                    i5 += iA;
                }
            }
        }
        return ((RecyclerView) ((C.k) dVar.f116h).f99g).getChildAt(i4);
    }

    public final int p() {
        C0.d dVar = this.f1784a;
        if (dVar != null) {
            return ((RecyclerView) ((C.k) dVar.f116h).f99g).getChildCount() - ((ArrayList) dVar.f117i).size();
        }
        return 0;
    }

    public int q(z zVar, C c3) {
        RecyclerView recyclerView = this.f1785b;
        if (recyclerView == null) {
            return 1;
        }
        recyclerView.getClass();
        return 1;
    }

    public final int r() {
        RecyclerView recyclerView = this.f1785b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int s() {
        RecyclerView recyclerView = this.f1785b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int t() {
        RecyclerView recyclerView = this.f1785b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int u() {
        RecyclerView recyclerView = this.f1785b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int x(z zVar, C c3) {
        RecyclerView recyclerView = this.f1785b;
        if (recyclerView == null) {
            return 1;
        }
        recyclerView.getClass();
        return 1;
    }

    public abstract boolean y();

    public abstract void z(RecyclerView recyclerView);

    public void D(int i3) {
    }
}
