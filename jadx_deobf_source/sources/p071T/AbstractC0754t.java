package p071T;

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
import p004B.AbstractC0024B;
import p008C.C0087k;
import p009C0.C0098d;
import p040K1.C0448c;
import p068S.AbstractC0701a;
import p183z1.C2186g;

/* JADX INFO: renamed from: T.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0754t {

    /* JADX INFO: renamed from: a */
    public C0098d f1869a;

    /* JADX INFO: renamed from: b */
    public RecyclerView f1870b;

    /* JADX INFO: renamed from: c */
    public final C2186g f1871c;

    /* JADX INFO: renamed from: d */
    public final C2186g f1872d;

    /* JADX INFO: renamed from: e */
    public boolean f1873e;

    /* JADX INFO: renamed from: f */
    public int f1874f;

    /* JADX INFO: renamed from: g */
    public int f1875g;

    public AbstractC0754t() {
        C0448c c0448c = new C0448c(16, this);
        C0087k c0087k = new C0087k(14, this);
        this.f1871c = new C2186g((InterfaceC0733N) c0448c);
        this.f1872d = new C2186g((InterfaceC0733N) c0087k);
        this.f1873e = false;
    }

    /* JADX INFO: renamed from: e */
    public static int m1362e(int i3, int i4, int i5) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i4, i5) : size : Math.min(size, Math.max(i4, i5));
    }

    /* JADX INFO: renamed from: v */
    public static void m1363v(View view) {
        ((C0755u) view.getLayoutParams()).getClass();
        throw null;
    }

    /* JADX INFO: renamed from: w */
    public static C0746l m1364w(Context context, AttributeSet attributeSet, int i3, int i4) {
        C0746l c0746l = new C0746l(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0701a.f1687a, i3, i4);
        c0746l.f1857b = typedArrayObtainStyledAttributes.getInt(0, 1);
        c0746l.f1858c = typedArrayObtainStyledAttributes.getInt(9, 1);
        c0746l.f1859d = typedArrayObtainStyledAttributes.getBoolean(8, false);
        c0746l.f1860e = typedArrayObtainStyledAttributes.getBoolean(10, false);
        typedArrayObtainStyledAttributes.recycle();
        return c0746l;
    }

    /* JADX INFO: renamed from: A */
    public void mo1365A(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f1870b;
        C0760z c0760z = recyclerView.f2782f;
        C0722C c0722c = recyclerView.f2779c0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z3 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f1870b.canScrollVertically(-1) && !this.f1870b.canScrollHorizontally(-1) && !this.f1870b.canScrollHorizontally(1)) {
            z3 = false;
        }
        accessibilityEvent.setScrollable(z3);
        this.f1870b.getClass();
    }

    /* JADX INFO: renamed from: B */
    public abstract void mo1366B(Parcelable parcelable);

    /* JADX INFO: renamed from: C */
    public abstract Parcelable mo1367C();

    /* JADX INFO: renamed from: E */
    public final void m1369E() {
        int iM1388p = m1388p() - 1;
        if (iM1388p < 0) {
            return;
        }
        RecyclerView.m2151j(m1387o(iM1388p));
        throw null;
    }

    /* JADX INFO: renamed from: F */
    public final void m1370F(C0760z c0760z) {
        int size = ((ArrayList) c0760z.f1882h).size();
        int i3 = size - 1;
        ArrayList arrayList = (ArrayList) c0760z.f1882h;
        if (i3 >= 0) {
            arrayList.get(i3).getClass();
            throw new ClassCastException();
        }
        arrayList.clear();
        if (size > 0) {
            this.f1870b.invalidate();
        }
    }

    /* JADX INFO: renamed from: G */
    public final boolean m1371G(RecyclerView recyclerView, View view, Rect rect, boolean z3, boolean z4) {
        int iM1391s = m1391s();
        int iM1393u = m1393u();
        int iM1392t = this.f1874f - m1392t();
        int iM1390r = this.f1875g - m1390r();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i3 = left - iM1391s;
        int iMin = Math.min(0, i3);
        int i4 = top - iM1393u;
        int iMin2 = Math.min(0, i4);
        int i5 = iWidth - iM1392t;
        int iMax = Math.max(0, i5);
        int iMax2 = Math.max(0, iHeight - iM1390r);
        RecyclerView recyclerView2 = this.f1870b;
        Field field = AbstractC0024B.f28a;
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
            int iM1391s2 = m1391s();
            int iM1393u2 = m1393u();
            int iM1392t2 = this.f1874f - m1392t();
            int iM1390r2 = this.f1875g - m1390r();
            Rect rect2 = this.f1870b.f2794l;
            int[] iArr2 = RecyclerView.f2750m0;
            C0755u c0755u = (C0755u) focusedChild.getLayoutParams();
            Rect rect3 = c0755u.f1876a;
            rect2.set((focusedChild.getLeft() - rect3.left) - ((ViewGroup.MarginLayoutParams) c0755u).leftMargin, (focusedChild.getTop() - rect3.top) - ((ViewGroup.MarginLayoutParams) c0755u).topMargin, focusedChild.getRight() + rect3.right + ((ViewGroup.MarginLayoutParams) c0755u).rightMargin, focusedChild.getBottom() + rect3.bottom + ((ViewGroup.MarginLayoutParams) c0755u).bottomMargin);
            if (rect2.left - i6 >= iM1392t2 || rect2.right - i6 <= iM1391s2 || rect2.top - i7 >= iM1390r2 || rect2.bottom - i7 <= iM1393u2) {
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
        recyclerView.m2167r(i6, i7);
        return true;
    }

    /* JADX INFO: renamed from: H */
    public final void m1372H() {
        RecyclerView recyclerView = this.f1870b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m1373I(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f1870b = null;
            this.f1869a = null;
            this.f1874f = 0;
            this.f1875g = 0;
            return;
        }
        this.f1870b = recyclerView;
        this.f1869a = recyclerView.f2788i;
        this.f1874f = recyclerView.getWidth();
        this.f1875g = recyclerView.getHeight();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo1374a(String str);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo1375b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1376c();

    /* JADX INFO: renamed from: d */
    public boolean mo1377d(C0755u c0755u) {
        return c0755u != null;
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo1378f(C0722C c0722c);

    /* JADX INFO: renamed from: g */
    public abstract void mo1379g(C0722C c0722c);

    /* JADX INFO: renamed from: h */
    public abstract int mo1380h(C0722C c0722c);

    /* JADX INFO: renamed from: i */
    public abstract int mo1381i(C0722C c0722c);

    /* JADX INFO: renamed from: j */
    public abstract void mo1382j(C0722C c0722c);

    /* JADX INFO: renamed from: k */
    public abstract int mo1383k(C0722C c0722c);

    /* JADX INFO: renamed from: l */
    public abstract C0755u mo1384l();

    /* JADX INFO: renamed from: m */
    public C0755u mo1385m(Context context, AttributeSet attributeSet) {
        return new C0755u(context, attributeSet);
    }

    /* JADX INFO: renamed from: n */
    public C0755u mo1386n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0755u ? new C0755u((C0755u) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0755u((ViewGroup.MarginLayoutParams) layoutParams) : new C0755u(layoutParams);
    }

    /* JADX INFO: renamed from: o */
    public final View m1387o(int i3) {
        C0098d c0098d = this.f1869a;
        if (c0098d == null) {
            return null;
        }
        int i4 = -1;
        if (i3 >= 0) {
            int childCount = ((RecyclerView) ((C0087k) c0098d.f125h).f107g).getChildCount();
            int i5 = i3;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                C0736b c0736b = (C0736b) c0098d.f124g;
                int iM1348a = i3 - (i5 - c0736b.m1348a(i5));
                if (iM1348a == 0) {
                    i4 = i5;
                    while (c0736b.m1349b(i4)) {
                        i4++;
                    }
                } else {
                    i5 += iM1348a;
                }
            }
        }
        return ((RecyclerView) ((C0087k) c0098d.f125h).f107g).getChildAt(i4);
    }

    /* JADX INFO: renamed from: p */
    public final int m1388p() {
        C0098d c0098d = this.f1869a;
        if (c0098d != null) {
            return ((RecyclerView) ((C0087k) c0098d.f125h).f107g).getChildCount() - ((ArrayList) c0098d.f126i).size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public int mo1389q(C0760z c0760z, C0722C c0722c) {
        RecyclerView recyclerView = this.f1870b;
        if (recyclerView == null) {
            return 1;
        }
        recyclerView.getClass();
        return 1;
    }

    /* JADX INFO: renamed from: r */
    public final int m1390r() {
        RecyclerView recyclerView = this.f1870b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    /* JADX INFO: renamed from: s */
    public final int m1391s() {
        RecyclerView recyclerView = this.f1870b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    /* JADX INFO: renamed from: t */
    public final int m1392t() {
        RecyclerView recyclerView = this.f1870b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    /* JADX INFO: renamed from: u */
    public final int m1393u() {
        RecyclerView recyclerView = this.f1870b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    /* JADX INFO: renamed from: x */
    public int mo1394x(C0760z c0760z, C0722C c0722c) {
        RecyclerView recyclerView = this.f1870b;
        if (recyclerView == null) {
            return 1;
        }
        recyclerView.getClass();
        return 1;
    }

    /* JADX INFO: renamed from: y */
    public abstract boolean mo1395y();

    /* JADX INFO: renamed from: z */
    public abstract void mo1396z(RecyclerView recyclerView);

    /* JADX INFO: renamed from: D */
    public void mo1368D(int i3) {
    }
}
