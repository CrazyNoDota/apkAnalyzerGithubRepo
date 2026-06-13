package androidx.recyclerview.widget;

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
import p003A2.AbstractC0011i;
import p004B.AbstractC0024B;
import p004B.AbstractC0025C;
import p004B.AbstractC0028F;
import p004B.AbstractC0066s;
import p004B.AbstractC0068u;
import p004B.C0056i;
import p008C.C0087k;
import p009C0.C0098d;
import p009C0.RunnableC0097c;
import p013D0.C0136g;
import p024G0.C0214f;
import p068S.AbstractC0701a;
import p071T.AbstractC0723D;
import p071T.AbstractC0734O;
import p071T.AbstractC0750p;
import p071T.AbstractC0753s;
import p071T.AbstractC0754t;
import p071T.AbstractC0756v;
import p071T.AbstractC0757w;
import p071T.AbstractC0758x;
import p071T.C0721B;
import p071T.C0722C;
import p071T.C0726G;
import p071T.C0736b;
import p071T.C0737c;
import p071T.C0741g;
import p071T.C0742h;
import p071T.C0752r;
import p071T.C0755u;
import p071T.C0759y;
import p071T.C0760z;
import p071T.InterfaceC0720A;
import p071T.InterfaceC0751q;
import p071T.InterpolatorC0749o;
import p071T.RunnableC0724E;
import p071T.RunnableC0744j;
import p136m0.C1817y;
import p175x.AbstractC2131d;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup {

    /* JADX INFO: renamed from: m0 */
    public static final int[] f2750m0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: n0 */
    public static final int[] f2751n0 = {R.attr.clipToPadding};

    /* JADX INFO: renamed from: o0 */
    public static final Class[] f2752o0;

    /* JADX INFO: renamed from: p0 */
    public static final InterpolatorC0749o f2753p0;

    /* JADX INFO: renamed from: A */
    public boolean f2754A;

    /* JADX INFO: renamed from: B */
    public int f2755B;

    /* JADX INFO: renamed from: C */
    public final int f2756C;

    /* JADX INFO: renamed from: D */
    public C0752r f2757D;

    /* JADX INFO: renamed from: E */
    public EdgeEffect f2758E;

    /* JADX INFO: renamed from: F */
    public EdgeEffect f2759F;

    /* JADX INFO: renamed from: G */
    public EdgeEffect f2760G;

    /* JADX INFO: renamed from: H */
    public EdgeEffect f2761H;

    /* JADX INFO: renamed from: I */
    public AbstractC0753s f2762I;

    /* JADX INFO: renamed from: J */
    public int f2763J;

    /* JADX INFO: renamed from: K */
    public int f2764K;

    /* JADX INFO: renamed from: L */
    public VelocityTracker f2765L;

    /* JADX INFO: renamed from: M */
    public int f2766M;

    /* JADX INFO: renamed from: N */
    public int f2767N;

    /* JADX INFO: renamed from: O */
    public int f2768O;

    /* JADX INFO: renamed from: P */
    public int f2769P;

    /* JADX INFO: renamed from: Q */
    public int f2770Q;

    /* JADX INFO: renamed from: R */
    public final int f2771R;

    /* JADX INFO: renamed from: S */
    public final int f2772S;

    /* JADX INFO: renamed from: T */
    public final float f2773T;

    /* JADX INFO: renamed from: U */
    public final float f2774U;

    /* JADX INFO: renamed from: V */
    public boolean f2775V;

    /* JADX INFO: renamed from: W */
    public final RunnableC0724E f2776W;

    /* JADX INFO: renamed from: a0 */
    public RunnableC0744j f2777a0;

    /* JADX INFO: renamed from: b0 */
    public final C0742h f2778b0;

    /* JADX INFO: renamed from: c0 */
    public final C0722C f2779c0;

    /* JADX INFO: renamed from: d0 */
    public ArrayList f2780d0;

    /* JADX INFO: renamed from: e0 */
    public final C0214f f2781e0;

    /* JADX INFO: renamed from: f */
    public final C0760z f2782f;

    /* JADX INFO: renamed from: f0 */
    public C0726G f2783f0;

    /* JADX INFO: renamed from: g */
    public C0721B f2784g;

    /* JADX INFO: renamed from: g0 */
    public C0056i f2785g0;

    /* JADX INFO: renamed from: h */
    public final C0098d f2786h;

    /* JADX INFO: renamed from: h0 */
    public final int[] f2787h0;

    /* JADX INFO: renamed from: i */
    public final C0098d f2788i;

    /* JADX INFO: renamed from: i0 */
    public final int[] f2789i0;

    /* JADX INFO: renamed from: j */
    public final C0136g f2790j;

    /* JADX INFO: renamed from: j0 */
    public final int[] f2791j0;

    /* JADX INFO: renamed from: k */
    public boolean f2792k;

    /* JADX INFO: renamed from: k0 */
    public final ArrayList f2793k0;

    /* JADX INFO: renamed from: l */
    public final Rect f2794l;

    /* JADX INFO: renamed from: l0 */
    public final RunnableC0097c f2795l0;

    /* JADX INFO: renamed from: m */
    public final Rect f2796m;

    /* JADX INFO: renamed from: n */
    public AbstractC0754t f2797n;

    /* JADX INFO: renamed from: o */
    public final ArrayList f2798o;

    /* JADX INFO: renamed from: p */
    public final ArrayList f2799p;

    /* JADX INFO: renamed from: q */
    public C0741g f2800q;

    /* JADX INFO: renamed from: r */
    public boolean f2801r;

    /* JADX INFO: renamed from: s */
    public boolean f2802s;

    /* JADX INFO: renamed from: t */
    public boolean f2803t;

    /* JADX INFO: renamed from: u */
    public int f2804u;

    /* JADX INFO: renamed from: v */
    public boolean f2805v;

    /* JADX INFO: renamed from: w */
    public boolean f2806w;

    /* JADX INFO: renamed from: x */
    public int f2807x;

    /* JADX INFO: renamed from: y */
    public final AccessibilityManager f2808y;

    /* JADX INFO: renamed from: z */
    public boolean f2809z;

    static {
        Class cls = Integer.TYPE;
        f2752o0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f2753p0 = new InterpolatorC0749o();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        float fM46a;
        char c3;
        int i3;
        TypedArray typedArray;
        char c4;
        Object[] objArr;
        Constructor constructor;
        super(context, attributeSet, 0);
        this.f2782f = new C0760z(this);
        this.f2790j = new C0136g();
        this.f2794l = new Rect();
        this.f2796m = new Rect();
        new RectF();
        this.f2798o = new ArrayList();
        this.f2799p = new ArrayList();
        this.f2804u = 0;
        this.f2809z = false;
        this.f2754A = false;
        this.f2755B = 0;
        this.f2756C = 0;
        this.f2757D = new C0752r();
        C0737c c0737c = new C0737c();
        c0737c.f1865a = null;
        c0737c.f1866b = new ArrayList();
        c0737c.f1867c = 250L;
        c0737c.f1868d = 250L;
        c0737c.f1803e = new ArrayList();
        c0737c.f1804f = new ArrayList();
        c0737c.f1805g = new ArrayList();
        c0737c.f1806h = new ArrayList();
        c0737c.f1807i = new ArrayList();
        c0737c.f1808j = new ArrayList();
        c0737c.f1809k = new ArrayList();
        c0737c.f1810l = new ArrayList();
        c0737c.f1811m = new ArrayList();
        c0737c.f1812n = new ArrayList();
        c0737c.f1813o = new ArrayList();
        this.f2762I = c0737c;
        this.f2763J = 0;
        this.f2764K = -1;
        this.f2773T = Float.MIN_VALUE;
        this.f2774U = Float.MIN_VALUE;
        boolean z3 = true;
        this.f2775V = true;
        this.f2776W = new RunnableC0724E(this);
        this.f2778b0 = new C0742h();
        C0722C c0722c = new C0722C();
        c0722c.f1761a = 0;
        c0722c.f1762b = false;
        c0722c.f1763c = false;
        c0722c.f1764d = false;
        c0722c.f1765e = false;
        this.f2779c0 = c0722c;
        C0214f c0214f = new C0214f(8);
        this.f2781e0 = c0214f;
        this.f2787h0 = new int[2];
        this.f2789i0 = new int[2];
        this.f2791j0 = new int[2];
        this.f2793k0 = new ArrayList();
        this.f2795l0 = new RunnableC0097c(7, this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2751n0, 0, 0);
            this.f2792k = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f2792k = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f2770Q = viewConfiguration.getScaledTouchSlop();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            Method method = AbstractC0028F.f30a;
            fM46a = AbstractC0025C.m40a(viewConfiguration);
        } else {
            fM46a = AbstractC0028F.m46a(viewConfiguration, context);
        }
        this.f2773T = fM46a;
        this.f2774U = i4 >= 26 ? AbstractC0025C.m41b(viewConfiguration) : AbstractC0028F.m46a(viewConfiguration, context);
        this.f2771R = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2772S = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f2762I.f1865a = c0214f;
        this.f2786h = new C0098d(new C0136g(this));
        this.f2788i = new C0098d(new C0087k(13, this));
        Field field = AbstractC0024B.f28a;
        if ((i4 >= 26 ? AbstractC0068u.m258c(this) : 0) == 0 && i4 >= 26) {
            AbstractC0068u.m268m(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f2808y = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C0726G(this));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0701a.f1687a, 0, 0);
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
                    throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m2158h());
                }
                Resources resources = getContext().getResources();
                c3 = 3;
                i3 = 4;
                typedArray = typedArrayObtainStyledAttributes2;
                c4 = 2;
                new C0741g(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(kz.oigroup.sapar.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(kz.oigroup.sapar.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(kz.oigroup.sapar.R.dimen.fastscroll_margin));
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
                        Class<? extends U> clsAsSubclass = (isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).loadClass(str).asSubclass(AbstractC0754t.class);
                        try {
                            constructor = clsAsSubclass.getConstructor(f2752o0);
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
                        setLayoutManager((AbstractC0754t) constructor.newInstance(objArr2));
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
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f2750m0, 0, 0);
            z3 = typedArrayObtainStyledAttributes3.getBoolean(0, true);
            typedArrayObtainStyledAttributes3.recycle();
        } else {
            setDescendantFocusability(262144);
        }
        setNestedScrollingEnabled(z3);
    }

    private C0056i getScrollingChildHelper() {
        if (this.f2785g0 == null) {
            this.f2785g0 = new C0056i(this);
        }
        return this.f2785g0;
    }

    /* JADX INFO: renamed from: j */
    public static void m2151j(View view) {
        if (view == null) {
            return;
        }
        ((C0755u) view.getLayoutParams()).getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i3, int i4) {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t != null) {
            abstractC0754t.getClass();
        }
        super.addFocusables(arrayList, i3, i4);
    }

    /* JADX INFO: renamed from: b */
    public final void m2152b(String str) {
        if (this.f2755B > 0) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m2158h());
        }
        if (this.f2756C > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + m2158h()));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2153c(int i3, int i4) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f2758E;
        if (edgeEffect == null || edgeEffect.isFinished() || i3 <= 0) {
            zIsFinished = false;
        } else {
            this.f2758E.onRelease();
            zIsFinished = this.f2758E.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f2760G;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i3 < 0) {
            this.f2760G.onRelease();
            zIsFinished |= this.f2760G.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f2759F;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i4 > 0) {
            this.f2759F.onRelease();
            zIsFinished |= this.f2759F.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f2761H;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i4 < 0) {
            this.f2761H.onRelease();
            zIsFinished |= this.f2761H.isFinished();
        }
        if (zIsFinished) {
            Field field = AbstractC0024B.f28a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0755u) && this.f2797n.mo1377d((C0755u) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t != null && abstractC0754t.mo1375b()) {
            return this.f2797n.mo1378f(this.f2779c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t != null && abstractC0754t.mo1375b()) {
            this.f2797n.mo1379g(this.f2779c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t != null && abstractC0754t.mo1375b()) {
            return this.f2797n.mo1380h(this.f2779c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t != null && abstractC0754t.mo1376c()) {
            return this.f2797n.mo1381i(this.f2779c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t != null && abstractC0754t.mo1376c()) {
            this.f2797n.mo1382j(this.f2779c0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t != null && abstractC0754t.mo1376c()) {
            return this.f2797n.mo1383k(this.f2779c0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m2154d() {
        C0098d c0098d = this.f2786h;
        if (!this.f2803t || this.f2809z) {
            int i3 = AbstractC2131d.f5759a;
            Trace.beginSection("RV FullInvalidate");
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            Trace.endSection();
            return;
        }
        if (((ArrayList) c0098d.f124g).size() > 0) {
            c0098d.getClass();
            if (((ArrayList) c0098d.f124g).size() > 0) {
                int i4 = AbstractC2131d.f5759a;
                Trace.beginSection("RV FullInvalidate");
                Log.e("RecyclerView", "No adapter attached; skipping layout");
                Trace.endSection();
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f2, float f3, boolean z3) {
        return getScrollingChildHelper().m206a(f2, f3, z3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().m207b(f2, f3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i3, int i4, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m208c(i3, i4, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i3, int i4, int i5, int i6, int[] iArr) {
        return getScrollingChildHelper().m209d(i3, i4, i5, i6, iArr, 0, null);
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
        ArrayList arrayList = this.f2798o;
        int size = arrayList.size();
        boolean z4 = false;
        for (int i3 = 0; i3 < size; i3++) {
            C0741g c0741g = (C0741g) arrayList.get(i3);
            if (c0741g.f1830l != c0741g.f1832n.getWidth() || c0741g.f1831m != c0741g.f1832n.getHeight()) {
                c0741g.f1830l = c0741g.f1832n.getWidth();
                c0741g.f1831m = c0741g.f1832n.getHeight();
                c0741g.m1358e(0);
            } else if (c0741g.f1840v != 0) {
                if (c0741g.f1833o) {
                    int i4 = c0741g.f1830l;
                    int i5 = c0741g.f1822d;
                    int i6 = i4 - i5;
                    int i7 = 0 - (0 / 2);
                    StateListDrawable stateListDrawable = c0741g.f1820b;
                    stateListDrawable.setBounds(0, 0, i5, 0);
                    int i8 = c0741g.f1831m;
                    Drawable drawable = c0741g.f1821c;
                    drawable.setBounds(0, 0, c0741g.f1823e, i8);
                    RecyclerView recyclerView = c0741g.f1832n;
                    Field field = AbstractC0024B.f28a;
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
                if (c0741g.f1834p) {
                    int i9 = c0741g.f1831m;
                    int i10 = c0741g.f1826h;
                    int i11 = i9 - i10;
                    StateListDrawable stateListDrawable2 = c0741g.f1824f;
                    stateListDrawable2.setBounds(0, 0, 0, i10);
                    int i12 = c0741g.f1830l;
                    Drawable drawable2 = c0741g.f1825g;
                    drawable2.setBounds(0, 0, i12, c0741g.f1827i);
                    canvas.translate(0.0f, i11);
                    drawable2.draw(canvas);
                    canvas.translate(0 - (0 / 2), 0.0f);
                    stateListDrawable2.draw(canvas);
                    canvas.translate(-r9, -i11);
                }
            }
        }
        EdgeEffect edgeEffect = this.f2758E;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z3 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f2792k ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f2758E;
            z3 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f2759F;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f2792k) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f2759F;
            z3 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f2760G;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f2792k ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f2760G;
            z3 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f2761H;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f2792k) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f2761H;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z4 = true;
            }
            z3 |= z4;
            canvas.restoreToCount(iSave4);
        }
        if ((z3 || this.f2762I == null || arrayList.size() <= 0 || !this.f2762I.mo1353b()) ? z3 : true) {
            Field field2 = AbstractC0024B.f28a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j3) {
        return super.drawChild(canvas, view, j3);
    }

    /* JADX INFO: renamed from: e */
    public final void m2155e(int i3, int i4) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        Field field = AbstractC0024B.f28a;
        setMeasuredDimension(AbstractC0754t.m1362e(i3, paddingRight, getMinimumWidth()), AbstractC0754t.m1362e(i4, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX INFO: renamed from: f */
    public final boolean m2156f(int i3, int i4, int[] iArr, int[] iArr2, int i5) {
        return getScrollingChildHelper().m208c(i3, i4, iArr, iArr2, i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i3) {
        int i4;
        this.f2797n.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i3);
        if (viewFindNextFocus != null && !viewFindNextFocus.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i3);
            }
            m2164o(viewFindNextFocus, null);
            return view;
        }
        if (viewFindNextFocus != null && viewFindNextFocus != this && m2159i(viewFindNextFocus) != null) {
            if (view == null || m2159i(view) == null) {
                return viewFindNextFocus;
            }
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.f2794l;
            byte b3 = 0;
            rect.set(0, 0, width, height);
            int width2 = viewFindNextFocus.getWidth();
            int height2 = viewFindNextFocus.getHeight();
            Rect rect2 = this.f2796m;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect2);
            RecyclerView recyclerView = this.f2797n.f1870b;
            Field field = AbstractC0024B.f28a;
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
                                    throw new IllegalArgumentException("Invalid direction: " + i3 + m2158h());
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

    /* JADX INFO: renamed from: g */
    public final boolean m2157g(int[] iArr, int i3) {
        return getScrollingChildHelper().m209d(0, 0, 0, 0, iArr, i3, null);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t != null) {
            return abstractC0754t.mo1384l();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m2158h());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t != null) {
            return abstractC0754t.mo1385m(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m2158h());
    }

    public AbstractC0750p getAdapter() {
        return null;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t == null) {
            return super.getBaseline();
        }
        abstractC0754t.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i3, int i4) {
        return super.getChildDrawingOrder(i3, i4);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f2792k;
    }

    public C0726G getCompatAccessibilityDelegate() {
        return this.f2783f0;
    }

    public C0752r getEdgeEffectFactory() {
        return this.f2757D;
    }

    public AbstractC0753s getItemAnimator() {
        return this.f2762I;
    }

    public int getItemDecorationCount() {
        return this.f2798o.size();
    }

    public AbstractC0754t getLayoutManager() {
        return this.f2797n;
    }

    public int getMaxFlingVelocity() {
        return this.f2772S;
    }

    public int getMinFlingVelocity() {
        return this.f2771R;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public AbstractC0756v getOnFlingListener() {
        return null;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f2775V;
    }

    public C0759y getRecycledViewPool() {
        C0760z c0760z = this.f2782f;
        if (((C0759y) c0760z.f1884j) == null) {
            C0759y c0759y = new C0759y();
            c0759y.f1878a = new SparseArray();
            c0759y.f1879b = 0;
            c0760z.f1884j = c0759y;
        }
        return (C0759y) c0760z.f1884j;
    }

    public int getScrollState() {
        return this.f2763J;
    }

    /* JADX INFO: renamed from: h */
    public final String m2158h() {
        return " " + super.toString() + ", adapter:null, layout:" + this.f2797n + ", context:" + getContext();
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m211f(0);
    }

    /* JADX INFO: renamed from: i */
    public final View m2159i(View view) {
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
        return this.f2801r;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f80d;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m2160k() {
        return getScrollingChildHelper().m211f(1);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m2161l() {
        return !this.f2803t || this.f2809z || ((ArrayList) this.f2786h.f124g).size() > 0;
    }

    /* JADX INFO: renamed from: m */
    public final void m2162m() {
        int iM413C = this.f2788i.m413C();
        for (int i3 = 0; i3 < iM413C; i3++) {
            ((C0755u) this.f2788i.m412B(i3).getLayoutParams()).f1877b = true;
        }
        ArrayList arrayList = (ArrayList) this.f2782f.f1883i;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: n */
    public final void m2163n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f2764K) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.f2764K = motionEvent.getPointerId(i3);
            int x2 = (int) (motionEvent.getX(i3) + 0.5f);
            this.f2768O = x2;
            this.f2766M = x2;
            int y2 = (int) (motionEvent.getY(i3) + 0.5f);
            this.f2769P = y2;
            this.f2767N = y2;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m2164o(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f2794l;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C0755u) {
            C0755u c0755u = (C0755u) layoutParams;
            if (!c0755u.f1877b) {
                int i3 = rect.left;
                Rect rect2 = c0755u.f1876a;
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
        this.f2797n.m1371G(this, view, this.f2794l, !this.f2803t, view2 == null);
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
            r5.f2755B = r0
            r1 = 1
            r5.f2801r = r1
            boolean r2 = r5.f2803t
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            r0 = r1
        L14:
            r5.f2803t = r0
            T.t r0 = r5.f2797n
            if (r0 == 0) goto L1c
            r0.f1873e = r1
        L1c:
            java.lang.ThreadLocal r0 = p071T.RunnableC0744j.f1850j
            java.lang.Object r1 = r0.get()
            T.j r1 = (p071T.RunnableC0744j) r1
            r5.f2777a0 = r1
            if (r1 != 0) goto L64
            T.j r1 = new T.j
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1852f = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1855i = r2
            r5.f2777a0 = r1
            java.lang.reflect.Field r1 = p004B.AbstractC0024B.f28a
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
            T.j r2 = r5.f2777a0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f1854h = r3
            r0.set(r2)
        L64:
            T.j r0 = r5.f2777a0
            java.util.ArrayList r0 = r0.f1852f
            r0.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Object obj;
        super.onDetachedFromWindow();
        AbstractC0753s abstractC0753s = this.f2762I;
        if (abstractC0753s != null) {
            abstractC0753s.mo1352a();
        }
        setScrollState(0);
        RunnableC0724E runnableC0724E = this.f2776W;
        runnableC0724E.f1772l.removeCallbacks(runnableC0724E);
        runnableC0724E.f1768h.abortAnimation();
        this.f2801r = false;
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t != null) {
            abstractC0754t.f1873e = false;
            abstractC0754t.mo1396z(this);
        }
        this.f2793k0.clear();
        removeCallbacks(this.f2795l0);
        this.f2790j.getClass();
        do {
            C1817y c1817y = AbstractC0734O.f1800a;
            int i3 = c1817y.f5072a;
            obj = null;
            if (i3 > 0) {
                int i4 = i3 - 1;
                Object[] objArr = (Object[]) c1817y.f5073b;
                Object obj2 = objArr[i4];
                AbstractC0011i.m24c(obj2, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
                objArr[i4] = null;
                c1817y.f5072a--;
                obj = obj2;
            }
        } while (obj != null);
        RunnableC0744j runnableC0744j = this.f2777a0;
        if (runnableC0744j != null) {
            runnableC0744j.f1852f.remove(this);
            this.f2777a0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f2798o;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((C0741g) arrayList.get(i3)).getClass();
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
            T.t r0 = r5.f2797n
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.f2805v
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
            T.t r0 = r5.f2797n
            boolean r0 = r0.mo1376c()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = r2
        L2d:
            T.t r3 = r5.f2797n
            boolean r3 = r3.mo1375b()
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
            T.t r3 = r5.f2797n
            boolean r3 = r3.mo1376c()
            if (r3 == 0) goto L57
            float r0 = -r0
            goto L3c
        L57:
            T.t r3 = r5.f2797n
            boolean r3 = r3.mo1375b()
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
            float r2 = r5.f2773T
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f2774U
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.m2166q(r2, r0, r6)
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        if (this.f2805v) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 3 || action == 0) {
            this.f2800q = null;
        }
        ArrayList arrayList = this.f2799p;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C0741g c0741g = (C0741g) arrayList.get(i3);
            if (c0741g.m1357c(motionEvent) && action != 3) {
                this.f2800q = c0741g;
                m2165p();
                setScrollState(0);
                return true;
            }
        }
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t == null) {
            return false;
        }
        boolean zMo1375b = abstractC0754t.mo1375b();
        boolean zMo1376c = this.f2797n.mo1376c();
        if (this.f2765L == null) {
            this.f2765L = VelocityTracker.obtain();
        }
        this.f2765L.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f2806w) {
                this.f2806w = false;
            }
            this.f2764K = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.f2768O = x2;
            this.f2766M = x2;
            int y2 = (int) (motionEvent.getY() + 0.5f);
            this.f2769P = y2;
            this.f2767N = y2;
            if (this.f2763J == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
            }
            int[] iArr = this.f2791j0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i4 = zMo1375b;
            if (zMo1376c) {
                i4 = (zMo1375b ? 1 : 0) | 2;
            }
            getScrollingChildHelper().m212g(i4, 0);
        } else if (actionMasked == 1) {
            this.f2765L.clear();
            m2168s(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f2764K);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f2764K + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f2763J != 1) {
                int i5 = x3 - this.f2766M;
                int i6 = y3 - this.f2767N;
                if (!zMo1375b || Math.abs(i5) <= this.f2770Q) {
                    z3 = false;
                } else {
                    this.f2768O = x3;
                    z3 = true;
                }
                if (zMo1376c && Math.abs(i6) > this.f2770Q) {
                    this.f2769P = y3;
                    z3 = true;
                }
                if (z3) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            m2165p();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.f2764K = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f2768O = x4;
            this.f2766M = x4;
            int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f2769P = y4;
            this.f2767N = y4;
        } else if (actionMasked == 6) {
            m2163n(motionEvent);
        }
        return this.f2763J == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
        int i7 = AbstractC2131d.f5759a;
        Trace.beginSection("RV OnLayout");
        Log.e("RecyclerView", "No adapter attached; skipping layout");
        Trace.endSection();
        this.f2803t = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t == null) {
            m2155e(i3, i4);
            return;
        }
        if (abstractC0754t.mo1395y()) {
            View.MeasureSpec.getMode(i3);
            View.MeasureSpec.getMode(i4);
            this.f2797n.f1870b.m2155e(i3, i4);
        } else {
            if (this.f2802s) {
                this.f2797n.f1870b.m2155e(i3, i4);
                return;
            }
            C0722C c0722c = this.f2779c0;
            if (c0722c.f1765e) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            c0722c.getClass();
            this.f2804u++;
            this.f2797n.f1870b.m2155e(i3, i4);
            if (this.f2804u < 1) {
                this.f2804u = 1;
            }
            this.f2804u--;
            c0722c.f1763c = false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (this.f2755B > 0) {
            return false;
        }
        return super.onRequestFocusInDescendants(i3, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0721B)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0721B c0721b = (C0721B) parcelable;
        this.f2784g = c0721b;
        super.onRestoreInstanceState(c0721b.f511a);
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t == null || (parcelable2 = this.f2784g.f1760c) == null) {
            return;
        }
        abstractC0754t.mo1366B(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0721B c0721b = new C0721B(super.onSaveInstanceState());
        C0721B c0721b2 = this.f2784g;
        if (c0721b2 != null) {
            c0721b.f1760c = c0721b2.f1760c;
        } else {
            AbstractC0754t abstractC0754t = this.f2797n;
            if (abstractC0754t != null) {
                c0721b.f1760c = abstractC0754t.mo1367C();
            } else {
                c0721b.f1760c = null;
            }
        }
        return c0721b;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        if (i3 == i5 && i4 == i6) {
            return;
        }
        this.f2761H = null;
        this.f2759F = null;
        this.f2760G = null;
        this.f2758E = null;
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

    /* JADX INFO: renamed from: p */
    public final void m2165p() {
        VelocityTracker velocityTracker = this.f2765L;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        m2168s(0);
        EdgeEffect edgeEffect = this.f2758E;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f2758E.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f2759F;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f2759F.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f2760G;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f2760G.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f2761H;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f2761H.isFinished();
        }
        if (zIsFinished) {
            Field field = AbstractC0024B.f28a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX INFO: renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2166q(int r11, int r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m2166q(int, int, android.view.MotionEvent):void");
    }

    /* JADX INFO: renamed from: r */
    public final void m2167r(int i3, int i4) {
        int iRound;
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2805v) {
            return;
        }
        int i5 = !abstractC0754t.mo1375b() ? 0 : i3;
        int i6 = !this.f2797n.mo1376c() ? 0 : i4;
        if (i5 == 0 && i6 == 0) {
            return;
        }
        RunnableC0724E runnableC0724E = this.f2776W;
        runnableC0724E.getClass();
        int iAbs = Math.abs(i5);
        int iAbs2 = Math.abs(i6);
        boolean z3 = iAbs > iAbs2;
        int iSqrt = (int) Math.sqrt(0);
        int iSqrt2 = (int) Math.sqrt((i6 * i6) + (i5 * i5));
        RecyclerView recyclerView = runnableC0724E.f1772l;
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
        InterpolatorC0749o interpolatorC0749o = f2753p0;
        if (runnableC0724E.f1769i != interpolatorC0749o) {
            runnableC0724E.f1769i = interpolatorC0749o;
            runnableC0724E.f1768h = new OverScroller(recyclerView.getContext(), interpolatorC0749o);
        }
        recyclerView.setScrollState(2);
        runnableC0724E.f1767g = 0;
        runnableC0724E.f1766f = 0;
        runnableC0724E.f1768h.startScroll(0, 0, i5, i6, iMin);
        runnableC0724E.m1345a();
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z3) {
        m2151j(view);
        view.clearAnimation();
        m2151j(view);
        super.removeDetachedView(view, z3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        this.f2797n.getClass();
        if (this.f2755B <= 0 && view2 != null) {
            m2164o(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        return this.f2797n.m1371G(this, view, rect, z3, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        ArrayList arrayList = this.f2799p;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((C0741g) arrayList.get(i3)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f2804u != 0 || this.f2805v) {
            return;
        }
        super.requestLayout();
    }

    /* JADX INFO: renamed from: s */
    public final void m2168s(int i3) {
        getScrollingChildHelper().m213h(i3);
    }

    @Override // android.view.View
    public final void scrollBy(int i3, int i4) {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2805v) {
            return;
        }
        boolean zMo1375b = abstractC0754t.mo1375b();
        boolean zMo1376c = this.f2797n.mo1376c();
        if (zMo1375b || zMo1376c) {
            if (!zMo1375b) {
                i3 = 0;
            }
            if (!zMo1376c) {
                i4 = 0;
            }
            m2166q(i3, i4, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i3, int i4) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (this.f2755B <= 0) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f2807x |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(C0726G c0726g) {
        this.f2783f0 = c0726g;
        AbstractC0024B.m39a(this, c0726g);
    }

    public void setAdapter(AbstractC0750p abstractC0750p) {
        setLayoutFrozen(false);
        AbstractC0753s abstractC0753s = this.f2762I;
        if (abstractC0753s != null) {
            abstractC0753s.mo1352a();
        }
        AbstractC0754t abstractC0754t = this.f2797n;
        C0760z c0760z = this.f2782f;
        if (abstractC0754t != null) {
            abstractC0754t.m1369E();
            this.f2797n.m1370F(c0760z);
        }
        ((ArrayList) c0760z.f1882h).clear();
        ArrayList arrayList = (ArrayList) c0760z.f1883i;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            arrayList.get(size).getClass();
            throw new ClassCastException();
        }
        arrayList.clear();
        C0742h c0742h = ((RecyclerView) c0760z.f1885k).f2778b0;
        c0742h.getClass();
        c0742h.f1844c = 0;
        C0098d c0098d = this.f2786h;
        c0098d.m421N((ArrayList) c0098d.f124g);
        c0098d.m421N((ArrayList) c0098d.f126i);
        ((ArrayList) c0760z.f1882h).clear();
        ArrayList arrayList2 = (ArrayList) c0760z.f1883i;
        int size2 = arrayList2.size() - 1;
        if (size2 >= 0) {
            arrayList2.get(size2).getClass();
            throw new ClassCastException();
        }
        arrayList2.clear();
        RecyclerView recyclerView = (RecyclerView) c0760z.f1885k;
        C0742h c0742h2 = recyclerView.f2778b0;
        c0742h2.getClass();
        c0742h2.f1844c = 0;
        if (((C0759y) c0760z.f1884j) == null) {
            C0759y c0759y = new C0759y();
            c0759y.f1878a = new SparseArray();
            c0759y.f1879b = 0;
            c0760z.f1884j = c0759y;
        }
        C0759y c0759y2 = (C0759y) c0760z.f1884j;
        if (c0759y2.f1879b == 0) {
            SparseArray sparseArray = c0759y2.f1878a;
            if (sparseArray.size() > 0) {
                ((AbstractC0758x) sparseArray.valueAt(0)).getClass();
                throw null;
            }
        }
        this.f2779c0.f1762b = true;
        this.f2754A = this.f2754A;
        this.f2809z = true;
        int iM413C = this.f2788i.m413C();
        for (int i3 = 0; i3 < iM413C; i3++) {
            m2151j(this.f2788i.m412B(i3));
        }
        m2162m();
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
        C0742h c0742h3 = recyclerView.f2778b0;
        c0742h3.getClass();
        c0742h3.f1844c = 0;
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC0751q interfaceC0751q) {
        if (interfaceC0751q == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z3) {
        if (z3 != this.f2792k) {
            this.f2761H = null;
            this.f2759F = null;
            this.f2760G = null;
            this.f2758E = null;
        }
        this.f2792k = z3;
        super.setClipToPadding(z3);
        if (this.f2803t) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C0752r c0752r) {
        c0752r.getClass();
        this.f2757D = c0752r;
        this.f2761H = null;
        this.f2759F = null;
        this.f2760G = null;
        this.f2758E = null;
    }

    public void setHasFixedSize(boolean z3) {
        this.f2802s = z3;
    }

    public void setItemAnimator(AbstractC0753s abstractC0753s) {
        AbstractC0753s abstractC0753s2 = this.f2762I;
        if (abstractC0753s2 != null) {
            abstractC0753s2.mo1352a();
            this.f2762I.f1865a = null;
        }
        this.f2762I = abstractC0753s;
        if (abstractC0753s != null) {
            abstractC0753s.f1865a = this.f2781e0;
        }
    }

    public void setItemViewCacheSize(int i3) {
        C0760z c0760z = this.f2782f;
        c0760z.f1880f = i3;
        c0760z.m1399c();
    }

    public void setLayoutFrozen(boolean z3) {
        if (z3 != this.f2805v) {
            m2152b("Do not setLayoutFrozen in layout or scroll");
            if (!z3) {
                this.f2805v = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f2805v = true;
            this.f2806w = true;
            setScrollState(0);
            RunnableC0724E runnableC0724E = this.f2776W;
            runnableC0724E.f1772l.removeCallbacks(runnableC0724E);
            runnableC0724E.f1768h.abortAnimation();
        }
    }

    public void setLayoutManager(AbstractC0754t abstractC0754t) {
        C0087k c0087k;
        if (abstractC0754t == this.f2797n) {
            return;
        }
        setScrollState(0);
        RunnableC0724E runnableC0724E = this.f2776W;
        runnableC0724E.f1772l.removeCallbacks(runnableC0724E);
        runnableC0724E.f1768h.abortAnimation();
        AbstractC0754t abstractC0754t2 = this.f2797n;
        C0760z c0760z = this.f2782f;
        if (abstractC0754t2 != null) {
            AbstractC0753s abstractC0753s = this.f2762I;
            if (abstractC0753s != null) {
                abstractC0753s.mo1352a();
            }
            this.f2797n.m1369E();
            this.f2797n.m1370F(c0760z);
            ((ArrayList) c0760z.f1882h).clear();
            ArrayList arrayList = (ArrayList) c0760z.f1883i;
            int size = arrayList.size() - 1;
            if (size >= 0) {
                arrayList.get(size).getClass();
                throw new ClassCastException();
            }
            arrayList.clear();
            C0742h c0742h = ((RecyclerView) c0760z.f1885k).f2778b0;
            c0742h.getClass();
            c0742h.f1844c = 0;
            if (this.f2801r) {
                AbstractC0754t abstractC0754t3 = this.f2797n;
                abstractC0754t3.f1873e = false;
                abstractC0754t3.mo1396z(this);
            }
            this.f2797n.m1373I(null);
            this.f2797n = null;
        } else {
            ((ArrayList) c0760z.f1882h).clear();
            ArrayList arrayList2 = (ArrayList) c0760z.f1883i;
            int size2 = arrayList2.size() - 1;
            if (size2 >= 0) {
                arrayList2.get(size2).getClass();
                throw new ClassCastException();
            }
            arrayList2.clear();
            C0742h c0742h2 = ((RecyclerView) c0760z.f1885k).f2778b0;
            c0742h2.getClass();
            c0742h2.f1844c = 0;
        }
        C0098d c0098d = this.f2788i;
        ((C0736b) c0098d.f124g).m1350c();
        ArrayList arrayList3 = (ArrayList) c0098d.f126i;
        int size3 = arrayList3.size() - 1;
        while (true) {
            c0087k = (C0087k) c0098d.f125h;
            if (size3 < 0) {
                break;
            }
            m2151j((View) arrayList3.get(size3));
            arrayList3.remove(size3);
            size3--;
        }
        RecyclerView recyclerView = (RecyclerView) c0087k.f107g;
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            m2151j(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f2797n = abstractC0754t;
        if (abstractC0754t != null) {
            if (abstractC0754t.f1870b != null) {
                throw new IllegalArgumentException("LayoutManager " + abstractC0754t + " is already attached to a RecyclerView:" + abstractC0754t.f1870b.m2158h());
            }
            abstractC0754t.m1373I(this);
            if (this.f2801r) {
                this.f2797n.f1873e = true;
            }
        }
        c0760z.m1399c();
        requestLayout();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        C0056i scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f80d) {
            Field field = AbstractC0024B.f28a;
            AbstractC0066s.m251z(scrollingChildHelper.f79c);
        }
        scrollingChildHelper.f80d = z3;
    }

    public void setPreserveFocusAfterLayout(boolean z3) {
        this.f2775V = z3;
    }

    public void setRecycledViewPool(C0759y c0759y) {
        C0760z c0760z = this.f2782f;
        if (((C0759y) c0760z.f1884j) != null) {
            r1.f1879b--;
        }
        c0760z.f1884j = c0759y;
        if (c0759y != null) {
            ((RecyclerView) c0760z.f1885k).getAdapter();
        }
    }

    public void setScrollState(int i3) {
        if (i3 == this.f2763J) {
            return;
        }
        this.f2763J = i3;
        if (i3 != 2) {
            RunnableC0724E runnableC0724E = this.f2776W;
            runnableC0724E.f1772l.removeCallbacks(runnableC0724E);
            runnableC0724E.f1768h.abortAnimation();
        }
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t != null) {
            abstractC0754t.mo1368D(i3);
        }
        ArrayList arrayList = this.f2780d0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC0757w) this.f2780d0.get(size)).getClass();
            }
        }
    }

    public void setScrollingTouchSlop(int i3) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i3 != 0) {
            if (i3 == 1) {
                this.f2770Q = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i3 + "; using default value");
        }
        this.f2770Q = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(AbstractC0723D abstractC0723D) {
        this.f2782f.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i3) {
        return getScrollingChildHelper().m212g(i3, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().m213h(0);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC0754t abstractC0754t = this.f2797n;
        if (abstractC0754t != null) {
            return abstractC0754t.mo1386n(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m2158h());
    }

    public void setOnFlingListener(AbstractC0756v abstractC0756v) {
    }

    @Deprecated
    public void setOnScrollListener(AbstractC0757w abstractC0757w) {
    }

    public void setRecyclerListener(InterfaceC0720A interfaceC0720A) {
    }
}
