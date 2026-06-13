package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import java.lang.reflect.Field;
import p004B.AbstractC0024B;
import p004B.AbstractC0066s;
import p004B.C0051d;
import p004B.C0056i;
import p004B.C0059l;
import p004B.InterfaceC0058k;
import p023G.AbstractC0196d;
import p023G.AbstractC0200h;
import p023G.C0199g;
import p023G.C0202j;
import p023G.InterfaceC0201i;
import p040K1.C0448c;
import p074T2.AbstractC0776a;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC0058k {

    /* JADX INFO: renamed from: G */
    public static final float f2470G = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: H */
    public static final C0199g f2471H = new C0199g();

    /* JADX INFO: renamed from: I */
    public static final int[] f2472I = {R.attr.fillViewport};

    /* JADX INFO: renamed from: A */
    public int f2473A;

    /* JADX INFO: renamed from: B */
    public C0202j f2474B;

    /* JADX INFO: renamed from: C */
    public final C0059l f2475C;

    /* JADX INFO: renamed from: D */
    public final C0056i f2476D;

    /* JADX INFO: renamed from: E */
    public float f2477E;

    /* JADX INFO: renamed from: F */
    public final C0051d f2478F;

    /* JADX INFO: renamed from: f */
    public final float f2479f;

    /* JADX INFO: renamed from: g */
    public long f2480g;

    /* JADX INFO: renamed from: h */
    public final Rect f2481h;

    /* JADX INFO: renamed from: i */
    public final OverScroller f2482i;

    /* JADX INFO: renamed from: j */
    public final EdgeEffect f2483j;

    /* JADX INFO: renamed from: k */
    public final EdgeEffect f2484k;

    /* JADX INFO: renamed from: l */
    public int f2485l;

    /* JADX INFO: renamed from: m */
    public boolean f2486m;

    /* JADX INFO: renamed from: n */
    public boolean f2487n;

    /* JADX INFO: renamed from: o */
    public View f2488o;

    /* JADX INFO: renamed from: p */
    public boolean f2489p;

    /* JADX INFO: renamed from: q */
    public VelocityTracker f2490q;

    /* JADX INFO: renamed from: r */
    public boolean f2491r;

    /* JADX INFO: renamed from: s */
    public boolean f2492s;

    /* JADX INFO: renamed from: t */
    public final int f2493t;

    /* JADX INFO: renamed from: u */
    public final int f2494u;

    /* JADX INFO: renamed from: v */
    public final int f2495v;

    /* JADX INFO: renamed from: w */
    public int f2496w;

    /* JADX INFO: renamed from: x */
    public final int[] f2497x;

    /* JADX INFO: renamed from: y */
    public final int[] f2498y;

    /* JADX INFO: renamed from: z */
    public int f2499z;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, kz.oigroup.sapar.R.attr.nestedScrollViewStyle);
        this.f2481h = new Rect();
        this.f2486m = true;
        this.f2487n = false;
        this.f2488o = null;
        this.f2489p = false;
        this.f2492s = true;
        this.f2496w = -1;
        this.f2497x = new int[2];
        this.f2498y = new int[2];
        this.f2478F = new C0051d(getContext(), new C0448c(3, this));
        int i3 = Build.VERSION.SDK_INT;
        this.f2483j = i3 >= 31 ? AbstractC0196d.m580a(context, attributeSet) : new EdgeEffect(context);
        this.f2484k = i3 >= 31 ? AbstractC0196d.m580a(context, attributeSet) : new EdgeEffect(context);
        this.f2479f = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f2482i = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f2493t = viewConfiguration.getScaledTouchSlop();
        this.f2494u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2495v = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2472I, kz.oigroup.sapar.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f2475C = new C0059l(0);
        this.f2476D = new C0056i(this);
        setNestedScrollingEnabled(true);
        AbstractC0024B.m39a(this, f2471H);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1780k(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m1780k((View) parent, nestedScrollView);
    }

    @Override // p004B.InterfaceC0057j
    /* JADX INFO: renamed from: a */
    public final void mo214a(View view, View view2, int i3, int i4) {
        C0059l c0059l = this.f2475C;
        if (i4 == 1) {
            c0059l.f84c = i3;
        } else {
            c0059l.f83b = i3;
        }
        m1794u(2, i4);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // p004B.InterfaceC0057j
    /* JADX INFO: renamed from: b */
    public final void mo215b(ViewGroup viewGroup, int i3, int i4, int i5, int i6, int i7) {
        m1786m(i6, i7, null);
    }

    @Override // p004B.InterfaceC0057j
    /* JADX INFO: renamed from: c */
    public final void mo216c(View view, int i3) {
        C0059l c0059l = this.f2475C;
        if (i3 == 1) {
            c0059l.f84c = 0;
        } else {
            c0059l.f83b = 0;
        }
        m1796w(i3);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void computeScroll() {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.computeScroll():void");
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // p004B.InterfaceC0057j
    /* JADX INFO: renamed from: d */
    public final void mo217d(int i3, int i4, int[] iArr, int i5) {
        this.f2476D.m208c(i3, i4, iArr, null, i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c9  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f2, float f3, boolean z3) {
        return this.f2476D.m206a(f2, f3, z3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f2, float f3) {
        return this.f2476D.m207b(f2, f3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i3, int i4, int[] iArr, int[] iArr2) {
        return this.f2476D.m208c(i3, i4, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i3, int i4, int i5, int i6, int[] iArr) {
        return this.f2476D.m209d(i3, i4, i5, i6, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f2483j;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (AbstractC0200h.m592a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (AbstractC0200h.m592a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f2484k;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (AbstractC0200h.m592a(this)) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (AbstractC0200h.m592a(this)) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // p004B.InterfaceC0058k
    /* JADX INFO: renamed from: e */
    public final void mo219e(ViewGroup viewGroup, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        m1786m(i6, i7, iArr);
    }

    @Override // p004B.InterfaceC0057j
    /* JADX INFO: renamed from: f */
    public final boolean mo218f(View view, View view2, int i3, int i4) {
        return (i3 & 2) != 0;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m1781g(int i3) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i3);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m1785l(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i3 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i3 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i3 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m1791r(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.f2481h;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            m1791r(m1782h(rect), 0, 1, true);
            viewFindNextFocus.requestFocus(i3);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && !m1785l(viewFindFocus, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0059l c0059l = this.f2475C;
        return c0059l.f84c | c0059l.f83b;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f2477E == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f2477E = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f2477E;
    }

    /* JADX INFO: renamed from: h */
    public final int m1782h(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i3 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i4 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i3 - verticalFadingEdgeLength : i3;
        int i5 = rect.bottom;
        if (i5 > i4 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i4, (childAt.getBottom() + layoutParams.bottomMargin) - i3);
        }
        if (rect.top >= scrollY || i5 >= i4) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i4 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f2476D.m211f(0);
    }

    /* JADX INFO: renamed from: i */
    public final void m1783i(int i3) {
        if (getChildCount() > 0) {
            this.f2482i.fling(getScrollX(), getScrollY(), 0, i3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m1794u(2, 1);
            this.f2473A = getScrollY();
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f2476D.f80d;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m1784j(int i3) {
        int childCount;
        boolean z3 = i3 == 130;
        int height = getHeight();
        Rect rect = this.f2481h;
        rect.top = 0;
        rect.bottom = height;
        if (z3 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return m1790q(i3, rect.top, rect.bottom);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m1785l(View view, int i3, int i4) {
        Rect rect = this.f2481h;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i3 >= getScrollY() && rect.top - i3 <= getScrollY() + i4;
    }

    /* JADX INFO: renamed from: m */
    public final void m1786m(int i3, int i4, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i3);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f2476D.m209d(0, scrollY2, 0, i3 - scrollY2, null, i4, iArr);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i3, int i4, int i5, int i6) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i4, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    /* JADX INFO: renamed from: n */
    public final void m1787n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f2496w) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.f2485l = (int) motionEvent.getY(i3);
            this.f2496w = motionEvent.getPointerId(i3);
            VelocityTracker velocityTracker = this.f2490q;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m1788o(int i3, int i4, int i5, int i6) {
        boolean z3;
        boolean z4;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i7 = i5 + i3;
        if (i4 <= 0 && i4 >= 0) {
            z3 = false;
        } else {
            i4 = 0;
            z3 = true;
        }
        if (i7 > i6) {
            z4 = true;
        } else if (i7 < 0) {
            i6 = 0;
            z4 = true;
        } else {
            i6 = i7;
            z4 = false;
        }
        if (z4 && !this.f2476D.m211f(1)) {
            this.f2482i.springBack(i4, i6, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i4, i6);
        return z3 || z4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2487n = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r27) {
        /*
            Method dump skipped, instruction units count: 851
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0117  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int measuredHeight;
        super.onLayout(z3, i3, i4, i5, i6);
        int i7 = 0;
        this.f2486m = false;
        View view = this.f2488o;
        if (view != null && m1780k(view, this)) {
            View view2 = this.f2488o;
            Rect rect = this.f2481h;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iM1782h = m1782h(rect);
            if (iM1782h != 0) {
                scrollBy(0, iM1782h);
            }
        }
        this.f2488o = null;
        if (!this.f2487n) {
            if (this.f2474B != null) {
                scrollTo(getScrollX(), this.f2474B.f365a);
                this.f2474B = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i6 - i4) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i7 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i7 != scrollY) {
                scrollTo(getScrollX(), i7);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f2487n = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (this.f2491r && View.MeasureSpec.getMode(i4) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f3, boolean z3) {
        if (z3) {
            return false;
        }
        dispatchNestedFling(0.0f, f3, true);
        m1783i((int) f3);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return this.f2476D.m207b(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i3, int i4, int[] iArr) {
        this.f2476D.m208c(i3, i4, iArr, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i3, int i4, int i5, int i6) {
        m1786m(i6, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i3) {
        mo214a(view, view2, i3, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i3, int i4, boolean z3, boolean z4) {
        super.scrollTo(i3, i4);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (i3 == 2) {
            i3 = 130;
        } else if (i3 == 1) {
            i3 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i3) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i3);
        if (viewFindNextFocus != null && m1785l(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i3, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0202j)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0202j c0202j = (C0202j) parcelable;
        super.onRestoreInstanceState(c0202j.getSuperState());
        this.f2474B = c0202j;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0202j c0202j = new C0202j(super.onSaveInstanceState());
        c0202j.f365a = getScrollY();
        return c0202j;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i3, int i4, int i5, int i6) {
        super.onScrollChanged(i3, i4, i5, i6);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m1785l(viewFindFocus, 0, i6)) {
            return;
        }
        Rect rect = this.f2481h;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iM1782h = m1782h(rect);
        if (iM1782h != 0) {
            if (this.f2492s) {
                m1793t(0, iM1782h, false);
            } else {
                scrollBy(0, iM1782h);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i3) {
        return mo218f(view, view2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        mo216c(view, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.f2490q == null) {
            this.f2490q = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2499z = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f2 = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.f2499z);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f2484k;
            EdgeEffect edgeEffect2 = this.f2483j;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f2490q;
                velocityTracker.computeCurrentVelocity(1000, this.f2495v);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f2496w);
                if (Math.abs(yVelocity) >= this.f2494u) {
                    if (AbstractC0776a.m1454u(edgeEffect2) != 0.0f) {
                        if (m1792s(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            m1783i(-yVelocity);
                        }
                    } else if (AbstractC0776a.m1454u(edgeEffect) != 0.0f) {
                        int i3 = -yVelocity;
                        if (m1792s(edgeEffect, i3)) {
                            edgeEffect.onAbsorb(i3);
                        } else {
                            m1783i(i3);
                        }
                    } else {
                        int i4 = -yVelocity;
                        float f3 = i4;
                        if (!this.f2476D.m207b(0.0f, f3)) {
                            dispatchNestedFling(0.0f, f3, true);
                            m1783i(i4);
                        }
                    }
                } else if (this.f2482i.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f2496w = -1;
                this.f2489p = false;
                VelocityTracker velocityTracker2 = this.f2490q;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f2490q = null;
                }
                m1796w(0);
                this.f2483j.onRelease();
                this.f2484k.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f2496w);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f2496w + " in onTouchEvent");
                } else {
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    int i5 = this.f2485l - y2;
                    float x2 = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i5 / getHeight();
                    if (AbstractC0776a.m1454u(edgeEffect2) != 0.0f) {
                        float f4 = -AbstractC0776a.m1409C(edgeEffect2, -height, x2);
                        if (AbstractC0776a.m1454u(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                        f2 = f4;
                    } else if (AbstractC0776a.m1454u(edgeEffect) != 0.0f) {
                        float fM1409C = AbstractC0776a.m1409C(edgeEffect, height, 1.0f - x2);
                        if (AbstractC0776a.m1454u(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                        f2 = fM1409C;
                    }
                    int iRound = Math.round(f2 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    int i6 = i5 - iRound;
                    if (!this.f2489p && Math.abs(i6) > this.f2493t) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f2489p = true;
                        i6 = i6 > 0 ? i6 - this.f2493t : i6 + this.f2493t;
                    }
                    if (this.f2489p) {
                        int iM1791r = m1791r(i6, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f2485l = y2 - iM1791r;
                        this.f2499z += iM1791r;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f2489p && getChildCount() > 0 && this.f2482i.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f2496w = -1;
                this.f2489p = false;
                VelocityTracker velocityTracker3 = this.f2490q;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f2490q = null;
                }
                m1796w(0);
                this.f2483j.onRelease();
                this.f2484k.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f2485l = (int) motionEvent.getY(actionIndex);
                this.f2496w = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m1787n(motionEvent);
                this.f2485l = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f2496w));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f2489p && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f2482i.isFinished()) {
                this.f2482i.abortAnimation();
                m1796w(1);
            }
            int y3 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f2485l = y3;
            this.f2496w = pointerId;
            m1794u(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f2490q;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m1789p(int i3) {
        boolean z3 = i3 == 130;
        int height = getHeight();
        Rect rect = this.f2481h;
        if (z3) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i4 = rect.top;
        int i5 = height + i4;
        rect.bottom = i5;
        m1790q(i3, i4, i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX INFO: renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m1790q(int r18, int r19, int r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            int r4 = r17.getHeight()
            int r5 = r17.getScrollY()
            int r4 = r4 + r5
            r6 = 33
            if (r1 != r6) goto L17
            r6 = 1
            goto L18
        L17:
            r6 = 0
        L18:
            r9 = 2
            java.util.ArrayList r9 = r0.getFocusables(r9)
            int r10 = r9.size()
            r11 = 0
            r12 = 0
            r13 = 0
        L24:
            if (r12 >= r10) goto L6c
            java.lang.Object r14 = r9.get(r12)
            android.view.View r14 = (android.view.View) r14
            int r15 = r14.getTop()
            int r7 = r14.getBottom()
            if (r2 >= r7) goto L69
            if (r15 >= r3) goto L69
            if (r2 >= r15) goto L3f
            if (r7 >= r3) goto L3f
            r16 = 1
            goto L41
        L3f:
            r16 = 0
        L41:
            if (r11 != 0) goto L47
            r11 = r14
            r13 = r16
            goto L69
        L47:
            if (r6 == 0) goto L4f
            int r8 = r11.getTop()
            if (r15 < r8) goto L57
        L4f:
            if (r6 != 0) goto L59
            int r8 = r11.getBottom()
            if (r7 <= r8) goto L59
        L57:
            r7 = 1
            goto L5a
        L59:
            r7 = 0
        L5a:
            if (r13 == 0) goto L61
            if (r16 == 0) goto L69
            if (r7 == 0) goto L69
            goto L68
        L61:
            if (r16 == 0) goto L66
            r11 = r14
            r13 = 1
            goto L69
        L66:
            if (r7 == 0) goto L69
        L68:
            r11 = r14
        L69:
            int r12 = r12 + 1
            goto L24
        L6c:
            if (r11 != 0) goto L6f
            r11 = r0
        L6f:
            if (r2 < r5) goto L75
            if (r3 > r4) goto L75
            r7 = 0
            goto L82
        L75:
            if (r6 == 0) goto L7b
            int r2 = r2 - r5
        L78:
            r3 = 0
            r4 = 1
            goto L7e
        L7b:
            int r2 = r3 - r4
            goto L78
        L7e:
            r0.m1791r(r2, r3, r4, r4)
            r7 = r4
        L82:
            android.view.View r2 = r17.findFocus()
            if (r11 == r2) goto L8b
            r11.requestFocus(r1)
        L8b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.m1790q(int, int, int):boolean");
    }

    /* JADX INFO: renamed from: r */
    public final int m1791r(int i3, int i4, int i5, boolean z3) {
        int i6;
        int i7;
        boolean z4;
        VelocityTracker velocityTracker;
        if (i5 == 1) {
            m1794u(2, i5);
        }
        boolean zM208c = this.f2476D.m208c(0, i3, this.f2498y, this.f2497x, i5);
        int[] iArr = this.f2498y;
        int[] iArr2 = this.f2497x;
        if (zM208c) {
            i6 = i3 - iArr[1];
            i7 = iArr2[1];
        } else {
            i6 = i3;
            i7 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z5 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z3;
        boolean z6 = m1788o(i6, 0, scrollY, scrollRange) && !this.f2476D.m211f(i5);
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        this.f2476D.m209d(0, scrollY2, 0, i6 - scrollY2, this.f2497x, i5, iArr);
        int i8 = i7 + iArr2[1];
        int i9 = i6 - iArr[1];
        int i10 = scrollY + i9;
        EdgeEffect edgeEffect = this.f2484k;
        EdgeEffect edgeEffect2 = this.f2483j;
        if (i10 < 0) {
            if (z5) {
                AbstractC0776a.m1409C(edgeEffect2, (-i9) / getHeight(), i4 / getWidth());
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i10 > scrollRange && z5) {
            AbstractC0776a.m1409C(edgeEffect, i9 / getHeight(), 1.0f - (i4 / getWidth()));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (edgeEffect2.isFinished() && edgeEffect.isFinished()) {
            z4 = z6;
        } else {
            postInvalidateOnAnimation();
            z4 = false;
        }
        if (z4 && i5 == 0 && (velocityTracker = this.f2490q) != null) {
            velocityTracker.clear();
        }
        if (i5 == 1) {
            m1796w(i5);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i8;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f2486m) {
            this.f2488o = view2;
        } else {
            Rect rect = this.f2481h;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iM1782h = m1782h(rect);
            if (iM1782h != 0) {
                scrollBy(0, iM1782h);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iM1782h = m1782h(rect);
        boolean z4 = iM1782h != 0;
        if (z4) {
            if (z3) {
                scrollBy(0, iM1782h);
            } else {
                m1793t(0, iM1782h, false);
            }
        }
        return z4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        VelocityTracker velocityTracker;
        if (z3 && (velocityTracker = this.f2490q) != null) {
            velocityTracker.recycle();
            this.f2490q = null;
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f2486m = true;
        super.requestLayout();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m1792s(EdgeEffect edgeEffect, int i3) {
        if (i3 > 0) {
            return true;
        }
        float fM1454u = AbstractC0776a.m1454u(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i3) * 0.35f;
        float f2 = this.f2479f * 0.015f;
        double dLog = Math.log(fAbs / f2);
        double d3 = f2470G;
        return ((float) (Math.exp((d3 / (d3 - 1.0d)) * dLog) * ((double) f2))) < fM1454u;
    }

    @Override // android.view.View
    public final void scrollTo(int i3, int i4) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i3 < 0) {
                i3 = 0;
            } else if (width + i3 > width2) {
                i3 = width2 - width;
            }
            if (height >= height2 || i4 < 0) {
                i4 = 0;
            } else if (height + i4 > height2) {
                i4 = height2 - height;
            }
            if (i3 == getScrollX() && i4 == getScrollY()) {
                return;
            }
            super.scrollTo(i3, i4);
        }
    }

    public void setFillViewport(boolean z3) {
        if (z3 != this.f2491r) {
            this.f2491r = z3;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        C0056i c0056i = this.f2476D;
        if (c0056i.f80d) {
            Field field = AbstractC0024B.f28a;
            AbstractC0066s.m251z(c0056i.f79c);
        }
        c0056i.f80d = z3;
    }

    public void setSmoothScrollingEnabled(boolean z3) {
        this.f2492s = z3;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i3) {
        return this.f2476D.m212g(i3, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        m1796w(0);
    }

    /* JADX INFO: renamed from: t */
    public final void m1793t(int i3, int i4, boolean z3) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f2480g > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f2482i.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i4 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z3) {
                m1794u(2, 1);
            } else {
                m1796w(1);
            }
            this.f2473A = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.f2482i.isFinished()) {
                this.f2482i.abortAnimation();
                m1796w(1);
            }
            scrollBy(i3, i4);
        }
        this.f2480g = AnimationUtils.currentAnimationTimeMillis();
    }

    /* JADX INFO: renamed from: u */
    public final void m1794u(int i3, int i4) {
        this.f2476D.m212g(2, i4);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m1795v(MotionEvent motionEvent) {
        boolean z3;
        EdgeEffect edgeEffect = this.f2483j;
        if (AbstractC0776a.m1454u(edgeEffect) != 0.0f) {
            AbstractC0776a.m1409C(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z3 = true;
        } else {
            z3 = false;
        }
        EdgeEffect edgeEffect2 = this.f2484k;
        if (AbstractC0776a.m1454u(edgeEffect2) == 0.0f) {
            return z3;
        }
        AbstractC0776a.m1409C(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final void m1796w(int i3) {
        this.f2476D.m213h(i3);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3) {
        if (getChildCount() <= 0) {
            super.addView(view, i3);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i3, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(InterfaceC0201i interfaceC0201i) {
    }
}
