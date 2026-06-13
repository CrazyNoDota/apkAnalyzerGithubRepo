package androidx.appcompat.widget;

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
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kz.oigroup.sapar.R;
import p004B.AbstractC0024B;
import p004B.AbstractC0064q;
import p004B.C0059l;
import p004B.InterfaceC0057j;
import p004B.InterfaceC0058k;
import p112g.AbstractC1362a;
import p128k.AbstractC1700v0;
import p128k.C1659b;
import p128k.C1665e;
import p128k.C1688p0;
import p128k.InterfaceC1663d;
import p128k.InterfaceC1701w;
import p128k.RunnableC1661c;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0057j, InterfaceC0058k {

    /* JADX INFO: renamed from: D */
    public static final int[] f2278D = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: A */
    public final RunnableC1661c f2279A;

    /* JADX INFO: renamed from: B */
    public final RunnableC1661c f2280B;

    /* JADX INFO: renamed from: C */
    public final C0059l f2281C;

    /* JADX INFO: renamed from: f */
    public int f2282f;

    /* JADX INFO: renamed from: g */
    public ContentFrameLayout f2283g;

    /* JADX INFO: renamed from: h */
    public ActionBarContainer f2284h;

    /* JADX INFO: renamed from: i */
    public InterfaceC1701w f2285i;

    /* JADX INFO: renamed from: j */
    public Drawable f2286j;

    /* JADX INFO: renamed from: k */
    public boolean f2287k;

    /* JADX INFO: renamed from: l */
    public boolean f2288l;

    /* JADX INFO: renamed from: m */
    public boolean f2289m;

    /* JADX INFO: renamed from: n */
    public boolean f2290n;

    /* JADX INFO: renamed from: o */
    public boolean f2291o;

    /* JADX INFO: renamed from: p */
    public int f2292p;

    /* JADX INFO: renamed from: q */
    public final Rect f2293q;

    /* JADX INFO: renamed from: r */
    public final Rect f2294r;

    /* JADX INFO: renamed from: s */
    public final Rect f2295s;

    /* JADX INFO: renamed from: t */
    public final Rect f2296t;

    /* JADX INFO: renamed from: u */
    public final Rect f2297u;

    /* JADX INFO: renamed from: v */
    public final Rect f2298v;

    /* JADX INFO: renamed from: w */
    public final Rect f2299w;

    /* JADX INFO: renamed from: x */
    public OverScroller f2300x;

    /* JADX INFO: renamed from: y */
    public ViewPropertyAnimator f2301y;

    /* JADX INFO: renamed from: z */
    public final C1659b f2302z;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2293q = new Rect();
        this.f2294r = new Rect();
        this.f2295s = new Rect();
        this.f2296t = new Rect();
        this.f2297u = new Rect();
        this.f2298v = new Rect();
        this.f2299w = new Rect();
        this.f2302z = new C1659b(this);
        this.f2279A = new RunnableC1661c(this, 0);
        this.f2280B = new RunnableC1661c(this, 1);
        m1730i(context);
        this.f2281C = new C0059l(0);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m1728g(View view, Rect rect, boolean z3) {
        boolean z4;
        C1665e c1665e = (C1665e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c1665e).leftMargin;
        int i4 = rect.left;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) c1665e).leftMargin = i4;
            z4 = true;
        } else {
            z4 = false;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) c1665e).topMargin;
        int i6 = rect.top;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) c1665e).topMargin = i6;
            z4 = true;
        }
        int i7 = ((ViewGroup.MarginLayoutParams) c1665e).rightMargin;
        int i8 = rect.right;
        if (i7 != i8) {
            ((ViewGroup.MarginLayoutParams) c1665e).rightMargin = i8;
            z4 = true;
        }
        if (z3) {
            int i9 = ((ViewGroup.MarginLayoutParams) c1665e).bottomMargin;
            int i10 = rect.bottom;
            if (i9 != i10) {
                ((ViewGroup.MarginLayoutParams) c1665e).bottomMargin = i10;
                return true;
            }
        }
        return z4;
    }

    @Override // p004B.InterfaceC0057j
    /* JADX INFO: renamed from: a */
    public final void mo214a(View view, View view2, int i3, int i4) {
        if (i4 == 0) {
            onNestedScrollAccepted(view, view2, i3);
        }
    }

    @Override // p004B.InterfaceC0057j
    /* JADX INFO: renamed from: b */
    public final void mo215b(ViewGroup viewGroup, int i3, int i4, int i5, int i6, int i7) {
        if (i7 == 0) {
            onNestedScroll(viewGroup, i3, i4, i5, i6);
        }
    }

    @Override // p004B.InterfaceC0057j
    /* JADX INFO: renamed from: c */
    public final void mo216c(View view, int i3) {
        if (i3 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1665e;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.f2286j == null || this.f2287k) {
            return;
        }
        if (this.f2284h.getVisibility() == 0) {
            translationY = (int) (this.f2284h.getTranslationY() + this.f2284h.getBottom() + 0.5f);
        } else {
            translationY = 0;
        }
        this.f2286j.setBounds(0, translationY, getWidth(), this.f2286j.getIntrinsicHeight() + translationY);
        this.f2286j.draw(canvas);
    }

    @Override // p004B.InterfaceC0058k
    /* JADX INFO: renamed from: e */
    public final void mo219e(ViewGroup viewGroup, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        mo215b(viewGroup, i3, i4, i5, i6, i7);
    }

    @Override // p004B.InterfaceC0057j
    /* JADX INFO: renamed from: f */
    public final boolean mo218f(View view, View view2, int i3, int i4) {
        return i4 == 0 && onStartNestedScroll(view, view2, i3);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        m1731j();
        Field field = AbstractC0024B.f28a;
        getWindowSystemUiVisibility();
        boolean zM1728g = m1728g(this.f2284h, rect, false);
        Rect rect2 = this.f2296t;
        rect2.set(rect);
        Method method = AbstractC1700v0.f4702a;
        Rect rect3 = this.f2293q;
        if (method != null) {
            try {
                method.invoke(this, rect2, rect3);
            } catch (Exception e) {
                Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
            }
        }
        Rect rect4 = this.f2297u;
        if (!rect4.equals(rect2)) {
            rect4.set(rect2);
            zM1728g = true;
        }
        Rect rect5 = this.f2294r;
        if (!rect5.equals(rect3)) {
            rect5.set(rect3);
            zM1728g = true;
        }
        if (zM1728g) {
            requestLayout();
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1665e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1665e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f2284h;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0059l c0059l = this.f2281C;
        return c0059l.f84c | c0059l.f83b;
    }

    public CharSequence getTitle() {
        m1731j();
        return ((C1688p0) this.f2285i).f4637a.getTitle();
    }

    /* JADX INFO: renamed from: h */
    public final void m1729h() {
        removeCallbacks(this.f2279A);
        removeCallbacks(this.f2280B);
        ViewPropertyAnimator viewPropertyAnimator = this.f2301y;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m1730i(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f2278D);
        this.f2282f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f2286j = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f2287k = context.getApplicationInfo().targetSdkVersion < 19;
        this.f2300x = new OverScroller(context);
    }

    /* JADX INFO: renamed from: j */
    public final void m1731j() {
        InterfaceC1701w wrapper;
        if (this.f2283g == null) {
            this.f2283g = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f2284h = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof InterfaceC1701w) {
                wrapper = (InterfaceC1701w) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f2285i = wrapper;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m1730i(getContext());
        Field field = AbstractC0024B.f28a;
        AbstractC0064q.m225c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m1729h();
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
                C1665e c1665e = (C1665e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i8 = ((ViewGroup.MarginLayoutParams) c1665e).leftMargin + paddingLeft;
                int i9 = ((ViewGroup.MarginLayoutParams) c1665e).topMargin + paddingTop;
                childAt.layout(i8, i9, measuredWidth + i8, measuredHeight + i9);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        m1731j();
        measureChildWithMargins(this.f2284h, i3, 0, i4, 0);
        C1665e c1665e = (C1665e) this.f2284h.getLayoutParams();
        int measuredHeight = 0;
        int iMax = Math.max(0, this.f2284h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1665e).leftMargin + ((ViewGroup.MarginLayoutParams) c1665e).rightMargin);
        int iMax2 = Math.max(0, this.f2284h.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1665e).topMargin + ((ViewGroup.MarginLayoutParams) c1665e).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f2284h.getMeasuredState());
        Field field = AbstractC0024B.f28a;
        boolean z3 = (getWindowSystemUiVisibility() & 256) != 0;
        if (z3) {
            measuredHeight = this.f2282f;
            if (this.f2289m && this.f2284h.getTabContainer() != null) {
                measuredHeight += this.f2282f;
            }
        } else if (this.f2284h.getVisibility() != 8) {
            measuredHeight = this.f2284h.getMeasuredHeight();
        }
        Rect rect = this.f2293q;
        Rect rect2 = this.f2295s;
        rect2.set(rect);
        Rect rect3 = this.f2298v;
        rect3.set(this.f2296t);
        if (this.f2288l || z3) {
            rect3.top += measuredHeight;
            rect3.bottom = rect3.bottom;
        } else {
            rect2.top += measuredHeight;
            rect2.bottom = rect2.bottom;
        }
        m1728g(this.f2283g, rect2, true);
        Rect rect4 = this.f2299w;
        if (!rect4.equals(rect3)) {
            rect4.set(rect3);
            this.f2283g.m1739a(rect3);
        }
        measureChildWithMargins(this.f2283g, i3, 0, i4, 0);
        C1665e c1665e2 = (C1665e) this.f2283g.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f2283g.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c1665e2).leftMargin + ((ViewGroup.MarginLayoutParams) c1665e2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f2283g.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c1665e2).topMargin + ((ViewGroup.MarginLayoutParams) c1665e2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f2283g.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i3, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i4, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z3) {
        if (!this.f2290n || !z3) {
            return false;
        }
        this.f2300x.fling(0, 0, 0, (int) f3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f2300x.getFinalY() > this.f2284h.getHeight()) {
            m1729h();
            this.f2280B.run();
        } else {
            m1729h();
            this.f2279A.run();
        }
        this.f2291o = true;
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
        int i7 = this.f2292p + i4;
        this.f2292p = i7;
        setActionBarHideOffset(i7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i3) {
        this.f2281C.f83b = i3;
        this.f2292p = getActionBarHideOffset();
        m1729h();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i3) {
        if ((i3 & 2) == 0 || this.f2284h.getVisibility() != 0) {
            return false;
        }
        return this.f2290n;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f2290n || this.f2291o) {
            return;
        }
        if (this.f2292p <= this.f2284h.getHeight()) {
            m1729h();
            postDelayed(this.f2279A, 600L);
        } else {
            m1729h();
            postDelayed(this.f2280B, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i3) {
        super.onWindowSystemUiVisibilityChanged(i3);
        m1731j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
    }

    public void setActionBarHideOffset(int i3) {
        m1729h();
        this.f2284h.setTranslationY(-Math.max(0, Math.min(i3, this.f2284h.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC1663d interfaceC1663d) {
        if (getWindowToken() != null) {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z3) {
        this.f2289m = z3;
    }

    public void setHideOnContentScrollEnabled(boolean z3) {
        if (z3 != this.f2290n) {
            this.f2290n = z3;
            if (z3) {
                return;
            }
            m1729h();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i3) {
        m1731j();
        C1688p0 c1688p0 = (C1688p0) this.f2285i;
        c1688p0.f4640d = i3 != 0 ? AbstractC1362a.m3041a(c1688p0.f4637a.getContext(), i3) : null;
        c1688p0.m3582c();
    }

    public void setLogo(int i3) {
        m1731j();
        C1688p0 c1688p0 = (C1688p0) this.f2285i;
        c1688p0.f4641e = i3 != 0 ? AbstractC1362a.m3041a(c1688p0.f4637a.getContext(), i3) : null;
        c1688p0.m3582c();
    }

    public void setOverlayMode(boolean z3) {
        this.f2288l = z3;
        this.f2287k = z3 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z3) {
    }

    public void setUiOptions(int i3) {
    }

    public void setWindowCallback(Window.Callback callback) {
        m1731j();
        ((C1688p0) this.f2285i).f4647k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        m1731j();
        C1688p0 c1688p0 = (C1688p0) this.f2285i;
        if (c1688p0.f4643g) {
            return;
        }
        c1688p0.f4644h = charSequence;
        if ((c1688p0.f4638b & 8) != 0) {
            c1688p0.f4637a.setTitle(charSequence);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1665e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m1731j();
        C1688p0 c1688p0 = (C1688p0) this.f2285i;
        c1688p0.f4640d = drawable;
        c1688p0.m3582c();
    }

    @Override // p004B.InterfaceC0057j
    /* JADX INFO: renamed from: d */
    public final void mo217d(int i3, int i4, int[] iArr, int i5) {
    }
}
