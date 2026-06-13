package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import b0.o;
import j.InterfaceC0409i;
import j.MenuC0410j;
import j.MenuItemC0411k;
import k.C;
import k.C0461f;
import k.C0463h;
import k.C0464i;
import k.C0466k;
import k.D;
import k.InterfaceC0465j;
import k.InterfaceC0467l;
import k.v0;
import y1.d;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends D implements InterfaceC0409i {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f2197A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f2198B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public InterfaceC0467l f2199C;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public MenuC0410j f2200u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Context f2201v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C0464i f2202x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2203y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2204z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f2197A = (int) (56.0f * f2);
        this.f2198B = (int) (f2 * 4.0f);
        this.f2201v = context;
        this.w = 0;
    }

    public static C0466k h() {
        C0466k c0466k = new C0466k(-2);
        c0466k.f4402c = false;
        c0466k.f4265b = 16;
        return c0466k;
    }

    public static C0466k i(ViewGroup.LayoutParams layoutParams) {
        C0466k c0466k;
        if (layoutParams == null) {
            return h();
        }
        if (layoutParams instanceof C0466k) {
            C0466k c0466k2 = (C0466k) layoutParams;
            c0466k = new C0466k(c0466k2);
            c0466k.f4402c = c0466k2.f4402c;
        } else {
            c0466k = new C0466k(layoutParams);
        }
        if (c0466k.f4265b <= 0) {
            c0466k.f4265b = 16;
        }
        return c0466k;
    }

    @Override // j.InterfaceC0409i
    public final boolean a(MenuItemC0411k menuItemC0411k) {
        return this.f2200u.p(menuItemC0411k, null, 0);
    }

    @Override // k.D, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0466k;
    }

    @Override // k.D
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ C generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // k.D
    /* JADX INFO: renamed from: e */
    public final C generateLayoutParams(AttributeSet attributeSet) {
        return new C0466k(getContext(), attributeSet);
    }

    @Override // k.D
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ C generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    @Override // k.D, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // k.D, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public Menu getMenu() {
        if (this.f2200u == null) {
            Context context = getContext();
            MenuC0410j menuC0410j = new MenuC0410j(context);
            this.f2200u = menuC0410j;
            menuC0410j.e = new o(7, this);
            C0464i c0464i = new C0464i(context);
            this.f2202x = c0464i;
            c0464i.f4391p = true;
            c0464i.f4392q = true;
            c0464i.f4385j = new d(13);
            this.f2200u.b(c0464i, this.f2201v);
            C0464i c0464i2 = this.f2202x;
            c0464i2.f4387l = this;
            this.f2200u = c0464i2.f4383h;
        }
        return this.f2200u;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C0464i c0464i = this.f2202x;
        C0463h c0463h = c0464i.f4388m;
        if (c0463h != null) {
            return c0463h.getDrawable();
        }
        if (c0464i.f4390o) {
            return c0464i.f4389n;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.w;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean j(int i3) {
        boolean zA = false;
        if (i3 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i3 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i3);
        if (i3 < getChildCount() && (childAt instanceof InterfaceC0465j)) {
            zA = ((InterfaceC0465j) childAt).a();
        }
        return (i3 <= 0 || !(childAt2 instanceof InterfaceC0465j)) ? zA : zA | ((InterfaceC0465j) childAt2).b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0464i c0464i = this.f2202x;
        if (c0464i != null) {
            c0464i.f();
            C0461f c0461f = this.f2202x.w;
            if (c0461f == null || !c0461f.b()) {
                return;
            }
            this.f2202x.g();
            this.f2202x.h();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0464i c0464i = this.f2202x;
        if (c0464i != null) {
            c0464i.g();
            C0461f c0461f = c0464i.f4398x;
            if (c0461f == null || !c0461f.b()) {
                return;
            }
            c0461f.f4183i.dismiss();
        }
    }

    @Override // k.D, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int width;
        int paddingLeft;
        if (!this.f2203y) {
            super.onLayout(z3, i3, i4, i5, i6);
            return;
        }
        int childCount = getChildCount();
        int i7 = (i6 - i4) / 2;
        int dividerWidth = getDividerWidth();
        int i8 = i5 - i3;
        int paddingRight = (i8 - getPaddingRight()) - getPaddingLeft();
        boolean zA = v0.a(this);
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C0466k c0466k = (C0466k) childAt.getLayoutParams();
                if (c0466k.f4402c) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (j(i11)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0466k).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0466k).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i12 = i7 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i12, width, measuredHeight + i12);
                    paddingRight -= measuredWidth;
                    i9 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0466k).leftMargin) + ((ViewGroup.MarginLayoutParams) c0466k).rightMargin;
                    j(i11);
                    i10++;
                }
            }
        }
        if (childCount == 1 && i9 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i13 = (i8 / 2) - (measuredWidth2 / 2);
            int i14 = i7 - (measuredHeight2 / 2);
            childAt2.layout(i13, i14, measuredWidth2 + i13, measuredHeight2 + i14);
            return;
        }
        int i15 = i10 - (i9 ^ 1);
        int iMax = Math.max(0, i15 > 0 ? paddingRight / i15 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt3 = getChildAt(i16);
                C0466k c0466k2 = (C0466k) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0466k2.f4402c) {
                    int i17 = width2 - ((ViewGroup.MarginLayoutParams) c0466k2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i18 = i7 - (measuredHeight3 / 2);
                    childAt3.layout(i17 - measuredWidth3, i18, i17, measuredHeight3 + i18);
                    width2 = i17 - ((measuredWidth3 + ((ViewGroup.MarginLayoutParams) c0466k2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt4 = getChildAt(i19);
            C0466k c0466k3 = (C0466k) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0466k3.f4402c) {
                int i20 = paddingLeft2 + ((ViewGroup.MarginLayoutParams) c0466k3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i21 = i7 - (measuredHeight4 / 2);
                childAt4.layout(i20, i21, i20 + measuredWidth4, measuredHeight4 + i21);
                paddingLeft2 = measuredWidth4 + ((ViewGroup.MarginLayoutParams) c0466k3).rightMargin + iMax + i20;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v36 */
    @Override // k.D, android.view.View
    public final void onMeasure(int i3, int i4) {
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        int i7;
        int i8;
        int i9;
        ?? r4;
        int i10;
        int i11;
        int i12;
        MenuC0410j menuC0410j;
        boolean z5 = this.f2203y;
        boolean z6 = View.MeasureSpec.getMode(i3) == 1073741824;
        this.f2203y = z6;
        if (z5 != z6) {
            this.f2204z = 0;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (this.f2203y && (menuC0410j = this.f2200u) != null && size != this.f2204z) {
            this.f2204z = size;
            menuC0410j.o(true);
        }
        int childCount = getChildCount();
        if (!this.f2203y || childCount <= 0) {
            for (int i13 = 0; i13 < childCount; i13++) {
                C0466k c0466k = (C0466k) getChildAt(i13).getLayoutParams();
                ((ViewGroup.MarginLayoutParams) c0466k).rightMargin = 0;
                ((ViewGroup.MarginLayoutParams) c0466k).leftMargin = 0;
            }
            super.onMeasure(i3, i4);
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i3);
        int size3 = View.MeasureSpec.getSize(i4);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, paddingBottom, -2);
        int i14 = size2 - paddingRight;
        int i15 = this.f2197A;
        int i16 = i14 / i15;
        int i17 = i14 % i15;
        if (i16 == 0) {
            setMeasuredDimension(i14, 0);
            return;
        }
        int i18 = (i17 / i16) + i15;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i19 = 0;
        int iMax2 = 0;
        int i20 = 0;
        boolean z7 = false;
        int i21 = 0;
        long j3 = 0;
        while (true) {
            i5 = this.f2198B;
            if (i20 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i20);
            int i22 = size3;
            int i23 = i14;
            if (childAt.getVisibility() == 8) {
                i10 = mode;
                i11 = paddingBottom;
            } else {
                boolean z8 = childAt instanceof ActionMenuItemView;
                int i24 = i19 + 1;
                if (z8) {
                    childAt.setPadding(i5, 0, i5, 0);
                }
                C0466k c0466k2 = (C0466k) childAt.getLayoutParams();
                c0466k2.f4406h = false;
                c0466k2.e = 0;
                c0466k2.f4403d = 0;
                c0466k2.f4404f = false;
                ((ViewGroup.MarginLayoutParams) c0466k2).leftMargin = 0;
                ((ViewGroup.MarginLayoutParams) c0466k2).rightMargin = 0;
                c0466k2.f4405g = z8 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i25 = c0466k2.f4402c ? 1 : i16;
                C0466k c0466k3 = (C0466k) childAt.getLayoutParams();
                i10 = mode;
                i11 = paddingBottom;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z8 ? (ActionMenuItemView) childAt : null;
                boolean z9 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                if (i25 <= 0 || (z9 && i25 < 2)) {
                    i12 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i25 * i18, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i12 = measuredWidth / i18;
                    if (measuredWidth % i18 != 0) {
                        i12++;
                    }
                    if (z9 && i12 < 2) {
                        i12 = 2;
                    }
                }
                c0466k3.f4404f = !c0466k3.f4402c && z9;
                c0466k3.f4403d = i12;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i12 * i18, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i12);
                if (c0466k2.f4404f) {
                    i21++;
                }
                if (c0466k2.f4402c) {
                    z7 = true;
                }
                i16 -= i12;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i12 == 1) {
                    j3 |= (long) (1 << i20);
                }
                i19 = i24;
            }
            i20++;
            size3 = i22;
            i14 = i23;
            paddingBottom = i11;
            mode = i10;
        }
        int i26 = mode;
        int i27 = i14;
        int i28 = size3;
        boolean z10 = z7 && i19 == 2;
        boolean z11 = false;
        while (i21 > 0 && i16 > 0) {
            int i29 = Integer.MAX_VALUE;
            int i30 = 0;
            int i31 = 0;
            long j4 = 0;
            while (i31 < childCount2) {
                C0466k c0466k4 = (C0466k) getChildAt(i31).getLayoutParams();
                boolean z12 = z11;
                if (c0466k4.f4404f) {
                    int i32 = c0466k4.f4403d;
                    if (i32 < i29) {
                        j4 = 1 << i31;
                        i29 = i32;
                        i30 = 1;
                    } else if (i32 == i29) {
                        j4 |= 1 << i31;
                        i30++;
                    }
                }
                i31++;
                z11 = z12;
            }
            z3 = z11;
            j3 |= j4;
            if (i30 > i16) {
                break;
            }
            int i33 = i29 + 1;
            int i34 = 0;
            while (i34 < childCount2) {
                View childAt2 = getChildAt(i34);
                C0466k c0466k5 = (C0466k) childAt2.getLayoutParams();
                int i35 = iMax;
                int i36 = childMeasureSpec;
                int i37 = childCount2;
                long j5 = 1 << i34;
                if ((j4 & j5) != 0) {
                    if (z10 && c0466k5.f4405g) {
                        r4 = 1;
                        r4 = 1;
                        if (i16 == 1) {
                            childAt2.setPadding(i5 + i18, 0, i5, 0);
                        }
                    } else {
                        r4 = 1;
                    }
                    c0466k5.f4403d += r4;
                    c0466k5.f4406h = r4;
                    i16--;
                } else if (c0466k5.f4403d == i33) {
                    j3 |= j5;
                }
                i34++;
                childMeasureSpec = i36;
                iMax = i35;
                childCount2 = i37;
            }
            z11 = true;
        }
        z3 = z11;
        int i38 = iMax;
        int i39 = childMeasureSpec;
        int i40 = childCount2;
        boolean z13 = !z7 && i19 == 1;
        if (i16 <= 0 || j3 == 0 || (i16 >= i19 - 1 && !z13 && iMax2 <= 1)) {
            i6 = i40;
            z4 = z3;
        } else {
            float fBitCount = Long.bitCount(j3);
            if (!z13) {
                if ((j3 & 1) != 0 && !((C0466k) getChildAt(0).getLayoutParams()).f4405g) {
                    fBitCount -= 0.5f;
                }
                int i41 = i40 - 1;
                if ((j3 & ((long) (1 << i41))) != 0 && !((C0466k) getChildAt(i41).getLayoutParams()).f4405g) {
                    fBitCount -= 0.5f;
                }
            }
            int i42 = fBitCount > 0.0f ? (int) ((i16 * i18) / fBitCount) : 0;
            boolean z14 = z3;
            i6 = i40;
            for (int i43 = 0; i43 < i6; i43++) {
                if ((j3 & ((long) (1 << i43))) != 0) {
                    View childAt3 = getChildAt(i43);
                    C0466k c0466k6 = (C0466k) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0466k6.e = i42;
                        c0466k6.f4406h = true;
                        if (i43 == 0 && !c0466k6.f4405g) {
                            ((ViewGroup.MarginLayoutParams) c0466k6).leftMargin = (-i42) / 2;
                        }
                        z14 = true;
                    } else {
                        if (c0466k6.f4402c) {
                            c0466k6.e = i42;
                            c0466k6.f4406h = true;
                            ((ViewGroup.MarginLayoutParams) c0466k6).rightMargin = (-i42) / 2;
                            z14 = true;
                        } else {
                            if (i43 != 0) {
                                ((ViewGroup.MarginLayoutParams) c0466k6).leftMargin = i42 / 2;
                            }
                            if (i43 != i6 - 1) {
                                ((ViewGroup.MarginLayoutParams) c0466k6).rightMargin = i42 / 2;
                            }
                        }
                    }
                }
            }
            z4 = z14;
        }
        if (z4) {
            int i44 = 0;
            while (i44 < i6) {
                View childAt4 = getChildAt(i44);
                C0466k c0466k7 = (C0466k) childAt4.getLayoutParams();
                if (c0466k7.f4406h) {
                    i9 = i39;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0466k7.f4403d * i18) + c0466k7.e, 1073741824), i9);
                } else {
                    i9 = i39;
                }
                i44++;
                i39 = i9;
            }
        }
        if (i26 != 1073741824) {
            i8 = i27;
            i7 = i38;
        } else {
            i7 = i28;
            i8 = i27;
        }
        setMeasuredDimension(i8, i7);
    }

    public void setExpandedActionViewsExclusive(boolean z3) {
        this.f2202x.f4396u = z3;
    }

    public void setOnMenuItemClickListener(InterfaceC0467l interfaceC0467l) {
        this.f2199C = interfaceC0467l;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C0464i c0464i = this.f2202x;
        C0463h c0463h = c0464i.f4388m;
        if (c0463h != null) {
            c0463h.setImageDrawable(drawable);
        } else {
            c0464i.f4390o = true;
            c0464i.f4389n = drawable;
        }
    }

    public void setOverflowReserved(boolean z3) {
    }

    public void setPopupTheme(int i3) {
        if (this.w != i3) {
            this.w = i3;
            if (i3 == 0) {
                this.f2201v = getContext();
            } else {
                this.f2201v = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    public void setPresenter(C0464i c0464i) {
        this.f2202x = c0464i;
        c0464i.f4387l = this;
        this.f2200u = c0464i.f4383h;
    }

    @Override // k.D, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0466k(getContext(), attributeSet);
    }
}
