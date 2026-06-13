package androidx.appcompat.widget;

import B.AbstractC0016q;
import B.B;
import B.C0011l;
import B.InterfaceC0009j;
import B.InterfaceC0010k;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.OverScroller;
import g.AbstractC0319a;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import k.C0457b;
import k.C0460e;
import k.InterfaceC0459d;
import k.InterfaceC0477w;
import k.RunnableC0458c;
import k.p0;
import k.v0;
import kz.oigroup.sapar.R;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0009j, InterfaceC0010k {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f2173D = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final RunnableC0458c f2174A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final RunnableC0458c f2175B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C0011l f2176C;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ContentFrameLayout f2178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ActionBarContainer f2179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InterfaceC0477w f2180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f2181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2182k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2183l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2184m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2185n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2186o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2187p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f2188q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f2189r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Rect f2190s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Rect f2191t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f2192u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Rect f2193v;
    public final Rect w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public OverScroller f2194x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ViewPropertyAnimator f2195y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C0457b f2196z;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2188q = new Rect();
        this.f2189r = new Rect();
        this.f2190s = new Rect();
        this.f2191t = new Rect();
        this.f2192u = new Rect();
        this.f2193v = new Rect();
        this.w = new Rect();
        this.f2196z = new C0457b(this);
        this.f2174A = new RunnableC0458c(this, 0);
        this.f2175B = new RunnableC0458c(this, 1);
        i(context);
        this.f2176C = new C0011l(0);
    }

    public static boolean g(View view, Rect rect, boolean z3) {
        boolean z4;
        C0460e c0460e = (C0460e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0460e).leftMargin;
        int i4 = rect.left;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) c0460e).leftMargin = i4;
            z4 = true;
        } else {
            z4 = false;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) c0460e).topMargin;
        int i6 = rect.top;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) c0460e).topMargin = i6;
            z4 = true;
        }
        int i7 = ((ViewGroup.MarginLayoutParams) c0460e).rightMargin;
        int i8 = rect.right;
        if (i7 != i8) {
            ((ViewGroup.MarginLayoutParams) c0460e).rightMargin = i8;
            z4 = true;
        }
        if (z3) {
            int i9 = ((ViewGroup.MarginLayoutParams) c0460e).bottomMargin;
            int i10 = rect.bottom;
            if (i9 != i10) {
                ((ViewGroup.MarginLayoutParams) c0460e).bottomMargin = i10;
                return true;
            }
        }
        return z4;
    }

    @Override // B.InterfaceC0009j
    public final void a(View view, View view2, int i3, int i4) {
        if (i4 == 0) {
            onNestedScrollAccepted(view, view2, i3);
        }
    }

    @Override // B.InterfaceC0009j
    public final void b(ViewGroup viewGroup, int i3, int i4, int i5, int i6, int i7) {
        if (i7 == 0) {
            onNestedScroll(viewGroup, i3, i4, i5, i6);
        }
    }

    @Override // B.InterfaceC0009j
    public final void c(View view, int i3) {
        if (i3 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0460e;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f2181j == null || this.f2182k) {
            return;
        }
        if (this.f2179h.getVisibility() == 0) {
            translationY = (int) (this.f2179h.getTranslationY() + this.f2179h.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f2181j.setBounds(0, translationY, getWidth(), this.f2181j.getIntrinsicHeight() + translationY);
        this.f2181j.draw(canvas);
    }

    @Override // B.InterfaceC0010k
    public final void e(ViewGroup viewGroup, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        b(viewGroup, i3, i4, i5, i6, i7);
    }

    @Override // B.InterfaceC0009j
    public final boolean f(View view, View view2, int i3, int i4) {
        return i4 == 0 && onStartNestedScroll(view, view2, i3);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        j();
        Field field = B.f28a;
        getWindowSystemUiVisibility();
        boolean zG = g(this.f2179h, rect, false);
        Rect rect2 = this.f2191t;
        rect2.set(rect);
        Method method = v0.f4490a;
        Rect rect3 = this.f2188q;
        if (method != null) {
            try {
                method.invoke(this, rect2, rect3);
            } catch (Exception e) {
                Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
            }
        }
        Rect rect4 = this.f2192u;
        if (!rect4.equals(rect2)) {
            rect4.set(rect2);
            zG = true;
        }
        Rect rect5 = this.f2189r;
        if (!rect5.equals(rect3)) {
            rect5.set(rect3);
            zG = true;
        }
        if (zG) {
            requestLayout();
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0460e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0460e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f2179h;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0011l c0011l = this.f2176C;
        return c0011l.f78c | c0011l.f77b;
    }

    public CharSequence getTitle() {
        j();
        return ((p0) this.f2180i).f4429a.getTitle();
    }

    public final void h() {
        removeCallbacks(this.f2174A);
        removeCallbacks(this.f2175B);
        ViewPropertyAnimator viewPropertyAnimator = this.f2195y;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f2173D);
        this.f2177f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f2181j = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f2182k = context.getApplicationInfo().targetSdkVersion < 19;
        this.f2194x = new OverScroller(context);
    }

    public final void j() {
        InterfaceC0477w wrapper;
        if (this.f2178g == null) {
            this.f2178g = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f2179h = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof InterfaceC0477w) {
                wrapper = (InterfaceC0477w) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f2180i = wrapper;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i(getContext());
        Field field = B.f28a;
        AbstractC0016q.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        getPaddingRight();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                C0460e c0460e = (C0460e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i8 = ((ViewGroup.MarginLayoutParams) c0460e).leftMargin + paddingLeft;
                int i9 = ((ViewGroup.MarginLayoutParams) c0460e).topMargin + paddingTop;
                childAt.layout(i8, i9, measuredWidth + i8, measuredHeight + i9);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        j();
        measureChildWithMargins(this.f2179h, i3, 0, i4, 0);
        C0460e c0460e = (C0460e) this.f2179h.getLayoutParams();
        int measuredHeight = 0;
        int iMax = Math.max(0, this.f2179h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0460e).leftMargin + ((ViewGroup.MarginLayoutParams) c0460e).rightMargin);
        int iMax2 = Math.max(0, this.f2179h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0460e).topMargin + ((ViewGroup.MarginLayoutParams) c0460e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f2179h.getMeasuredState());
        Field field = B.f28a;
        boolean z3 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z3) {
            measuredHeight = this.f2177f;
            if (this.f2184m && this.f2179h.getTabContainer() != null) {
                measuredHeight += this.f2177f;
            }
        } else if (this.f2179h.getVisibility() != 8) {
            measuredHeight = this.f2179h.getMeasuredHeight();
        }
        Rect rect = this.f2188q;
        Rect rect2 = this.f2190s;
        rect2.set(rect);
        Rect rect3 = this.f2193v;
        rect3.set(this.f2191t);
        if (this.f2183l || z3) {
            rect3.top += measuredHeight;
            rect3.bottom = rect3.bottom;
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
        }
        g(this.f2178g, rect2, true);
        Rect rect4 = this.w;
        if (!rect4.equals(rect3)) {
            rect4.set(rect3);
            this.f2178g.a(rect3);
        }
        measureChildWithMargins(this.f2178g, i3, 0, i4, 0);
        C0460e c0460e2 = (C0460e) this.f2178g.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f2178g.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0460e2).leftMargin + ((ViewGroup.MarginLayoutParams) c0460e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f2178g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0460e2).topMargin + ((ViewGroup.MarginLayoutParams) c0460e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f2178g.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i3, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i4, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z3) {
        if (!this.f2185n || !z3) {
            return false;
        }
        this.f2194x.fling(0, 0, 0, (int) f3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f2194x.getFinalY() > this.f2179h.getHeight()) {
            h();
            this.f2175B.run();
        } else {
            h();
            this.f2174A.run();
        }
        this.f2186o = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i3, int i4, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i3, int i4, int i5, int i6) {
        int i7 = this.f2187p + i4;
        this.f2187p = i7;
        setActionBarHideOffset(i7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i3) {
        this.f2176C.f77b = i3;
        this.f2187p = getActionBarHideOffset();
        h();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i3) {
        if ((i3 & 2) == 0 || this.f2179h.getVisibility() != 0) {
            return false;
        }
        return this.f2185n;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f2185n || this.f2186o) {
            return;
        }
        if (this.f2187p <= this.f2179h.getHeight()) {
            h();
            postDelayed(this.f2174A, 600L);
        } else {
            h();
            postDelayed(this.f2175B, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i3) {
        super.onWindowSystemUiVisibilityChanged(i3);
        j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
    }

    public void setActionBarHideOffset(int i3) {
        h();
        this.f2179h.setTranslationY(-Math.max(0, Math.min(i3, this.f2179h.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC0459d interfaceC0459d) {
        if (getWindowToken() != null) {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z3) {
        this.f2184m = z3;
    }

    public void setHideOnContentScrollEnabled(boolean z3) {
        if (z3 != this.f2185n) {
            this.f2185n = z3;
            if (z3) {
                return;
            }
            h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i3) {
        j();
        p0 p0Var = (p0) this.f2180i;
        p0Var.f4432d = i3 != 0 ? AbstractC0319a.a(p0Var.f4429a.getContext(), i3) : null;
        p0Var.c();
    }

    public void setLogo(int i3) {
        j();
        p0 p0Var = (p0) this.f2180i;
        p0Var.e = i3 != 0 ? AbstractC0319a.a(p0Var.f4429a.getContext(), i3) : null;
        p0Var.c();
    }

    public void setOverlayMode(boolean z3) {
        this.f2183l = z3;
        this.f2182k = z3 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z3) {
    }

    public void setUiOptions(int i3) {
    }

    public void setWindowCallback(Window.Callback callback) {
        j();
        ((p0) this.f2180i).f4438k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        j();
        p0 p0Var = (p0) this.f2180i;
        if (p0Var.f4434g) {
            return;
        }
        p0Var.f4435h = charSequence;
        if ((p0Var.f4430b & 8) != 0) {
            p0Var.f4429a.setTitle(charSequence);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0460e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        j();
        p0 p0Var = (p0) this.f2180i;
        p0Var.f4432d = drawable;
        p0Var.c();
    }

    @Override // B.InterfaceC0009j
    public final void d(int i3, int i4, int[] iArr, int i5) {
    }
}
