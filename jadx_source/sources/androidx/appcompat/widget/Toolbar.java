package androidx.appcompat.widget;

import B.B;
import C0.d;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import b0.n;
import f.AbstractC0318a;
import g.AbstractC0319a;
import j.MenuC0410j;
import j.MenuItemC0411k;
import java.lang.reflect.Field;
import java.util.ArrayList;
import k.C0461f;
import k.C0464i;
import k.C0471p;
import k.C0472q;
import k.C0474t;
import k.InterfaceC0477w;
import k.O;
import k.k0;
import k.l0;
import k.m0;
import k.n0;
import k.o0;
import k.p0;
import k.v0;
import kz.oigroup.sapar.R;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f2294A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f2295B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public CharSequence f2296C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public CharSequence f2297D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public ColorStateList f2298E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public ColorStateList f2299F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f2300G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f2301H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final ArrayList f2302I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final ArrayList f2303J;
    public final int[] K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final n f2304L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p0 f2305M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public l0 f2306N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f2307O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final C0.c f2308P;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionMenuView f2309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0474t f2310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0474t f2311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0471p f2312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0472q f2313j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Drawable f2314k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CharSequence f2315l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0471p f2316m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f2317n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Context f2318o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2319p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2320q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2321r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f2322s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f2323t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2324u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2325v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2326x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public O f2327y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2328z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f2295B = 8388627;
        this.f2302I = new ArrayList();
        this.f2303J = new ArrayList();
        this.K = new int[2];
        this.f2304L = new n(this);
        this.f2308P = new C0.c(13, this);
        d dVarI = d.I(getContext(), attributeSet, AbstractC0318a.f3390t, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) dVarI.f115g;
        this.f2320q = typedArray.getResourceId(28, 0);
        this.f2321r = typedArray.getResourceId(19, 0);
        this.f2295B = typedArray.getInteger(0, 8388627);
        this.f2322s = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f2326x = dimensionPixelOffset;
        this.w = dimensionPixelOffset;
        this.f2325v = dimensionPixelOffset;
        this.f2324u = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f2324u = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f2325v = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.w = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f2326x = dimensionPixelOffset5;
        }
        this.f2323t = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        O o3 = this.f2327y;
        o3.f4329h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            o3.e = dimensionPixelSize;
            o3.f4323a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            o3.f4327f = dimensionPixelSize2;
            o3.f4324b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            o3.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f2328z = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f2294A = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f2314k = dVarI.v(4);
        this.f2315l = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f2318o = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableV = dVarI.v(16);
        if (drawableV != null) {
            setNavigationIcon(drawableV);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableV2 = dVarI.v(11);
        if (drawableV2 != null) {
            setLogo(drawableV2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(dVarI.u(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(dVarI.u(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        dVarI.M();
    }

    public static m0 g() {
        m0 m0Var = new m0(-2, -2);
        m0Var.f4416b = 0;
        m0Var.f4415a = 8388627;
        return m0Var;
    }

    private MenuInflater getMenuInflater() {
        return new i.d(getContext());
    }

    public static m0 h(ViewGroup.LayoutParams layoutParams) {
        boolean z3 = layoutParams instanceof m0;
        if (z3) {
            m0 m0Var = (m0) layoutParams;
            m0 m0Var2 = new m0(m0Var);
            m0Var2.f4416b = 0;
            m0Var2.f4416b = m0Var.f4416b;
            return m0Var2;
        }
        if (z3) {
            m0 m0Var3 = new m0((m0) layoutParams);
            m0Var3.f4416b = 0;
            return m0Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            m0 m0Var4 = new m0(layoutParams);
            m0Var4.f4416b = 0;
            return m0Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        m0 m0Var5 = new m0(marginLayoutParams);
        m0Var5.f4416b = 0;
        ((ViewGroup.MarginLayoutParams) m0Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) m0Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) m0Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) m0Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return m0Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i3) {
        Field field = B.f28a;
        boolean z3 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, getLayoutDirection());
        arrayList.clear();
        if (!z3) {
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                m0 m0Var = (m0) childAt.getLayoutParams();
                if (m0Var.f4416b == 0 && r(childAt) && i(m0Var.f4415a) == absoluteGravity) {
                    arrayList.add(childAt);
                }
            }
            return;
        }
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            View childAt2 = getChildAt(i5);
            m0 m0Var2 = (m0) childAt2.getLayoutParams();
            if (m0Var2.f4416b == 0 && r(childAt2) && i(m0Var2.f4415a) == absoluteGravity) {
                arrayList.add(childAt2);
            }
        }
    }

    public final void b(View view, boolean z3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        m0 m0VarG = layoutParams == null ? g() : !checkLayoutParams(layoutParams) ? h(layoutParams) : (m0) layoutParams;
        m0VarG.f4416b = 1;
        if (!z3 || this.f2317n == null) {
            addView(view, m0VarG);
        } else {
            view.setLayoutParams(m0VarG);
            this.f2303J.add(view);
        }
    }

    public final void c() {
        if (this.f2316m == null) {
            C0471p c0471p = new C0471p(getContext());
            this.f2316m = c0471p;
            c0471p.setImageDrawable(this.f2314k);
            this.f2316m.setContentDescription(this.f2315l);
            m0 m0VarG = g();
            m0VarG.f4415a = (this.f2322s & 112) | 8388611;
            m0VarG.f4416b = 2;
            this.f2316m.setLayoutParams(m0VarG);
            this.f2316m.setOnClickListener(new k0(this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof m0);
    }

    public final void d() {
        if (this.f2327y == null) {
            O o3 = new O();
            o3.f4323a = 0;
            o3.f4324b = 0;
            o3.f4325c = Integer.MIN_VALUE;
            o3.f4326d = Integer.MIN_VALUE;
            o3.e = 0;
            o3.f4327f = 0;
            o3.f4328g = false;
            o3.f4329h = false;
            this.f2327y = o3;
        }
    }

    public final void e() {
        if (this.f2309f == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f2309f = actionMenuView;
            actionMenuView.setPopupTheme(this.f2319p);
            this.f2309f.setOnMenuItemClickListener(this.f2304L);
            this.f2309f.getClass();
            m0 m0VarG = g();
            m0VarG.f4415a = (this.f2322s & 112) | 8388613;
            this.f2309f.setLayoutParams(m0VarG);
            b(this.f2309f, false);
        }
        ActionMenuView actionMenuView2 = this.f2309f;
        if (actionMenuView2.f2200u == null) {
            MenuC0410j menuC0410j = (MenuC0410j) actionMenuView2.getMenu();
            if (this.f2306N == null) {
                this.f2306N = new l0(this);
            }
            this.f2309f.setExpandedActionViewsExclusive(true);
            menuC0410j.b(this.f2306N, this.f2318o);
        }
    }

    public final void f() {
        if (this.f2312i == null) {
            this.f2312i = new C0471p(getContext());
            m0 m0VarG = g();
            m0VarG.f4415a = (this.f2322s & 112) | 8388611;
            this.f2312i.setLayoutParams(m0VarG);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C0471p c0471p = this.f2316m;
        if (c0471p != null) {
            return c0471p.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C0471p c0471p = this.f2316m;
        if (c0471p != null) {
            return c0471p.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        O o3 = this.f2327y;
        if (o3 != null) {
            return o3.f4328g ? o3.f4323a : o3.f4324b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i3 = this.f2294A;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        O o3 = this.f2327y;
        if (o3 != null) {
            return o3.f4323a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        O o3 = this.f2327y;
        if (o3 != null) {
            return o3.f4324b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        O o3 = this.f2327y;
        if (o3 != null) {
            return o3.f4328g ? o3.f4324b : o3.f4323a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i3 = this.f2328z;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC0410j menuC0410j;
        ActionMenuView actionMenuView = this.f2309f;
        return (actionMenuView == null || (menuC0410j = actionMenuView.f2200u) == null || !menuC0410j.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f2294A, 0));
    }

    public int getCurrentContentInsetLeft() {
        Field field = B.f28a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        Field field = B.f28a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f2328z, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C0472q c0472q = this.f2313j;
        if (c0472q != null) {
            return c0472q.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C0472q c0472q = this.f2313j;
        if (c0472q != null) {
            return c0472q.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f2309f.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        C0471p c0471p = this.f2312i;
        if (c0471p != null) {
            return c0471p.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C0471p c0471p = this.f2312i;
        if (c0471p != null) {
            return c0471p.getDrawable();
        }
        return null;
    }

    public C0464i getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f2309f.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f2318o;
    }

    public int getPopupTheme() {
        return this.f2319p;
    }

    public CharSequence getSubtitle() {
        return this.f2297D;
    }

    public final TextView getSubtitleTextView() {
        return this.f2311h;
    }

    public CharSequence getTitle() {
        return this.f2296C;
    }

    public int getTitleMarginBottom() {
        return this.f2326x;
    }

    public int getTitleMarginEnd() {
        return this.f2325v;
    }

    public int getTitleMarginStart() {
        return this.f2324u;
    }

    public int getTitleMarginTop() {
        return this.w;
    }

    public final TextView getTitleTextView() {
        return this.f2310g;
    }

    public InterfaceC0477w getWrapper() {
        Drawable drawable;
        if (this.f2305M == null) {
            p0 p0Var = new p0();
            p0Var.f4439l = 0;
            p0Var.f4429a = this;
            p0Var.f4435h = getTitle();
            p0Var.f4436i = getSubtitle();
            p0Var.f4434g = p0Var.f4435h != null;
            p0Var.f4433f = getNavigationIcon();
            d dVarI = d.I(getContext(), null, AbstractC0318a.f3372a, R.attr.actionBarStyle);
            p0Var.f4440m = dVarI.v(15);
            TypedArray typedArray = (TypedArray) dVarI.f115g;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                p0Var.f4434g = true;
                p0Var.f4435h = text;
                if ((p0Var.f4430b & 8) != 0) {
                    p0Var.f4429a.setTitle(text);
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                p0Var.f4436i = text2;
                if ((p0Var.f4430b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableV = dVarI.v(20);
            if (drawableV != null) {
                p0Var.e = drawableV;
                p0Var.c();
            }
            Drawable drawableV2 = dVarI.v(17);
            if (drawableV2 != null) {
                p0Var.f4432d = drawableV2;
                p0Var.c();
            }
            if (p0Var.f4433f == null && (drawable = p0Var.f4440m) != null) {
                p0Var.f4433f = drawable;
                int i3 = p0Var.f4430b & 4;
                Toolbar toolbar = p0Var.f4429a;
                if (i3 != 0) {
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            p0Var.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = p0Var.f4431c;
                if (view != null && (p0Var.f4430b & 16) != 0) {
                    removeView(view);
                }
                p0Var.f4431c = viewInflate;
                if (viewInflate != null && (p0Var.f4430b & 16) != 0) {
                    addView(viewInflate);
                }
                p0Var.a(p0Var.f4430b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.f2327y.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f2320q = resourceId2;
                C0474t c0474t = this.f2310g;
                if (c0474t != null) {
                    c0474t.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f2321r = resourceId3;
                C0474t c0474t2 = this.f2311h;
                if (c0474t2 != null) {
                    c0474t2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            dVarI.M();
            if (R.string.abc_action_bar_up_description != p0Var.f4439l) {
                p0Var.f4439l = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i4 = p0Var.f4439l;
                    p0Var.f4437j = i4 != 0 ? getContext().getString(i4) : null;
                    p0Var.b();
                }
            }
            p0Var.f4437j = getNavigationContentDescription();
            setNavigationOnClickListener(new k0(p0Var));
            this.f2305M = p0Var;
        }
        return this.f2305M;
    }

    public final int i(int i3) {
        Field field = B.f28a;
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
        return (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) ? absoluteGravity : layoutDirection == 1 ? 5 : 3;
    }

    public final int j(View view, int i3) {
        m0 m0Var = (m0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i3 > 0 ? (measuredHeight - i3) / 2 : 0;
        int i5 = m0Var.f4415a & 112;
        if (i5 != 16 && i5 != 48 && i5 != 80) {
            i5 = this.f2295B & 112;
        }
        if (i5 == 48) {
            return getPaddingTop() - i4;
        }
        if (i5 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) m0Var).bottomMargin) - i4;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i6 = ((ViewGroup.MarginLayoutParams) m0Var).topMargin;
        if (iMax < i6) {
            iMax = i6;
        } else {
            int i7 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i8 = ((ViewGroup.MarginLayoutParams) m0Var).bottomMargin;
            if (i7 < i8) {
                iMax = Math.max(0, iMax - (i8 - i7));
            }
        }
        return paddingTop + iMax;
    }

    public final boolean m(View view) {
        return view.getParent() == this || this.f2303J.contains(view);
    }

    public final int n(View view, int i3, int i4, int[] iArr) {
        m0 m0Var = (m0) view.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) m0Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i5) + i3;
        iArr[0] = Math.max(0, -i5);
        int iJ = j(view, i4);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) m0Var).rightMargin + iMax;
    }

    public final int o(View view, int i3, int i4, int[] iArr) {
        m0 m0Var = (m0) view.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) m0Var).rightMargin - iArr[1];
        int iMax = i3 - Math.max(0, i5);
        iArr[1] = Math.max(0, -i5);
        int iJ = j(view, i4);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) m0Var).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f2308P);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2301H = false;
        }
        if (!this.f2301H) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f2301H = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2301H = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x029b A[LOOP:0: B:106:0x0299->B:107:0x029b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b8 A[LOOP:1: B:109:0x02b6->B:110:0x02b8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d6 A[LOOP:2: B:112:0x02d4->B:113:0x02d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0325 A[LOOP:3: B:121:0x0323->B:122:0x0325, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0222  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zA = v0.a(this);
        int i5 = !zA ? 1 : 0;
        int i6 = 0;
        if (r(this.f2312i)) {
            q(this.f2312i, i3, 0, i4, this.f2323t);
            iK = k(this.f2312i) + this.f2312i.getMeasuredWidth();
            iMax = Math.max(0, l(this.f2312i) + this.f2312i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f2312i.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (r(this.f2316m)) {
            q(this.f2316m, i3, 0, i4, this.f2323t);
            iK = k(this.f2316m) + this.f2316m.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f2316m) + this.f2316m.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2316m.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        int[] iArr = this.K;
        iArr[zA ? 1 : 0] = iMax4;
        if (r(this.f2309f)) {
            q(this.f2309f, i3, iMax3, i4, this.f2323t);
            iK2 = k(this.f2309f) + this.f2309f.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f2309f) + this.f2309f.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2309f.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[i5] = Math.max(0, currentContentInsetEnd - iK2);
        if (r(this.f2317n)) {
            iMax5 += p(this.f2317n, i3, iMax5, i4, 0, iArr);
            iMax = Math.max(iMax, l(this.f2317n) + this.f2317n.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2317n.getMeasuredState());
        }
        if (r(this.f2313j)) {
            iMax5 += p(this.f2313j, i3, iMax5, i4, 0, iArr);
            iMax = Math.max(iMax, l(this.f2313j) + this.f2313j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2313j.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (((m0) childAt.getLayoutParams()).f4416b == 0 && r(childAt)) {
                iMax5 += p(childAt, i3, iMax5, i4, 0, iArr);
                iMax = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i8 = this.w + this.f2326x;
        int i9 = this.f2324u + this.f2325v;
        if (r(this.f2310g)) {
            p(this.f2310g, i3, iMax5 + i9, i4, i8, iArr);
            int iK3 = k(this.f2310g) + this.f2310g.getMeasuredWidth();
            iL = l(this.f2310g) + this.f2310g.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f2310g.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (r(this.f2311h)) {
            iMax2 = Math.max(iMax2, p(this.f2311h, i3, iMax5 + i9, i4, iL + i8, iArr));
            iL += l(this.f2311h) + this.f2311h.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f2311h.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i3, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i4, iCombineMeasuredStates2 << 16);
        if (!this.f2307O) {
            i6 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i10 = 0; i10 < childCount2; i10++) {
            View childAt2 = getChildAt(i10);
            if (r(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i6 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i6);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof o0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        o0 o0Var = (o0) parcelable;
        super.onRestoreInstanceState(o0Var.f479a);
        ActionMenuView actionMenuView = this.f2309f;
        MenuC0410j menuC0410j = actionMenuView != null ? actionMenuView.f2200u : null;
        int i3 = o0Var.f4425c;
        if (i3 != 0 && this.f2306N != null && menuC0410j != null && (menuItemFindItem = menuC0410j.findItem(i3)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (o0Var.f4426d) {
            C0.c cVar = this.f2308P;
            removeCallbacks(cVar);
            post(cVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        d();
        O o3 = this.f2327y;
        boolean z3 = i3 == 1;
        if (z3 == o3.f4328g) {
            return;
        }
        o3.f4328g = z3;
        if (!o3.f4329h) {
            o3.f4323a = o3.e;
            o3.f4324b = o3.f4327f;
            return;
        }
        if (z3) {
            int i4 = o3.f4326d;
            if (i4 == Integer.MIN_VALUE) {
                i4 = o3.e;
            }
            o3.f4323a = i4;
            int i5 = o3.f4325c;
            if (i5 == Integer.MIN_VALUE) {
                i5 = o3.f4327f;
            }
            o3.f4324b = i5;
            return;
        }
        int i6 = o3.f4325c;
        if (i6 == Integer.MIN_VALUE) {
            i6 = o3.e;
        }
        o3.f4323a = i6;
        int i7 = o3.f4326d;
        if (i7 == Integer.MIN_VALUE) {
            i7 = o3.f4327f;
        }
        o3.f4324b = i7;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0464i c0464i;
        C0461f c0461f;
        MenuItemC0411k menuItemC0411k;
        o0 o0Var = new o0(super.onSaveInstanceState());
        l0 l0Var = this.f2306N;
        if (l0Var != null && (menuItemC0411k = l0Var.f4410g) != null) {
            o0Var.f4425c = menuItemC0411k.f4150a;
        }
        ActionMenuView actionMenuView = this.f2309f;
        o0Var.f4426d = (actionMenuView == null || (c0464i = actionMenuView.f2202x) == null || (c0461f = c0464i.w) == null || !c0461f.b()) ? false : true;
        return o0Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2300G = false;
        }
        if (!this.f2300G) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f2300G = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2300G = false;
        }
        return true;
    }

    public final int p(View view, int i3, int i4, int i5, int i6, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i7 = marginLayoutParams.leftMargin - iArr[0];
        int i8 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i8) + Math.max(0, i7);
        iArr[0] = Math.max(0, -i7);
        iArr[1] = Math.max(0, -i8);
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + iMax + i4, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i5, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i6, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void q(View view, int i3, int i4, int i5, int i6) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i4, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i5, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i6 >= 0) {
            if (mode != 0) {
                i6 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i6);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setCollapseContentDescription(int i3) {
        setCollapseContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setCollapseIcon(int i3) {
        setCollapseIcon(AbstractC0319a.a(getContext(), i3));
    }

    public void setCollapsible(boolean z3) {
        this.f2307O = z3;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f2294A) {
            this.f2294A = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f2328z) {
            this.f2328z = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i3) {
        setLogo(AbstractC0319a.a(getContext(), i3));
    }

    public void setLogoDescription(int i3) {
        setLogoDescription(getContext().getText(i3));
    }

    public void setNavigationContentDescription(int i3) {
        setNavigationContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setNavigationIcon(int i3) {
        setNavigationIcon(AbstractC0319a.a(getContext(), i3));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.f2312i.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f2309f.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i3) {
        if (this.f2319p != i3) {
            this.f2319p = i3;
            if (i3 == 0) {
                this.f2318o = getContext();
            } else {
                this.f2318o = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    public void setSubtitle(int i3) {
        setSubtitle(getContext().getText(i3));
    }

    public void setSubtitleTextColor(int i3) {
        setSubtitleTextColor(ColorStateList.valueOf(i3));
    }

    public void setTitle(int i3) {
        setTitle(getContext().getText(i3));
    }

    public void setTitleMarginBottom(int i3) {
        this.f2326x = i3;
        requestLayout();
    }

    public void setTitleMarginEnd(int i3) {
        this.f2325v = i3;
        requestLayout();
    }

    public void setTitleMarginStart(int i3) {
        this.f2324u = i3;
        requestLayout();
    }

    public void setTitleMarginTop(int i3) {
        this.w = i3;
        requestLayout();
    }

    public void setTitleTextColor(int i3) {
        setTitleTextColor(ColorStateList.valueOf(i3));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        m0 m0Var = new m0(context, attributeSet);
        m0Var.f4415a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0318a.f3373b);
        m0Var.f4415a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        m0Var.f4416b = 0;
        return m0Var;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C0471p c0471p = this.f2316m;
        if (c0471p != null) {
            c0471p.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f2316m.setImageDrawable(drawable);
        } else {
            C0471p c0471p = this.f2316m;
            if (c0471p != null) {
                c0471p.setImageDrawable(this.f2314k);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f2313j == null) {
                this.f2313j = new C0472q(getContext(), 0);
            }
            if (!m(this.f2313j)) {
                b(this.f2313j, true);
            }
        } else {
            C0472q c0472q = this.f2313j;
            if (c0472q != null && m(c0472q)) {
                removeView(this.f2313j);
                this.f2303J.remove(this.f2313j);
            }
        }
        C0472q c0472q2 = this.f2313j;
        if (c0472q2 != null) {
            c0472q2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f2313j == null) {
            this.f2313j = new C0472q(getContext(), 0);
        }
        C0472q c0472q = this.f2313j;
        if (c0472q != null) {
            c0472q.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        C0471p c0471p = this.f2312i;
        if (c0471p != null) {
            c0471p.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!m(this.f2312i)) {
                b(this.f2312i, true);
            }
        } else {
            C0471p c0471p = this.f2312i;
            if (c0471p != null && m(c0471p)) {
                removeView(this.f2312i);
                this.f2303J.remove(this.f2312i);
            }
        }
        C0471p c0471p2 = this.f2312i;
        if (c0471p2 != null) {
            c0471p2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C0474t c0474t = this.f2311h;
            if (c0474t != null && m(c0474t)) {
                removeView(this.f2311h);
                this.f2303J.remove(this.f2311h);
            }
        } else {
            if (this.f2311h == null) {
                Context context = getContext();
                C0474t c0474t2 = new C0474t(context, null);
                this.f2311h = c0474t2;
                c0474t2.setSingleLine();
                this.f2311h.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f2321r;
                if (i3 != 0) {
                    this.f2311h.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.f2299F;
                if (colorStateList != null) {
                    this.f2311h.setTextColor(colorStateList);
                }
            }
            if (!m(this.f2311h)) {
                b(this.f2311h, true);
            }
        }
        C0474t c0474t3 = this.f2311h;
        if (c0474t3 != null) {
            c0474t3.setText(charSequence);
        }
        this.f2297D = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f2299F = colorStateList;
        C0474t c0474t = this.f2311h;
        if (c0474t != null) {
            c0474t.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C0474t c0474t = this.f2310g;
            if (c0474t != null && m(c0474t)) {
                removeView(this.f2310g);
                this.f2303J.remove(this.f2310g);
            }
        } else {
            if (this.f2310g == null) {
                Context context = getContext();
                C0474t c0474t2 = new C0474t(context, null);
                this.f2310g = c0474t2;
                c0474t2.setSingleLine();
                this.f2310g.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f2320q;
                if (i3 != 0) {
                    this.f2310g.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.f2298E;
                if (colorStateList != null) {
                    this.f2310g.setTextColor(colorStateList);
                }
            }
            if (!m(this.f2310g)) {
                b(this.f2310g, true);
            }
        }
        C0474t c0474t3 = this.f2310g;
        if (c0474t3 != null) {
            c0474t3.setText(charSequence);
        }
        this.f2296C = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f2298E = colorStateList;
        C0474t c0474t = this.f2310g;
        if (c0474t != null) {
            c0474t.setTextColor(colorStateList);
        }
    }

    public void setOnMenuItemClickListener(n0 n0Var) {
    }
}
