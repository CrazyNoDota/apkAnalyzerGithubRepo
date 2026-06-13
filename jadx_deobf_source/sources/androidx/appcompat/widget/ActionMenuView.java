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
import p096b0.C1022o;
import p124j.InterfaceC1532i;
import p124j.MenuC1533j;
import p124j.MenuItemC1534k;
import p128k.AbstractC1635D;
import p128k.AbstractC1700v0;
import p128k.C1634C;
import p128k.C1667f;
import p128k.C1671h;
import p128k.C1673i;
import p128k.C1677k;
import p128k.InterfaceC1675j;
import p128k.InterfaceC1679l;
import p180y1.C2169d;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends AbstractC1635D implements InterfaceC1532i {

    /* JADX INFO: renamed from: A */
    public final int f2303A;

    /* JADX INFO: renamed from: B */
    public final int f2304B;

    /* JADX INFO: renamed from: C */
    public InterfaceC1679l f2305C;

    /* JADX INFO: renamed from: u */
    public MenuC1533j f2306u;

    /* JADX INFO: renamed from: v */
    public Context f2307v;

    /* JADX INFO: renamed from: w */
    public int f2308w;

    /* JADX INFO: renamed from: x */
    public C1673i f2309x;

    /* JADX INFO: renamed from: y */
    public boolean f2310y;

    /* JADX INFO: renamed from: z */
    public int f2311z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f2303A = (int) (56.0f * f2);
        this.f2304B = (int) (f2 * 4.0f);
        this.f2307v = context;
        this.f2308w = 0;
    }

    /* JADX INFO: renamed from: h */
    public static C1677k m1732h() {
        C1677k c1677k = new C1677k(-2);
        c1677k.f4608c = false;
        c1677k.f4463b = 16;
        return c1677k;
    }

    /* JADX INFO: renamed from: i */
    public static C1677k m1733i(ViewGroup.LayoutParams layoutParams) {
        C1677k c1677k;
        if (layoutParams == null) {
            return m1732h();
        }
        if (layoutParams instanceof C1677k) {
            C1677k c1677k2 = (C1677k) layoutParams;
            c1677k = new C1677k(c1677k2);
            c1677k.f4608c = c1677k2.f4608c;
        } else {
            c1677k = new C1677k(layoutParams);
        }
        if (c1677k.f4463b <= 0) {
            c1677k.f4463b = 16;
        }
        return c1677k;
    }

    @Override // p124j.InterfaceC1532i
    /* JADX INFO: renamed from: a */
    public final boolean mo1724a(MenuItemC1534k menuItemC1534k) {
        return this.f2306u.m3278p(menuItemC1534k, null, 0);
    }

    @Override // p128k.AbstractC1635D, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1677k;
    }

    @Override // p128k.AbstractC1635D
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ C1634C generateDefaultLayoutParams() {
        return m1732h();
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // p128k.AbstractC1635D
    /* JADX INFO: renamed from: e */
    public final C1634C generateLayoutParams(AttributeSet attributeSet) {
        return new C1677k(getContext(), attributeSet);
    }

    @Override // p128k.AbstractC1635D
    /* JADX INFO: renamed from: f */
    public final /* bridge */ /* synthetic */ C1634C generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m1733i(layoutParams);
    }

    @Override // p128k.AbstractC1635D, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m1732h();
    }

    @Override // p128k.AbstractC1635D, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m1733i(layoutParams);
    }

    public Menu getMenu() {
        if (this.f2306u == null) {
            Context context = getContext();
            MenuC1533j menuC1533j = new MenuC1533j(context);
            this.f2306u = menuC1533j;
            menuC1533j.f4324e = new C1022o(7, this);
            C1673i c1673i = new C1673i(context);
            this.f2309x = c1673i;
            c1673i.f4596p = true;
            c1673i.f4597q = true;
            c1673i.f4590j = new C2169d(13);
            this.f2306u.m3264b(c1673i, this.f2307v);
            C1673i c1673i2 = this.f2309x;
            c1673i2.f4592l = this;
            this.f2306u = c1673i2.f4588h;
        }
        return this.f2306u;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C1673i c1673i = this.f2309x;
        C1671h c1671h = c1673i.f4593m;
        if (c1671h != null) {
            return c1671h.getDrawable();
        }
        if (c1673i.f4595o) {
            return c1673i.f4594n;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f2308w;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m1737j(int i3) {
        boolean zMo1719a = false;
        if (i3 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i3 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i3);
        if (i3 < getChildCount() && (childAt instanceof InterfaceC1675j)) {
            zMo1719a = ((InterfaceC1675j) childAt).mo1719a();
        }
        return (i3 <= 0 || !(childAt2 instanceof InterfaceC1675j)) ? zMo1719a : zMo1719a | ((InterfaceC1675j) childAt2).mo1720b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C1673i c1673i = this.f2309x;
        if (c1673i != null) {
            c1673i.mo3247f();
            C1667f c1667f = this.f2309x.f4603w;
            if (c1667f == null || !c1667f.m3295b()) {
                return;
            }
            this.f2309x.m3568g();
            this.f2309x.m3569h();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1673i c1673i = this.f2309x;
        if (c1673i != null) {
            c1673i.m3568g();
            C1667f c1667f = c1673i.f4604x;
            if (c1667f == null || !c1667f.m3295b()) {
                return;
            }
            c1667f.f4378i.dismiss();
        }
    }

    @Override // p128k.AbstractC1635D, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int width;
        int paddingLeft;
        if (!this.f2310y) {
            super.onLayout(z3, i3, i4, i5, i6);
            return;
        }
        int childCount = getChildCount();
        int i7 = (i6 - i4) / 2;
        int dividerWidth = getDividerWidth();
        int i8 = i5 - i3;
        int paddingRight = (i8 - getPaddingRight()) - getPaddingLeft();
        boolean zM3608a = AbstractC1700v0.m3608a(this);
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C1677k c1677k = (C1677k) childAt.getLayoutParams();
                if (c1677k.f4608c) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m1737j(i11)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zM3608a) {
                        paddingLeft = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1677k).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c1677k).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i12 = i7 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i12, width, measuredHeight + i12);
                    paddingRight -= measuredWidth;
                    i9 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1677k).leftMargin) + ((ViewGroup.MarginLayoutParams) c1677k).rightMargin;
                    m1737j(i11);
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
        if (zM3608a) {
            int width2 = getWidth() - getPaddingRight();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt3 = getChildAt(i16);
                C1677k c1677k2 = (C1677k) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c1677k2.f4608c) {
                    int i17 = width2 - ((ViewGroup.MarginLayoutParams) c1677k2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i18 = i7 - (measuredHeight3 / 2);
                    childAt3.layout(i17 - measuredWidth3, i18, i17, measuredHeight3 + i18);
                    width2 = i17 - ((measuredWidth3 + ((ViewGroup.MarginLayoutParams) c1677k2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt4 = getChildAt(i19);
            C1677k c1677k3 = (C1677k) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c1677k3.f4608c) {
                int i20 = paddingLeft2 + ((ViewGroup.MarginLayoutParams) c1677k3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i21 = i7 - (measuredHeight4 / 2);
                childAt4.layout(i20, i21, i20 + measuredWidth4, measuredHeight4 + i21);
                paddingLeft2 = measuredWidth4 + ((ViewGroup.MarginLayoutParams) c1677k3).rightMargin + iMax + i20;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v36 */
    @Override // p128k.AbstractC1635D, android.view.View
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
        MenuC1533j menuC1533j;
        boolean z5 = this.f2310y;
        boolean z6 = View.MeasureSpec.getMode(i3) == 1073741824;
        this.f2310y = z6;
        if (z5 != z6) {
            this.f2311z = 0;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (this.f2310y && (menuC1533j = this.f2306u) != null && size != this.f2311z) {
            this.f2311z = size;
            menuC1533j.m3277o(true);
        }
        int childCount = getChildCount();
        if (!this.f2310y || childCount <= 0) {
            for (int i13 = 0; i13 < childCount; i13++) {
                C1677k c1677k = (C1677k) getChildAt(i13).getLayoutParams();
                ((ViewGroup.MarginLayoutParams) c1677k).rightMargin = 0;
                ((ViewGroup.MarginLayoutParams) c1677k).leftMargin = 0;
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
        int i15 = this.f2303A;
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
            i5 = this.f2304B;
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
                C1677k c1677k2 = (C1677k) childAt.getLayoutParams();
                c1677k2.f4613h = false;
                c1677k2.f4610e = 0;
                c1677k2.f4609d = 0;
                c1677k2.f4611f = false;
                ((ViewGroup.MarginLayoutParams) c1677k2).leftMargin = 0;
                ((ViewGroup.MarginLayoutParams) c1677k2).rightMargin = 0;
                c1677k2.f4612g = z8 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i25 = c1677k2.f4608c ? 1 : i16;
                C1677k c1677k3 = (C1677k) childAt.getLayoutParams();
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
                c1677k3.f4611f = !c1677k3.f4608c && z9;
                c1677k3.f4609d = i12;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i12 * i18, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i12);
                if (c1677k2.f4611f) {
                    i21++;
                }
                if (c1677k2.f4608c) {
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
                C1677k c1677k4 = (C1677k) getChildAt(i31).getLayoutParams();
                boolean z12 = z11;
                if (c1677k4.f4611f) {
                    int i32 = c1677k4.f4609d;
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
                C1677k c1677k5 = (C1677k) childAt2.getLayoutParams();
                int i35 = iMax;
                int i36 = childMeasureSpec;
                int i37 = childCount2;
                long j5 = 1 << i34;
                if ((j4 & j5) != 0) {
                    if (z10 && c1677k5.f4612g) {
                        r4 = 1;
                        r4 = 1;
                        if (i16 == 1) {
                            childAt2.setPadding(i5 + i18, 0, i5, 0);
                        }
                    } else {
                        r4 = 1;
                    }
                    c1677k5.f4609d += r4;
                    c1677k5.f4613h = r4;
                    i16--;
                } else if (c1677k5.f4609d == i33) {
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
                if ((j3 & 1) != 0 && !((C1677k) getChildAt(0).getLayoutParams()).f4612g) {
                    fBitCount -= 0.5f;
                }
                int i41 = i40 - 1;
                if ((j3 & ((long) (1 << i41))) != 0 && !((C1677k) getChildAt(i41).getLayoutParams()).f4612g) {
                    fBitCount -= 0.5f;
                }
            }
            int i42 = fBitCount > 0.0f ? (int) ((i16 * i18) / fBitCount) : 0;
            boolean z14 = z3;
            i6 = i40;
            for (int i43 = 0; i43 < i6; i43++) {
                if ((j3 & ((long) (1 << i43))) != 0) {
                    View childAt3 = getChildAt(i43);
                    C1677k c1677k6 = (C1677k) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c1677k6.f4610e = i42;
                        c1677k6.f4613h = true;
                        if (i43 == 0 && !c1677k6.f4612g) {
                            ((ViewGroup.MarginLayoutParams) c1677k6).leftMargin = (-i42) / 2;
                        }
                        z14 = true;
                    } else {
                        if (c1677k6.f4608c) {
                            c1677k6.f4610e = i42;
                            c1677k6.f4613h = true;
                            ((ViewGroup.MarginLayoutParams) c1677k6).rightMargin = (-i42) / 2;
                            z14 = true;
                        } else {
                            if (i43 != 0) {
                                ((ViewGroup.MarginLayoutParams) c1677k6).leftMargin = i42 / 2;
                            }
                            if (i43 != i6 - 1) {
                                ((ViewGroup.MarginLayoutParams) c1677k6).rightMargin = i42 / 2;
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
                C1677k c1677k7 = (C1677k) childAt4.getLayoutParams();
                if (c1677k7.f4613h) {
                    i9 = i39;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c1677k7.f4609d * i18) + c1677k7.f4610e, 1073741824), i9);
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
        this.f2309x.f4601u = z3;
    }

    public void setOnMenuItemClickListener(InterfaceC1679l interfaceC1679l) {
        this.f2305C = interfaceC1679l;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C1673i c1673i = this.f2309x;
        C1671h c1671h = c1673i.f4593m;
        if (c1671h != null) {
            c1671h.setImageDrawable(drawable);
        } else {
            c1673i.f4595o = true;
            c1673i.f4594n = drawable;
        }
    }

    public void setOverflowReserved(boolean z3) {
    }

    public void setPopupTheme(int i3) {
        if (this.f2308w != i3) {
            this.f2308w = i3;
            if (i3 == 0) {
                this.f2307v = getContext();
            } else {
                this.f2307v = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    public void setPresenter(C1673i c1673i) {
        this.f2309x = c1673i;
        c1673i.f4592l = this;
        this.f2306u = c1673i.f4588h;
    }

    @Override // p128k.AbstractC1635D, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1677k(getContext(), attributeSet);
    }
}
