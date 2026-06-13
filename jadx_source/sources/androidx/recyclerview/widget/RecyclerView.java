package androidx.recyclerview.widget;

import A2.i;
import B.AbstractC0017s;
import B.AbstractC0019u;
import B.C0008i;
import B.F;
import C.k;
import C0.c;
import C0.d;
import D0.g;
import G0.f;
import S.a;
import T.A;
import T.B;
import T.C;
import T.C0103b;
import T.C0104c;
import T.C0108g;
import T.C0109h;
import T.D;
import T.E;
import T.G;
import T.InterpolatorC0116o;
import T.O;
import T.RunnableC0111j;
import T.p;
import T.q;
import T.r;
import T.s;
import T.t;
import T.u;
import T.v;
import T.w;
import T.x;
import T.y;
import T.z;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final int[] f2623m0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final int[] f2624n0 = {R.attr.clipToPadding};

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final Class[] f2625o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final InterpolatorC0116o f2626p0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f2627A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f2628B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f2629C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public r f2630D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public EdgeEffect f2631E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public EdgeEffect f2632F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public EdgeEffect f2633G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public EdgeEffect f2634H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public s f2635I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f2636J;
    public int K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public VelocityTracker f2637L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f2638M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f2639N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f2640O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f2641P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f2642Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final int f2643R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final int f2644S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final float f2645T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final float f2646U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f2647V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final E f2648W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public RunnableC0111j f2649a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final C0109h f2650b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final C f2651c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ArrayList f2652d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final f f2653e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f2654f;
    public G f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public B f2655g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public C0008i f2656g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f2657h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final int[] f2658h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f2659i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final int[] f2660i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f2661j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int[] f2662j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2663k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final ArrayList f2664k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f2665l;
    public final c l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f2666m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public t f2667n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f2668o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f2669p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0108g f2670q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2671r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2672s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2673t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2674u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2675v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2676x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final AccessibilityManager f2677y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f2678z;

    static {
        Class cls = Integer.TYPE;
        f2625o0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f2626p0 = new InterpolatorC0116o();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        float fA;
        char c3;
        int i3;
        TypedArray typedArray;
        char c4;
        Object[] objArr;
        Constructor constructor;
        super(context, attributeSet, 0);
        this.f2654f = new z(this);
        this.f2661j = new g();
        this.f2665l = new Rect();
        this.f2666m = new Rect();
        new RectF();
        this.f2668o = new ArrayList();
        this.f2669p = new ArrayList();
        this.f2674u = 0;
        this.f2678z = false;
        this.f2627A = false;
        this.f2628B = 0;
        this.f2629C = 0;
        this.f2630D = new r();
        C0104c c0104c = new C0104c();
        c0104c.f1780a = null;
        c0104c.f1781b = new ArrayList();
        c0104c.f1782c = 250L;
        c0104c.f1783d = 250L;
        c0104c.e = new ArrayList();
        c0104c.f1723f = new ArrayList();
        c0104c.f1724g = new ArrayList();
        c0104c.f1725h = new ArrayList();
        c0104c.f1726i = new ArrayList();
        c0104c.f1727j = new ArrayList();
        c0104c.f1728k = new ArrayList();
        c0104c.f1729l = new ArrayList();
        c0104c.f1730m = new ArrayList();
        c0104c.f1731n = new ArrayList();
        c0104c.f1732o = new ArrayList();
        this.f2635I = c0104c;
        this.f2636J = 0;
        this.K = -1;
        this.f2645T = Float.MIN_VALUE;
        this.f2646U = Float.MIN_VALUE;
        boolean z3 = true;
        this.f2647V = true;
        this.f2648W = new E(this);
        this.f2650b0 = new C0109h();
        C c5 = new C();
        c5.f1685a = 0;
        c5.f1686b = false;
        c5.f1687c = false;
        c5.f1688d = false;
        c5.e = false;
        this.f2651c0 = c5;
        f fVar = new f(8);
        this.f2653e0 = fVar;
        this.f2658h0 = new int[2];
        this.f2660i0 = new int[2];
        this.f2662j0 = new int[2];
        this.f2664k0 = new ArrayList();
        this.l0 = new c(7, this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2624n0, 0, 0);
            this.f2663k = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f2663k = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f2642Q = viewConfiguration.getScaledTouchSlop();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            Method method = F.f30a;
            fA = B.C.a(viewConfiguration);
        } else {
            fA = F.a(viewConfiguration, context);
        }
        this.f2645T = fA;
        this.f2646U = i4 >= 26 ? B.C.b(viewConfiguration) : F.a(viewConfiguration, context);
        this.f2643R = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2644S = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f2635I.f1780a = fVar;
        this.f2657h = new d(new g(this));
        this.f2659i = new d(new k(13, this));
        Field field = B.B.f28a;
        if ((i4 >= 26 ? AbstractC0019u.c(this) : 0) == 0 && i4 >= 26) {
            AbstractC0019u.m(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f2677y = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new G(this));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, a.f1617a, 0, 0);
            String string = typedArrayObtainStyledAttributes2.getString(7);
            if (typedArrayObtainStyledAttributes2.getInt(1, -1) == -1) {
                setDescendantFocusability(262144);
            }
            if (typedArrayObtainStyledAttributes2.getBoolean(2, false)) {
                StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes2.getDrawable(5);
                Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(6);
                StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes2.getDrawable(3);
                Drawable drawable2 = typedArrayObtainStyledAttributes2.getDrawable(4);
                if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                    throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + h());
                }
                Resources resources = getContext().getResources();
                c3 = 3;
                i3 = 4;
                typedArray = typedArrayObtainStyledAttributes2;
                c4 = 2;
                new C0108g(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(kz.oigroup.sapar.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(kz.oigroup.sapar.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(kz.oigroup.sapar.R.dimen.fastscroll_margin));
            } else {
                c3 = 3;
                i3 = 4;
                typedArray = typedArrayObtainStyledAttributes2;
                c4 = 2;
            }
            typedArray.recycle();
            if (string != null) {
                String strTrim = string.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.charAt(0) == '.') {
                        strTrim = context.getPackageName() + strTrim;
                    } else if (!strTrim.contains(".")) {
                        strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                    }
                    String str = strTrim;
                    try {
                        Class<? extends U> clsAsSubclass = (isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).loadClass(str).asSubclass(t.class);
                        try {
                            constructor = clsAsSubclass.getConstructor(f2625o0);
                            objArr = new Object[i3];
                            objArr[0] = context;
                            objArr[1] = attributeSet;
                            objArr[c4] = 0;
                            objArr[c3] = 0;
                        } catch (NoSuchMethodException e) {
                            objArr = null;
                            try {
                                constructor = clsAsSubclass.getConstructor(null);
                            } catch (NoSuchMethodException e3) {
                                e3.initCause(e);
                                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e3);
                            }
                        }
                        Object[] objArr2 = objArr;
                        constructor.setAccessible(true);
                        setLayoutManager((t) constructor.newInstance(objArr2));
                    } catch (ClassCastException e4) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e4);
                    } catch (ClassNotFoundException e5) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e5);
                    } catch (IllegalAccessException e6) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e6);
                    } catch (InstantiationException e7) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e7);
                    } catch (InvocationTargetException e8) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e8);
                    }
                }
            }
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f2623m0, 0, 0);
            z3 = typedArrayObtainStyledAttributes3.getBoolean(0, true);
            typedArrayObtainStyledAttributes3.recycle();
        } else {
            setDescendantFocusability(262144);
        }
        setNestedScrollingEnabled(z3);
    }

    private C0008i getScrollingChildHelper() {
        if (this.f2656g0 == null) {
            this.f2656g0 = new C0008i(this);
        }
        return this.f2656g0;
    }

    public static void j(View view) {
        if (view == null) {
            return;
        }
        ((u) view.getLayoutParams()).getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i3, int i4) {
        t tVar = this.f2667n;
        if (tVar != null) {
            tVar.getClass();
        }
        super.addFocusables(arrayList, i3, i4);
    }

    public final void b(String str) {
        if (this.f2628B > 0) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + h());
        }
        if (this.f2629C > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + h()));
        }
    }

    public final void c(int i3, int i4) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f2631E;
        if (edgeEffect == null || edgeEffect.isFinished() || i3 <= 0) {
            zIsFinished = false;
        } else {
            this.f2631E.onRelease();
            zIsFinished = this.f2631E.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f2633G;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i3 < 0) {
            this.f2633G.onRelease();
            zIsFinished |= this.f2633G.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f2632F;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i4 > 0) {
            this.f2632F.onRelease();
            zIsFinished |= this.f2632F.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f2634H;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i4 < 0) {
            this.f2634H.onRelease();
            zIsFinished |= this.f2634H.isFinished();
        }
        if (zIsFinished) {
            Field field = B.B.f28a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof u) && this.f2667n.d((u) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        t tVar = this.f2667n;
        if (tVar != null && tVar.b()) {
            return this.f2667n.f(this.f2651c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        t tVar = this.f2667n;
        if (tVar != null && tVar.b()) {
            this.f2667n.g(this.f2651c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        t tVar = this.f2667n;
        if (tVar != null && tVar.b()) {
            return this.f2667n.h(this.f2651c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        t tVar = this.f2667n;
        if (tVar != null && tVar.c()) {
            return this.f2667n.i(this.f2651c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        t tVar = this.f2667n;
        if (tVar != null && tVar.c()) {
            this.f2667n.j(this.f2651c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        t tVar = this.f2667n;
        if (tVar != null && tVar.c()) {
            return this.f2667n.k(this.f2651c0);
        }
        return 0;
    }

    public final void d() {
        d dVar = this.f2657h;
        if (!this.f2673t || this.f2678z) {
            int i3 = x.d.f5500a;
            Trace.beginSection("RV FullInvalidate");
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            Trace.endSection();
            return;
        }
        if (((ArrayList) dVar.f115g).size() > 0) {
            dVar.getClass();
            if (((ArrayList) dVar.f115g).size() > 0) {
                int i4 = x.d.f5500a;
                Trace.beginSection("RV FullInvalidate");
                Log.e("RecyclerView", "No adapter attached; skipping layout");
                Trace.endSection();
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f2, float f3, boolean z3) {
        return getScrollingChildHelper().a(f2, f3, z3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().b(f2, f3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i3, int i4, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i3, i4, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i3, int i4, int i5, int i6, int[] iArr) {
        return getScrollingChildHelper().d(i3, i4, i5, i6, iArr, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z3;
        super.draw(canvas);
        ArrayList arrayList = this.f2668o;
        int size = arrayList.size();
        boolean z4 = false;
        for (int i3 = 0; i3 < size; i3++) {
            C0108g c0108g = (C0108g) arrayList.get(i3);
            if (c0108g.f1748l != c0108g.f1750n.getWidth() || c0108g.f1749m != c0108g.f1750n.getHeight()) {
                c0108g.f1748l = c0108g.f1750n.getWidth();
                c0108g.f1749m = c0108g.f1750n.getHeight();
                c0108g.e(0);
            } else if (c0108g.f1758v != 0) {
                if (c0108g.f1751o) {
                    int i4 = c0108g.f1748l;
                    int i5 = c0108g.f1741d;
                    int i6 = i4 - i5;
                    int i7 = 0 - (0 / 2);
                    StateListDrawable stateListDrawable = c0108g.f1739b;
                    stateListDrawable.setBounds(0, 0, i5, 0);
                    int i8 = c0108g.f1749m;
                    Drawable drawable = c0108g.f1740c;
                    drawable.setBounds(0, 0, c0108g.e, i8);
                    RecyclerView recyclerView = c0108g.f1750n;
                    Field field = B.B.f28a;
                    if (recyclerView.getLayoutDirection() == 1) {
                        drawable.draw(canvas);
                        canvas.translate(i5, i7);
                        canvas.scale(-1.0f, 1.0f);
                        stateListDrawable.draw(canvas);
                        canvas.scale(1.0f, 1.0f);
                        canvas.translate(-i5, -i7);
                    } else {
                        canvas.translate(i6, 0.0f);
                        drawable.draw(canvas);
                        canvas.translate(0.0f, i7);
                        stateListDrawable.draw(canvas);
                        canvas.translate(-i6, -i7);
                    }
                }
                if (c0108g.f1752p) {
                    int i9 = c0108g.f1749m;
                    int i10 = c0108g.f1744h;
                    int i11 = i9 - i10;
                    StateListDrawable stateListDrawable2 = c0108g.f1742f;
                    stateListDrawable2.setBounds(0, 0, 0, i10);
                    int i12 = c0108g.f1748l;
                    Drawable drawable2 = c0108g.f1743g;
                    drawable2.setBounds(0, 0, i12, c0108g.f1745i);
                    canvas.translate(0.0f, i11);
                    drawable2.draw(canvas);
                    canvas.translate(0 - (0 / 2), 0.0f);
                    stateListDrawable2.draw(canvas);
                    canvas.translate(-r9, -i11);
                }
            }
        }
        EdgeEffect edgeEffect = this.f2631E;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z3 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f2663k ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f2631E;
            z3 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f2632F;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f2663k) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f2632F;
            z3 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f2633G;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f2663k ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f2633G;
            z3 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f2634H;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f2663k) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f2634H;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z4 = true;
            }
            z3 |= z4;
            canvas.restoreToCount(iSave4);
        }
        if ((z3 || this.f2635I == null || arrayList.size() <= 0 || !this.f2635I.b()) ? z3 : true) {
            Field field2 = B.B.f28a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j3) {
        return super.drawChild(canvas, view, j3);
    }

    public final void e(int i3, int i4) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        Field field = B.B.f28a;
        setMeasuredDimension(t.e(i3, paddingRight, getMinimumWidth()), t.e(i4, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final boolean f(int i3, int i4, int[] iArr, int[] iArr2, int i5) {
        return getScrollingChildHelper().c(i3, i4, iArr, iArr2, i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i3) {
        int i4;
        this.f2667n.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i3);
        if (viewFindNextFocus != null && !viewFindNextFocus.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i3);
            }
            o(viewFindNextFocus, null);
            return view;
        }
        if (viewFindNextFocus != null && viewFindNextFocus != this && i(viewFindNextFocus) != null) {
            if (view == null || i(view) == null) {
                return viewFindNextFocus;
            }
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.f2665l;
            byte b3 = 0;
            rect.set(0, 0, width, height);
            int width2 = viewFindNextFocus.getWidth();
            int height2 = viewFindNextFocus.getHeight();
            Rect rect2 = this.f2666m;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect2);
            RecyclerView recyclerView = this.f2667n.f1785b;
            Field field = B.B.f28a;
            int i5 = recyclerView.getLayoutDirection() == 1 ? -1 : 1;
            int i6 = rect.left;
            int i7 = rect2.left;
            if ((i6 < i7 || rect.right <= i7) && rect.right < rect2.right) {
                i4 = 1;
            } else {
                int i8 = rect.right;
                int i9 = rect2.right;
                i4 = ((i8 > i9 || i6 >= i9) && i6 > i7) ? -1 : 0;
            }
            int i10 = rect.top;
            int i11 = rect2.top;
            if ((i10 < i11 || rect.bottom <= i11) && rect.bottom < rect2.bottom) {
                b3 = 1;
            } else {
                int i12 = rect.bottom;
                int i13 = rect2.bottom;
                if ((i12 > i13 || i10 >= i13) && i10 > i11) {
                    b3 = -1;
                }
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 17) {
                        if (i3 != 33) {
                            if (i3 != 66) {
                                if (i3 != 130) {
                                    throw new IllegalArgumentException("Invalid direction: " + i3 + h());
                                }
                                if (b3 > 0) {
                                    return viewFindNextFocus;
                                }
                            } else if (i4 > 0) {
                                return viewFindNextFocus;
                            }
                        } else if (b3 < 0) {
                            return viewFindNextFocus;
                        }
                    } else if (i4 < 0) {
                        return viewFindNextFocus;
                    }
                } else {
                    if (b3 > 0) {
                        return viewFindNextFocus;
                    }
                    if (b3 == 0 && i4 * i5 >= 0) {
                        return viewFindNextFocus;
                    }
                }
            } else {
                if (b3 < 0) {
                    return viewFindNextFocus;
                }
                if (b3 == 0 && i4 * i5 <= 0) {
                    return viewFindNextFocus;
                }
            }
        }
        return super.focusSearch(view, i3);
    }

    public final boolean g(int[] iArr, int i3) {
        return getScrollingChildHelper().d(0, 0, 0, 0, iArr, i3, null);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        t tVar = this.f2667n;
        if (tVar != null) {
            return tVar.l();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        t tVar = this.f2667n;
        if (tVar != null) {
            return tVar.m(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    public p getAdapter() {
        return null;
    }

    @Override // android.view.View
    public int getBaseline() {
        t tVar = this.f2667n;
        if (tVar == null) {
            return super.getBaseline();
        }
        tVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i3, int i4) {
        return super.getChildDrawingOrder(i3, i4);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f2663k;
    }

    public G getCompatAccessibilityDelegate() {
        return this.f0;
    }

    public r getEdgeEffectFactory() {
        return this.f2630D;
    }

    public s getItemAnimator() {
        return this.f2635I;
    }

    public int getItemDecorationCount() {
        return this.f2668o.size();
    }

    public t getLayoutManager() {
        return this.f2667n;
    }

    public int getMaxFlingVelocity() {
        return this.f2644S;
    }

    public int getMinFlingVelocity() {
        return this.f2643R;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public v getOnFlingListener() {
        return null;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f2647V;
    }

    public y getRecycledViewPool() {
        z zVar = this.f2654f;
        if (((y) zVar.f1798j) == null) {
            y yVar = new y();
            yVar.f1792a = new SparseArray();
            yVar.f1793b = 0;
            zVar.f1798j = yVar;
        }
        return (y) zVar.f1798j;
    }

    public int getScrollState() {
        return this.f2636J;
    }

    public final String h() {
        return " " + super.toString() + ", adapter:null, layout:" + this.f2667n + ", context:" + getContext();
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final View i(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f2671r;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f75d;
    }

    public final boolean k() {
        return getScrollingChildHelper().f(1);
    }

    public final boolean l() {
        return !this.f2673t || this.f2678z || ((ArrayList) this.f2657h.f115g).size() > 0;
    }

    public final void m() {
        int iC = this.f2659i.C();
        for (int i3 = 0; i3 < iC; i3++) {
            ((u) this.f2659i.B(i3).getLayoutParams()).f1791b = true;
        }
        ArrayList arrayList = (ArrayList) this.f2654f.f1797i;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public final void n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.K) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.K = motionEvent.getPointerId(i3);
            int x2 = (int) (motionEvent.getX(i3) + 0.5f);
            this.f2640O = x2;
            this.f2638M = x2;
            int y2 = (int) (motionEvent.getY(i3) + 0.5f);
            this.f2641P = y2;
            this.f2639N = y2;
        }
    }

    public final void o(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f2665l;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof u) {
            u uVar = (u) layoutParams;
            if (!uVar.f1791b) {
                int i3 = rect.left;
                Rect rect2 = uVar.f1790a;
                rect.left = i3 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f2667n.G(this, view, this.f2665l, !this.f2673t, view2 == null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f2628B = r0
            r1 = 1
            r5.f2671r = r1
            boolean r2 = r5.f2673t
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            r0 = r1
        L14:
            r5.f2673t = r0
            T.t r0 = r5.f2667n
            if (r0 == 0) goto L1c
            r0.e = r1
        L1c:
            java.lang.ThreadLocal r0 = T.RunnableC0111j.f1766j
            java.lang.Object r1 = r0.get()
            T.j r1 = (T.RunnableC0111j) r1
            r5.f2649a0 = r1
            if (r1 != 0) goto L64
            T.j r1 = new T.j
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1768f = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1771i = r2
            r5.f2649a0 = r1
            java.lang.reflect.Field r1 = B.B.f28a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L56
            if (r1 == 0) goto L56
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L56
            goto L58
        L56:
            r1 = 1114636288(0x42700000, float:60.0)
        L58:
            T.j r2 = r5.f2649a0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f1770h = r3
            r0.set(r2)
        L64:
            T.j r0 = r5.f2649a0
            java.util.ArrayList r0 = r0.f1768f
            r0.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Object obj;
        super.onDetachedFromWindow();
        s sVar = this.f2635I;
        if (sVar != null) {
            sVar.a();
        }
        setScrollState(0);
        E e = this.f2648W;
        e.f1695l.removeCallbacks(e);
        e.f1691h.abortAnimation();
        this.f2671r = false;
        t tVar = this.f2667n;
        if (tVar != null) {
            tVar.e = false;
            tVar.z(this);
        }
        this.f2664k0.clear();
        removeCallbacks(this.l0);
        this.f2661j.getClass();
        do {
            m0.y yVar = O.f1720a;
            int i3 = yVar.f4843a;
            obj = null;
            if (i3 > 0) {
                int i4 = i3 - 1;
                Object[] objArr = (Object[]) yVar.f4844b;
                Object obj2 = objArr[i4];
                i.c(obj2, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
                objArr[i4] = null;
                yVar.f4843a--;
                obj = obj2;
            }
        } while (obj != null);
        RunnableC0111j runnableC0111j = this.f2649a0;
        if (runnableC0111j != null) {
            runnableC0111j.f1768f.remove(this);
            this.f2649a0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f2668o;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((C0108g) arrayList.get(i3)).getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            T.t r0 = r5.f2667n
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.f2675v
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L77
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3e
            T.t r0 = r5.f2667n
            boolean r0 = r0.c()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = r2
        L2d:
            T.t r3 = r5.f2667n
            boolean r3 = r3.b()
            if (r3 == 0) goto L3c
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L64
        L3c:
            r3 = r2
            goto L64
        L3e:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L62
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            T.t r3 = r5.f2667n
            boolean r3 = r3.c()
            if (r3 == 0) goto L57
            float r0 = -r0
            goto L3c
        L57:
            T.t r3 = r5.f2667n
            boolean r3 = r3.b()
            if (r3 == 0) goto L62
            r3 = r0
            r0 = r2
            goto L64
        L62:
            r0 = r2
            r3 = r0
        L64:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6c
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L77
        L6c:
            float r2 = r5.f2645T
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f2646U
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.q(r2, r0, r6)
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        if (this.f2675v) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 3 || action == 0) {
            this.f2670q = null;
        }
        ArrayList arrayList = this.f2669p;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C0108g c0108g = (C0108g) arrayList.get(i3);
            if (c0108g.c(motionEvent) && action != 3) {
                this.f2670q = c0108g;
                p();
                setScrollState(0);
                return true;
            }
        }
        t tVar = this.f2667n;
        if (tVar == null) {
            return false;
        }
        boolean zB = tVar.b();
        boolean zC = this.f2667n.c();
        if (this.f2637L == null) {
            this.f2637L = VelocityTracker.obtain();
        }
        this.f2637L.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.w) {
                this.w = false;
            }
            this.K = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.f2640O = x2;
            this.f2638M = x2;
            int y2 = (int) (motionEvent.getY() + 0.5f);
            this.f2641P = y2;
            this.f2639N = y2;
            if (this.f2636J == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
            }
            int[] iArr = this.f2662j0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i4 = zB;
            if (zC) {
                i4 = (zB ? 1 : 0) | 2;
            }
            getScrollingChildHelper().g(i4, 0);
        } else if (actionMasked == 1) {
            this.f2637L.clear();
            s(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.K);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.K + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f2636J != 1) {
                int i5 = x3 - this.f2638M;
                int i6 = y3 - this.f2639N;
                if (!zB || Math.abs(i5) <= this.f2642Q) {
                    z3 = false;
                } else {
                    this.f2640O = x3;
                    z3 = true;
                }
                if (zC && Math.abs(i6) > this.f2642Q) {
                    this.f2641P = y3;
                    z3 = true;
                }
                if (z3) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            p();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.K = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f2640O = x4;
            this.f2638M = x4;
            int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f2641P = y4;
            this.f2639N = y4;
        } else if (actionMasked == 6) {
            n(motionEvent);
        }
        return this.f2636J == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int i7 = x.d.f5500a;
        Trace.beginSection("RV OnLayout");
        Log.e("RecyclerView", "No adapter attached; skipping layout");
        Trace.endSection();
        this.f2673t = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        t tVar = this.f2667n;
        if (tVar == null) {
            e(i3, i4);
            return;
        }
        if (tVar.y()) {
            View.MeasureSpec.getMode(i3);
            View.MeasureSpec.getMode(i4);
            this.f2667n.f1785b.e(i3, i4);
        } else {
            if (this.f2672s) {
                this.f2667n.f1785b.e(i3, i4);
                return;
            }
            C c3 = this.f2651c0;
            if (c3.e) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            c3.getClass();
            this.f2674u++;
            this.f2667n.f1785b.e(i3, i4);
            if (this.f2674u < 1) {
                this.f2674u = 1;
            }
            this.f2674u--;
            c3.f1687c = false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (this.f2628B > 0) {
            return false;
        }
        return super.onRequestFocusInDescendants(i3, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof B)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        B b3 = (B) parcelable;
        this.f2655g = b3;
        super.onRestoreInstanceState(b3.f479a);
        t tVar = this.f2667n;
        if (tVar == null || (parcelable2 = this.f2655g.f1684c) == null) {
            return;
        }
        tVar.B(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        B b3 = new B(super.onSaveInstanceState());
        B b4 = this.f2655g;
        if (b4 != null) {
            b3.f1684c = b4.f1684c;
        } else {
            t tVar = this.f2667n;
            if (tVar != null) {
                b3.f1684c = tVar.C();
            } else {
                b3.f1684c = null;
            }
        }
        return b3;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        if (i3 == i5 && i4 == i6) {
            return;
        }
        this.f2634H = null;
        this.f2632F = null;
        this.f2633G = null;
        this.f2631E = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instruction units count: 869
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        VelocityTracker velocityTracker = this.f2637L;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        s(0);
        EdgeEffect edgeEffect = this.f2631E;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f2631E.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f2632F;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f2632F.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f2633G;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f2633G.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f2634H;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f2634H.isFinished();
        }
        if (zIsFinished) {
            Field field = B.B.f28a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(int r11, int r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.q(int, int, android.view.MotionEvent):void");
    }

    public final void r(int i3, int i4) {
        int iRound;
        t tVar = this.f2667n;
        if (tVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2675v) {
            return;
        }
        int i5 = !tVar.b() ? 0 : i3;
        int i6 = !this.f2667n.c() ? 0 : i4;
        if (i5 == 0 && i6 == 0) {
            return;
        }
        E e = this.f2648W;
        e.getClass();
        int iAbs = Math.abs(i5);
        int iAbs2 = Math.abs(i6);
        boolean z3 = iAbs > iAbs2;
        int iSqrt = (int) Math.sqrt(0);
        int iSqrt2 = (int) Math.sqrt((i6 * i6) + (i5 * i5));
        RecyclerView recyclerView = e.f1695l;
        int width = z3 ? recyclerView.getWidth() : recyclerView.getHeight();
        int i7 = width / 2;
        float f2 = width;
        float f3 = i7;
        float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f2) - 0.5f) * 0.47123894f)) * f3) + f3;
        if (iSqrt > 0) {
            iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
        } else {
            if (!z3) {
                iAbs = iAbs2;
            }
            iRound = (int) (((iAbs / f2) + 1.0f) * 300.0f);
        }
        int iMin = Math.min(iRound, 2000);
        InterpolatorC0116o interpolatorC0116o = f2626p0;
        if (e.f1692i != interpolatorC0116o) {
            e.f1692i = interpolatorC0116o;
            e.f1691h = new OverScroller(recyclerView.getContext(), interpolatorC0116o);
        }
        recyclerView.setScrollState(2);
        e.f1690g = 0;
        e.f1689f = 0;
        e.f1691h.startScroll(0, 0, i5, i6, iMin);
        e.a();
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z3) {
        j(view);
        view.clearAnimation();
        j(view);
        super.removeDetachedView(view, z3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        this.f2667n.getClass();
        if (this.f2628B <= 0 && view2 != null) {
            o(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        return this.f2667n.G(this, view, rect, z3, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        ArrayList arrayList = this.f2669p;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((C0108g) arrayList.get(i3)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f2674u != 0 || this.f2675v) {
            return;
        }
        super.requestLayout();
    }

    public final void s(int i3) {
        getScrollingChildHelper().h(i3);
    }

    @Override // android.view.View
    public final void scrollBy(int i3, int i4) {
        t tVar = this.f2667n;
        if (tVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2675v) {
            return;
        }
        boolean zB = tVar.b();
        boolean zC = this.f2667n.c();
        if (zB || zC) {
            if (!zB) {
                i3 = 0;
            }
            if (!zC) {
                i4 = 0;
            }
            q(i3, i4, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i3, int i4) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (this.f2628B <= 0) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f2676x |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(G g3) {
        this.f0 = g3;
        B.B.a(this, g3);
    }

    public void setAdapter(p pVar) {
        setLayoutFrozen(false);
        s sVar = this.f2635I;
        if (sVar != null) {
            sVar.a();
        }
        t tVar = this.f2667n;
        z zVar = this.f2654f;
        if (tVar != null) {
            tVar.E();
            this.f2667n.F(zVar);
        }
        ((ArrayList) zVar.f1796h).clear();
        ArrayList arrayList = (ArrayList) zVar.f1797i;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            arrayList.get(size).getClass();
            throw new ClassCastException();
        }
        arrayList.clear();
        C0109h c0109h = ((RecyclerView) zVar.f1799k).f2650b0;
        c0109h.getClass();
        c0109h.f1761c = 0;
        d dVar = this.f2657h;
        dVar.N((ArrayList) dVar.f115g);
        dVar.N((ArrayList) dVar.f117i);
        ((ArrayList) zVar.f1796h).clear();
        ArrayList arrayList2 = (ArrayList) zVar.f1797i;
        int size2 = arrayList2.size() - 1;
        if (size2 >= 0) {
            arrayList2.get(size2).getClass();
            throw new ClassCastException();
        }
        arrayList2.clear();
        RecyclerView recyclerView = (RecyclerView) zVar.f1799k;
        C0109h c0109h2 = recyclerView.f2650b0;
        c0109h2.getClass();
        c0109h2.f1761c = 0;
        if (((y) zVar.f1798j) == null) {
            y yVar = new y();
            yVar.f1792a = new SparseArray();
            yVar.f1793b = 0;
            zVar.f1798j = yVar;
        }
        y yVar2 = (y) zVar.f1798j;
        if (yVar2.f1793b == 0) {
            SparseArray sparseArray = yVar2.f1792a;
            if (sparseArray.size() > 0) {
                ((x) sparseArray.valueAt(0)).getClass();
                throw null;
            }
        }
        this.f2651c0.f1686b = true;
        this.f2627A = this.f2627A;
        this.f2678z = true;
        int iC = this.f2659i.C();
        for (int i3 = 0; i3 < iC; i3++) {
            j(this.f2659i.B(i3));
        }
        m();
        int size3 = arrayList2.size();
        for (int i4 = 0; i4 < size3; i4++) {
            if (arrayList2.get(i4) != null) {
                throw new ClassCastException();
            }
        }
        int size4 = arrayList2.size() - 1;
        if (size4 >= 0) {
            arrayList2.get(size4).getClass();
            throw new ClassCastException();
        }
        arrayList2.clear();
        C0109h c0109h3 = recyclerView.f2650b0;
        c0109h3.getClass();
        c0109h3.f1761c = 0;
        requestLayout();
    }

    public void setChildDrawingOrderCallback(q qVar) {
        if (qVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z3) {
        if (z3 != this.f2663k) {
            this.f2634H = null;
            this.f2632F = null;
            this.f2633G = null;
            this.f2631E = null;
        }
        this.f2663k = z3;
        super.setClipToPadding(z3);
        if (this.f2673t) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(r rVar) {
        rVar.getClass();
        this.f2630D = rVar;
        this.f2634H = null;
        this.f2632F = null;
        this.f2633G = null;
        this.f2631E = null;
    }

    public void setHasFixedSize(boolean z3) {
        this.f2672s = z3;
    }

    public void setItemAnimator(s sVar) {
        s sVar2 = this.f2635I;
        if (sVar2 != null) {
            sVar2.a();
            this.f2635I.f1780a = null;
        }
        this.f2635I = sVar;
        if (sVar != null) {
            sVar.f1780a = this.f2653e0;
        }
    }

    public void setItemViewCacheSize(int i3) {
        z zVar = this.f2654f;
        zVar.f1794f = i3;
        zVar.c();
    }

    public void setLayoutFrozen(boolean z3) {
        if (z3 != this.f2675v) {
            b("Do not setLayoutFrozen in layout or scroll");
            if (!z3) {
                this.f2675v = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f2675v = true;
            this.w = true;
            setScrollState(0);
            E e = this.f2648W;
            e.f1695l.removeCallbacks(e);
            e.f1691h.abortAnimation();
        }
    }

    public void setLayoutManager(t tVar) {
        k kVar;
        if (tVar == this.f2667n) {
            return;
        }
        setScrollState(0);
        E e = this.f2648W;
        e.f1695l.removeCallbacks(e);
        e.f1691h.abortAnimation();
        t tVar2 = this.f2667n;
        z zVar = this.f2654f;
        if (tVar2 != null) {
            s sVar = this.f2635I;
            if (sVar != null) {
                sVar.a();
            }
            this.f2667n.E();
            this.f2667n.F(zVar);
            ((ArrayList) zVar.f1796h).clear();
            ArrayList arrayList = (ArrayList) zVar.f1797i;
            int size = arrayList.size() - 1;
            if (size >= 0) {
                arrayList.get(size).getClass();
                throw new ClassCastException();
            }
            arrayList.clear();
            C0109h c0109h = ((RecyclerView) zVar.f1799k).f2650b0;
            c0109h.getClass();
            c0109h.f1761c = 0;
            if (this.f2671r) {
                t tVar3 = this.f2667n;
                tVar3.e = false;
                tVar3.z(this);
            }
            this.f2667n.I(null);
            this.f2667n = null;
        } else {
            ((ArrayList) zVar.f1796h).clear();
            ArrayList arrayList2 = (ArrayList) zVar.f1797i;
            int size2 = arrayList2.size() - 1;
            if (size2 >= 0) {
                arrayList2.get(size2).getClass();
                throw new ClassCastException();
            }
            arrayList2.clear();
            C0109h c0109h2 = ((RecyclerView) zVar.f1799k).f2650b0;
            c0109h2.getClass();
            c0109h2.f1761c = 0;
        }
        d dVar = this.f2659i;
        ((C0103b) dVar.f115g).c();
        ArrayList arrayList3 = (ArrayList) dVar.f117i;
        int size3 = arrayList3.size() - 1;
        while (true) {
            kVar = (k) dVar.f116h;
            if (size3 < 0) {
                break;
            }
            j((View) arrayList3.get(size3));
            arrayList3.remove(size3);
            size3--;
        }
        RecyclerView recyclerView = (RecyclerView) kVar.f99g;
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            j(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f2667n = tVar;
        if (tVar != null) {
            if (tVar.f1785b != null) {
                throw new IllegalArgumentException("LayoutManager " + tVar + " is already attached to a RecyclerView:" + tVar.f1785b.h());
            }
            tVar.I(this);
            if (this.f2671r) {
                this.f2667n.e = true;
            }
        }
        zVar.c();
        requestLayout();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        C0008i scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f75d) {
            Field field = B.B.f28a;
            AbstractC0017s.z(scrollingChildHelper.f74c);
        }
        scrollingChildHelper.f75d = z3;
    }

    public void setPreserveFocusAfterLayout(boolean z3) {
        this.f2647V = z3;
    }

    public void setRecycledViewPool(y yVar) {
        z zVar = this.f2654f;
        if (((y) zVar.f1798j) != null) {
            r1.f1793b--;
        }
        zVar.f1798j = yVar;
        if (yVar != null) {
            ((RecyclerView) zVar.f1799k).getAdapter();
        }
    }

    public void setScrollState(int i3) {
        if (i3 == this.f2636J) {
            return;
        }
        this.f2636J = i3;
        if (i3 != 2) {
            E e = this.f2648W;
            e.f1695l.removeCallbacks(e);
            e.f1691h.abortAnimation();
        }
        t tVar = this.f2667n;
        if (tVar != null) {
            tVar.D(i3);
        }
        ArrayList arrayList = this.f2652d0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((w) this.f2652d0.get(size)).getClass();
            }
        }
    }

    public void setScrollingTouchSlop(int i3) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i3 != 0) {
            if (i3 == 1) {
                this.f2642Q = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i3 + "; using default value");
        }
        this.f2642Q = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(D d3) {
        this.f2654f.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i3) {
        return getScrollingChildHelper().g(i3, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        t tVar = this.f2667n;
        if (tVar != null) {
            return tVar.n(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    public void setOnFlingListener(v vVar) {
    }

    @Deprecated
    public void setOnScrollListener(w wVar) {
    }

    public void setRecyclerListener(A a3) {
    }
}
