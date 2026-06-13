package androidx.appcompat.widget;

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
import java.lang.reflect.Field;
import java.util.ArrayList;
import kz.oigroup.sapar.R;
import p004B.AbstractC0024B;
import p009C0.C0098d;
import p009C0.RunnableC0097c;
import p096b0.C1021n;
import p110f.AbstractC1345a;
import p112g.AbstractC1362a;
import p120i.C1411d;
import p124j.MenuC1533j;
import p124j.MenuItemC1534k;
import p128k.AbstractC1700v0;
import p128k.C1646O;
import p128k.C1667f;
import p128k.C1673i;
import p128k.C1680l0;
import p128k.C1682m0;
import p128k.C1686o0;
import p128k.C1687p;
import p128k.C1688p0;
import p128k.C1689q;
import p128k.C1695t;
import p128k.InterfaceC1684n0;
import p128k.InterfaceC1701w;
import p128k.ViewOnClickListenerC1678k0;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* JADX INFO: renamed from: A */
    public int f2407A;

    /* JADX INFO: renamed from: B */
    public final int f2408B;

    /* JADX INFO: renamed from: C */
    public CharSequence f2409C;

    /* JADX INFO: renamed from: D */
    public CharSequence f2410D;

    /* JADX INFO: renamed from: E */
    public ColorStateList f2411E;

    /* JADX INFO: renamed from: F */
    public ColorStateList f2412F;

    /* JADX INFO: renamed from: G */
    public boolean f2413G;

    /* JADX INFO: renamed from: H */
    public boolean f2414H;

    /* JADX INFO: renamed from: I */
    public final ArrayList f2415I;

    /* JADX INFO: renamed from: J */
    public final ArrayList f2416J;

    /* JADX INFO: renamed from: K */
    public final int[] f2417K;

    /* JADX INFO: renamed from: L */
    public final C1021n f2418L;

    /* JADX INFO: renamed from: M */
    public C1688p0 f2419M;

    /* JADX INFO: renamed from: N */
    public C1680l0 f2420N;

    /* JADX INFO: renamed from: O */
    public boolean f2421O;

    /* JADX INFO: renamed from: P */
    public final RunnableC0097c f2422P;

    /* JADX INFO: renamed from: f */
    public ActionMenuView f2423f;

    /* JADX INFO: renamed from: g */
    public C1695t f2424g;

    /* JADX INFO: renamed from: h */
    public C1695t f2425h;

    /* JADX INFO: renamed from: i */
    public C1687p f2426i;

    /* JADX INFO: renamed from: j */
    public C1689q f2427j;

    /* JADX INFO: renamed from: k */
    public final Drawable f2428k;

    /* JADX INFO: renamed from: l */
    public final CharSequence f2429l;

    /* JADX INFO: renamed from: m */
    public C1687p f2430m;

    /* JADX INFO: renamed from: n */
    public View f2431n;

    /* JADX INFO: renamed from: o */
    public Context f2432o;

    /* JADX INFO: renamed from: p */
    public int f2433p;

    /* JADX INFO: renamed from: q */
    public int f2434q;

    /* JADX INFO: renamed from: r */
    public int f2435r;

    /* JADX INFO: renamed from: s */
    public final int f2436s;

    /* JADX INFO: renamed from: t */
    public final int f2437t;

    /* JADX INFO: renamed from: u */
    public int f2438u;

    /* JADX INFO: renamed from: v */
    public int f2439v;

    /* JADX INFO: renamed from: w */
    public int f2440w;

    /* JADX INFO: renamed from: x */
    public int f2441x;

    /* JADX INFO: renamed from: y */
    public C1646O f2442y;

    /* JADX INFO: renamed from: z */
    public int f2443z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f2408B = 8388627;
        this.f2415I = new ArrayList();
        this.f2416J = new ArrayList();
        this.f2417K = new int[2];
        this.f2418L = new C1021n(this);
        this.f2422P = new RunnableC0097c(13, this);
        C0098d c0098dM408I = C0098d.m408I(getContext(), attributeSet, AbstractC1345a.f3541t, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) c0098dM408I.f124g;
        this.f2434q = typedArray.getResourceId(28, 0);
        this.f2435r = typedArray.getResourceId(19, 0);
        this.f2408B = typedArray.getInteger(0, 8388627);
        this.f2436s = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f2441x = dimensionPixelOffset;
        this.f2440w = dimensionPixelOffset;
        this.f2439v = dimensionPixelOffset;
        this.f2438u = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f2438u = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f2439v = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f2440w = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f2441x = dimensionPixelOffset5;
        }
        this.f2437t = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        m1764d();
        C1646O c1646o = this.f2442y;
        c1646o.f4530h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c1646o.f4527e = dimensionPixelSize;
            c1646o.f4523a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c1646o.f4528f = dimensionPixelSize2;
            c1646o.f4524b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c1646o.m3550a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f2443z = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f2407A = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f2428k = c0098dM408I.m444v(4);
        this.f2429l = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f2432o = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableM444v = c0098dM408I.m444v(16);
        if (drawableM444v != null) {
            setNavigationIcon(drawableM444v);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableM444v2 = c0098dM408I.m444v(11);
        if (drawableM444v2 != null) {
            setLogo(drawableM444v2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(c0098dM408I.m443u(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(c0098dM408I.m443u(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        c0098dM408I.m420M();
    }

    /* JADX INFO: renamed from: g */
    public static C1682m0 m1757g() {
        C1682m0 c1682m0 = new C1682m0(-2, -2);
        c1682m0.f4623b = 0;
        c1682m0.f4622a = 8388627;
        return c1682m0;
    }

    private MenuInflater getMenuInflater() {
        return new C1411d(getContext());
    }

    /* JADX INFO: renamed from: h */
    public static C1682m0 m1758h(ViewGroup.LayoutParams layoutParams) {
        boolean z3 = layoutParams instanceof C1682m0;
        if (z3) {
            C1682m0 c1682m0 = (C1682m0) layoutParams;
            C1682m0 c1682m02 = new C1682m0(c1682m0);
            c1682m02.f4623b = 0;
            c1682m02.f4623b = c1682m0.f4623b;
            return c1682m02;
        }
        if (z3) {
            C1682m0 c1682m03 = new C1682m0((C1682m0) layoutParams);
            c1682m03.f4623b = 0;
            return c1682m03;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            C1682m0 c1682m04 = new C1682m0(layoutParams);
            c1682m04.f4623b = 0;
            return c1682m04;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        C1682m0 c1682m05 = new C1682m0(marginLayoutParams);
        c1682m05.f4623b = 0;
        ((ViewGroup.MarginLayoutParams) c1682m05).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) c1682m05).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) c1682m05).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) c1682m05).bottomMargin = marginLayoutParams.bottomMargin;
        return c1682m05;
    }

    /* JADX INFO: renamed from: k */
    public static int m1759k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    /* JADX INFO: renamed from: l */
    public static int m1760l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: a */
    public final void m1761a(ArrayList arrayList, int i3) {
        Field field = AbstractC0024B.f28a;
        boolean z3 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, getLayoutDirection());
        arrayList.clear();
        if (!z3) {
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                C1682m0 c1682m0 = (C1682m0) childAt.getLayoutParams();
                if (c1682m0.f4623b == 0 && m1774r(childAt) && m1767i(c1682m0.f4622a) == absoluteGravity) {
                    arrayList.add(childAt);
                }
            }
            return;
        }
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            View childAt2 = getChildAt(i5);
            C1682m0 c1682m02 = (C1682m0) childAt2.getLayoutParams();
            if (c1682m02.f4623b == 0 && m1774r(childAt2) && m1767i(c1682m02.f4622a) == absoluteGravity) {
                arrayList.add(childAt2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1762b(View view, boolean z3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C1682m0 c1682m0M1757g = layoutParams == null ? m1757g() : !checkLayoutParams(layoutParams) ? m1758h(layoutParams) : (C1682m0) layoutParams;
        c1682m0M1757g.f4623b = 1;
        if (!z3 || this.f2431n == null) {
            addView(view, c1682m0M1757g);
        } else {
            view.setLayoutParams(c1682m0M1757g);
            this.f2416J.add(view);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1763c() {
        if (this.f2430m == null) {
            C1687p c1687p = new C1687p(getContext());
            this.f2430m = c1687p;
            c1687p.setImageDrawable(this.f2428k);
            this.f2430m.setContentDescription(this.f2429l);
            C1682m0 c1682m0M1757g = m1757g();
            c1682m0M1757g.f4622a = (this.f2436s & 112) | 8388611;
            c1682m0M1757g.f4623b = 2;
            this.f2430m.setLayoutParams(c1682m0M1757g);
            this.f2430m.setOnClickListener(new ViewOnClickListenerC1678k0(this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C1682m0);
    }

    /* JADX INFO: renamed from: d */
    public final void m1764d() {
        if (this.f2442y == null) {
            C1646O c1646o = new C1646O();
            c1646o.f4523a = 0;
            c1646o.f4524b = 0;
            c1646o.f4525c = Integer.MIN_VALUE;
            c1646o.f4526d = Integer.MIN_VALUE;
            c1646o.f4527e = 0;
            c1646o.f4528f = 0;
            c1646o.f4529g = false;
            c1646o.f4530h = false;
            this.f2442y = c1646o;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1765e() {
        if (this.f2423f == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f2423f = actionMenuView;
            actionMenuView.setPopupTheme(this.f2433p);
            this.f2423f.setOnMenuItemClickListener(this.f2418L);
            this.f2423f.getClass();
            C1682m0 c1682m0M1757g = m1757g();
            c1682m0M1757g.f4622a = (this.f2436s & 112) | 8388613;
            this.f2423f.setLayoutParams(c1682m0M1757g);
            m1762b(this.f2423f, false);
        }
        ActionMenuView actionMenuView2 = this.f2423f;
        if (actionMenuView2.f2306u == null) {
            MenuC1533j menuC1533j = (MenuC1533j) actionMenuView2.getMenu();
            if (this.f2420N == null) {
                this.f2420N = new C1680l0(this);
            }
            this.f2423f.setExpandedActionViewsExclusive(true);
            menuC1533j.m3264b(this.f2420N, this.f2432o);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1766f() {
        if (this.f2426i == null) {
            this.f2426i = new C1687p(getContext());
            C1682m0 c1682m0M1757g = m1757g();
            c1682m0M1757g.f4622a = (this.f2436s & 112) | 8388611;
            this.f2426i.setLayoutParams(c1682m0M1757g);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m1757g();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m1758h(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C1687p c1687p = this.f2430m;
        if (c1687p != null) {
            return c1687p.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C1687p c1687p = this.f2430m;
        if (c1687p != null) {
            return c1687p.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C1646O c1646o = this.f2442y;
        if (c1646o != null) {
            return c1646o.f4529g ? c1646o.f4523a : c1646o.f4524b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i3 = this.f2407A;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C1646O c1646o = this.f2442y;
        if (c1646o != null) {
            return c1646o.f4523a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C1646O c1646o = this.f2442y;
        if (c1646o != null) {
            return c1646o.f4524b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C1646O c1646o = this.f2442y;
        if (c1646o != null) {
            return c1646o.f4529g ? c1646o.f4524b : c1646o.f4523a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i3 = this.f2443z;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC1533j menuC1533j;
        ActionMenuView actionMenuView = this.f2423f;
        return (actionMenuView == null || (menuC1533j = actionMenuView.f2306u) == null || !menuC1533j.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f2407A, 0));
    }

    public int getCurrentContentInsetLeft() {
        Field field = AbstractC0024B.f28a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        Field field = AbstractC0024B.f28a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f2443z, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C1689q c1689q = this.f2427j;
        if (c1689q != null) {
            return c1689q.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C1689q c1689q = this.f2427j;
        if (c1689q != null) {
            return c1689q.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m1765e();
        return this.f2423f.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        C1687p c1687p = this.f2426i;
        if (c1687p != null) {
            return c1687p.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C1687p c1687p = this.f2426i;
        if (c1687p != null) {
            return c1687p.getDrawable();
        }
        return null;
    }

    public C1673i getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        m1765e();
        return this.f2423f.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f2432o;
    }

    public int getPopupTheme() {
        return this.f2433p;
    }

    public CharSequence getSubtitle() {
        return this.f2410D;
    }

    public final TextView getSubtitleTextView() {
        return this.f2425h;
    }

    public CharSequence getTitle() {
        return this.f2409C;
    }

    public int getTitleMarginBottom() {
        return this.f2441x;
    }

    public int getTitleMarginEnd() {
        return this.f2439v;
    }

    public int getTitleMarginStart() {
        return this.f2438u;
    }

    public int getTitleMarginTop() {
        return this.f2440w;
    }

    public final TextView getTitleTextView() {
        return this.f2424g;
    }

    public InterfaceC1701w getWrapper() {
        Drawable drawable;
        if (this.f2419M == null) {
            C1688p0 c1688p0 = new C1688p0();
            c1688p0.f4648l = 0;
            c1688p0.f4637a = this;
            c1688p0.f4644h = getTitle();
            c1688p0.f4645i = getSubtitle();
            c1688p0.f4643g = c1688p0.f4644h != null;
            c1688p0.f4642f = getNavigationIcon();
            C0098d c0098dM408I = C0098d.m408I(getContext(), null, AbstractC1345a.f3522a, R.attr.actionBarStyle);
            c1688p0.f4649m = c0098dM408I.m444v(15);
            TypedArray typedArray = (TypedArray) c0098dM408I.f124g;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                c1688p0.f4643g = true;
                c1688p0.f4644h = text;
                if ((c1688p0.f4638b & 8) != 0) {
                    c1688p0.f4637a.setTitle(text);
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                c1688p0.f4645i = text2;
                if ((c1688p0.f4638b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableM444v = c0098dM408I.m444v(20);
            if (drawableM444v != null) {
                c1688p0.f4641e = drawableM444v;
                c1688p0.m3582c();
            }
            Drawable drawableM444v2 = c0098dM408I.m444v(17);
            if (drawableM444v2 != null) {
                c1688p0.f4640d = drawableM444v2;
                c1688p0.m3582c();
            }
            if (c1688p0.f4642f == null && (drawable = c1688p0.f4649m) != null) {
                c1688p0.f4642f = drawable;
                int i3 = c1688p0.f4638b & 4;
                Toolbar toolbar = c1688p0.f4637a;
                if (i3 != 0) {
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            c1688p0.m3580a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = c1688p0.f4639c;
                if (view != null && (c1688p0.f4638b & 16) != 0) {
                    removeView(view);
                }
                c1688p0.f4639c = viewInflate;
                if (viewInflate != null && (c1688p0.f4638b & 16) != 0) {
                    addView(viewInflate);
                }
                c1688p0.m3580a(c1688p0.f4638b | 16);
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
                m1764d();
                this.f2442y.m3550a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f2434q = resourceId2;
                C1695t c1695t = this.f2424g;
                if (c1695t != null) {
                    c1695t.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f2435r = resourceId3;
                C1695t c1695t2 = this.f2425h;
                if (c1695t2 != null) {
                    c1695t2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            c0098dM408I.m420M();
            if (R.string.abc_action_bar_up_description != c1688p0.f4648l) {
                c1688p0.f4648l = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i4 = c1688p0.f4648l;
                    c1688p0.f4646j = i4 != 0 ? getContext().getString(i4) : null;
                    c1688p0.m3581b();
                }
            }
            c1688p0.f4646j = getNavigationContentDescription();
            setNavigationOnClickListener(new ViewOnClickListenerC1678k0(c1688p0));
            this.f2419M = c1688p0;
        }
        return this.f2419M;
    }

    /* JADX INFO: renamed from: i */
    public final int m1767i(int i3) {
        Field field = AbstractC0024B.f28a;
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
        return (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) ? absoluteGravity : layoutDirection == 1 ? 5 : 3;
    }

    /* JADX INFO: renamed from: j */
    public final int m1768j(View view, int i3) {
        C1682m0 c1682m0 = (C1682m0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i3 > 0 ? (measuredHeight - i3) / 2 : 0;
        int i5 = c1682m0.f4622a & 112;
        if (i5 != 16 && i5 != 48 && i5 != 80) {
            i5 = this.f2408B & 112;
        }
        if (i5 == 48) {
            return getPaddingTop() - i4;
        }
        if (i5 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c1682m0).bottomMargin) - i4;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i6 = ((ViewGroup.MarginLayoutParams) c1682m0).topMargin;
        if (iMax < i6) {
            iMax = i6;
        } else {
            int i7 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i8 = ((ViewGroup.MarginLayoutParams) c1682m0).bottomMargin;
            if (i7 < i8) {
                iMax = Math.max(0, iMax - (i8 - i7));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m1769m(View view) {
        return view.getParent() == this || this.f2416J.contains(view);
    }

    /* JADX INFO: renamed from: n */
    public final int m1770n(View view, int i3, int i4, int[] iArr) {
        C1682m0 c1682m0 = (C1682m0) view.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) c1682m0).leftMargin - iArr[0];
        int iMax = Math.max(0, i5) + i3;
        iArr[0] = Math.max(0, -i5);
        int iM1768j = m1768j(view, i4);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM1768j, iMax + measuredWidth, view.getMeasuredHeight() + iM1768j);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) c1682m0).rightMargin + iMax;
    }

    /* JADX INFO: renamed from: o */
    public final int m1771o(View view, int i3, int i4, int[] iArr) {
        C1682m0 c1682m0 = (C1682m0) view.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) c1682m0).rightMargin - iArr[1];
        int iMax = i3 - Math.max(0, i5);
        iArr[1] = Math.max(0, -i5);
        int iM1768j = m1768j(view, i4);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM1768j, iMax, view.getMeasuredHeight() + iM1768j);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c1682m0).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f2422P);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2414H = false;
        }
        if (!this.f2414H) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f2414H = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2414H = false;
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
        int iM1759k;
        int iMax;
        int iCombineMeasuredStates;
        int iM1759k2;
        int iM1760l;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zM3608a = AbstractC1700v0.m3608a(this);
        int i5 = !zM3608a ? 1 : 0;
        int i6 = 0;
        if (m1774r(this.f2426i)) {
            m1773q(this.f2426i, i3, 0, i4, this.f2437t);
            iM1759k = m1759k(this.f2426i) + this.f2426i.getMeasuredWidth();
            iMax = Math.max(0, m1760l(this.f2426i) + this.f2426i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f2426i.getMeasuredState());
        } else {
            iM1759k = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m1774r(this.f2430m)) {
            m1773q(this.f2430m, i3, 0, i4, this.f2437t);
            iM1759k = m1759k(this.f2430m) + this.f2430m.getMeasuredWidth();
            iMax = Math.max(iMax, m1760l(this.f2430m) + this.f2430m.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2430m.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iM1759k);
        int iMax4 = Math.max(0, currentContentInsetStart - iM1759k);
        int[] iArr = this.f2417K;
        iArr[zM3608a ? 1 : 0] = iMax4;
        if (m1774r(this.f2423f)) {
            m1773q(this.f2423f, i3, iMax3, i4, this.f2437t);
            iM1759k2 = m1759k(this.f2423f) + this.f2423f.getMeasuredWidth();
            iMax = Math.max(iMax, m1760l(this.f2423f) + this.f2423f.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2423f.getMeasuredState());
        } else {
            iM1759k2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iM1759k2);
        iArr[i5] = Math.max(0, currentContentInsetEnd - iM1759k2);
        if (m1774r(this.f2431n)) {
            iMax5 += m1772p(this.f2431n, i3, iMax5, i4, 0, iArr);
            iMax = Math.max(iMax, m1760l(this.f2431n) + this.f2431n.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2431n.getMeasuredState());
        }
        if (m1774r(this.f2427j)) {
            iMax5 += m1772p(this.f2427j, i3, iMax5, i4, 0, iArr);
            iMax = Math.max(iMax, m1760l(this.f2427j) + this.f2427j.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2427j.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (((C1682m0) childAt.getLayoutParams()).f4623b == 0 && m1774r(childAt)) {
                iMax5 += m1772p(childAt, i3, iMax5, i4, 0, iArr);
                iMax = Math.max(iMax, m1760l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i8 = this.f2440w + this.f2441x;
        int i9 = this.f2438u + this.f2439v;
        if (m1774r(this.f2424g)) {
            m1772p(this.f2424g, i3, iMax5 + i9, i4, i8, iArr);
            int iM1759k3 = m1759k(this.f2424g) + this.f2424g.getMeasuredWidth();
            iM1760l = m1760l(this.f2424g) + this.f2424g.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f2424g.getMeasuredState());
            iMax2 = iM1759k3;
        } else {
            iM1760l = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (m1774r(this.f2425h)) {
            iMax2 = Math.max(iMax2, m1772p(this.f2425h, i3, iMax5 + i9, i4, iM1760l + i8, iArr));
            iM1760l += m1760l(this.f2425h) + this.f2425h.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f2425h.getMeasuredState());
        }
        int iMax6 = Math.max(iMax, iM1760l);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax6;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + iMax5 + iMax2, getSuggestedMinimumWidth()), i3, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i4, iCombineMeasuredStates2 << 16);
        if (!this.f2421O) {
            i6 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i10 = 0; i10 < childCount2; i10++) {
            View childAt2 = getChildAt(i10);
            if (m1774r(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i6 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i6);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof C1686o0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1686o0 c1686o0 = (C1686o0) parcelable;
        super.onRestoreInstanceState(c1686o0.f511a);
        ActionMenuView actionMenuView = this.f2423f;
        MenuC1533j menuC1533j = actionMenuView != null ? actionMenuView.f2306u : null;
        int i3 = c1686o0.f4633c;
        if (i3 != 0 && this.f2420N != null && menuC1533j != null && (menuItemFindItem = menuC1533j.findItem(i3)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (c1686o0.f4634d) {
            RunnableC0097c runnableC0097c = this.f2422P;
            removeCallbacks(runnableC0097c);
            post(runnableC0097c);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        m1764d();
        C1646O c1646o = this.f2442y;
        boolean z3 = i3 == 1;
        if (z3 == c1646o.f4529g) {
            return;
        }
        c1646o.f4529g = z3;
        if (!c1646o.f4530h) {
            c1646o.f4523a = c1646o.f4527e;
            c1646o.f4524b = c1646o.f4528f;
            return;
        }
        if (z3) {
            int i4 = c1646o.f4526d;
            if (i4 == Integer.MIN_VALUE) {
                i4 = c1646o.f4527e;
            }
            c1646o.f4523a = i4;
            int i5 = c1646o.f4525c;
            if (i5 == Integer.MIN_VALUE) {
                i5 = c1646o.f4528f;
            }
            c1646o.f4524b = i5;
            return;
        }
        int i6 = c1646o.f4525c;
        if (i6 == Integer.MIN_VALUE) {
            i6 = c1646o.f4527e;
        }
        c1646o.f4523a = i6;
        int i7 = c1646o.f4526d;
        if (i7 == Integer.MIN_VALUE) {
            i7 = c1646o.f4528f;
        }
        c1646o.f4524b = i7;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C1673i c1673i;
        C1667f c1667f;
        MenuItemC1534k menuItemC1534k;
        C1686o0 c1686o0 = new C1686o0(super.onSaveInstanceState());
        C1680l0 c1680l0 = this.f2420N;
        if (c1680l0 != null && (menuItemC1534k = c1680l0.f4617g) != null) {
            c1686o0.f4633c = menuItemC1534k.f4342a;
        }
        ActionMenuView actionMenuView = this.f2423f;
        c1686o0.f4634d = (actionMenuView == null || (c1673i = actionMenuView.f2309x) == null || (c1667f = c1673i.f4603w) == null || !c1667f.m3295b()) ? false : true;
        return c1686o0;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2413G = false;
        }
        if (!this.f2413G) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f2413G = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2413G = false;
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final int m1772p(View view, int i3, int i4, int i5, int i6, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i7 = marginLayoutParams.leftMargin - iArr[0];
        int i8 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i8) + Math.max(0, i7);
        iArr[0] = Math.max(0, -i7);
        iArr[1] = Math.max(0, -i8);
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + iMax + i4, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i5, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i6, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* JADX INFO: renamed from: q */
    public final void m1773q(View view, int i3, int i4, int i5, int i6) {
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

    /* JADX INFO: renamed from: r */
    public final boolean m1774r(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setCollapseContentDescription(int i3) {
        setCollapseContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setCollapseIcon(int i3) {
        setCollapseIcon(AbstractC1362a.m3041a(getContext(), i3));
    }

    public void setCollapsible(boolean z3) {
        this.f2421O = z3;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f2407A) {
            this.f2407A = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f2443z) {
            this.f2443z = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i3) {
        setLogo(AbstractC1362a.m3041a(getContext(), i3));
    }

    public void setLogoDescription(int i3) {
        setLogoDescription(getContext().getText(i3));
    }

    public void setNavigationContentDescription(int i3) {
        setNavigationContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setNavigationIcon(int i3) {
        setNavigationIcon(AbstractC1362a.m3041a(getContext(), i3));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m1766f();
        this.f2426i.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        m1765e();
        this.f2423f.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i3) {
        if (this.f2433p != i3) {
            this.f2433p = i3;
            if (i3 == 0) {
                this.f2432o = getContext();
            } else {
                this.f2432o = new ContextThemeWrapper(getContext(), i3);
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
        this.f2441x = i3;
        requestLayout();
    }

    public void setTitleMarginEnd(int i3) {
        this.f2439v = i3;
        requestLayout();
    }

    public void setTitleMarginStart(int i3) {
        this.f2438u = i3;
        requestLayout();
    }

    public void setTitleMarginTop(int i3) {
        this.f2440w = i3;
        requestLayout();
    }

    public void setTitleTextColor(int i3) {
        setTitleTextColor(ColorStateList.valueOf(i3));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C1682m0 c1682m0 = new C1682m0(context, attributeSet);
        c1682m0.f4622a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1345a.f3523b);
        c1682m0.f4622a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        c1682m0.f4623b = 0;
        return c1682m0;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1763c();
        }
        C1687p c1687p = this.f2430m;
        if (c1687p != null) {
            c1687p.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m1763c();
            this.f2430m.setImageDrawable(drawable);
        } else {
            C1687p c1687p = this.f2430m;
            if (c1687p != null) {
                c1687p.setImageDrawable(this.f2428k);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f2427j == null) {
                this.f2427j = new C1689q(getContext(), 0);
            }
            if (!m1769m(this.f2427j)) {
                m1762b(this.f2427j, true);
            }
        } else {
            C1689q c1689q = this.f2427j;
            if (c1689q != null && m1769m(c1689q)) {
                removeView(this.f2427j);
                this.f2416J.remove(this.f2427j);
            }
        }
        C1689q c1689q2 = this.f2427j;
        if (c1689q2 != null) {
            c1689q2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f2427j == null) {
            this.f2427j = new C1689q(getContext(), 0);
        }
        C1689q c1689q = this.f2427j;
        if (c1689q != null) {
            c1689q.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1766f();
        }
        C1687p c1687p = this.f2426i;
        if (c1687p != null) {
            c1687p.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m1766f();
            if (!m1769m(this.f2426i)) {
                m1762b(this.f2426i, true);
            }
        } else {
            C1687p c1687p = this.f2426i;
            if (c1687p != null && m1769m(c1687p)) {
                removeView(this.f2426i);
                this.f2416J.remove(this.f2426i);
            }
        }
        C1687p c1687p2 = this.f2426i;
        if (c1687p2 != null) {
            c1687p2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C1695t c1695t = this.f2425h;
            if (c1695t != null && m1769m(c1695t)) {
                removeView(this.f2425h);
                this.f2416J.remove(this.f2425h);
            }
        } else {
            if (this.f2425h == null) {
                Context context = getContext();
                C1695t c1695t2 = new C1695t(context, null);
                this.f2425h = c1695t2;
                c1695t2.setSingleLine();
                this.f2425h.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f2435r;
                if (i3 != 0) {
                    this.f2425h.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.f2412F;
                if (colorStateList != null) {
                    this.f2425h.setTextColor(colorStateList);
                }
            }
            if (!m1769m(this.f2425h)) {
                m1762b(this.f2425h, true);
            }
        }
        C1695t c1695t3 = this.f2425h;
        if (c1695t3 != null) {
            c1695t3.setText(charSequence);
        }
        this.f2410D = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f2412F = colorStateList;
        C1695t c1695t = this.f2425h;
        if (c1695t != null) {
            c1695t.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C1695t c1695t = this.f2424g;
            if (c1695t != null && m1769m(c1695t)) {
                removeView(this.f2424g);
                this.f2416J.remove(this.f2424g);
            }
        } else {
            if (this.f2424g == null) {
                Context context = getContext();
                C1695t c1695t2 = new C1695t(context, null);
                this.f2424g = c1695t2;
                c1695t2.setSingleLine();
                this.f2424g.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f2434q;
                if (i3 != 0) {
                    this.f2424g.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.f2411E;
                if (colorStateList != null) {
                    this.f2424g.setTextColor(colorStateList);
                }
            }
            if (!m1769m(this.f2424g)) {
                m1762b(this.f2424g, true);
            }
        }
        C1695t c1695t3 = this.f2424g;
        if (c1695t3 != null) {
            c1695t3.setText(charSequence);
        }
        this.f2409C = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f2411E = colorStateList;
        C1695t c1695t = this.f2424g;
        if (c1695t != null) {
            c1695t.setTextColor(colorStateList);
        }
    }

    public void setOnMenuItemClickListener(InterfaceC1684n0 interfaceC1684n0) {
    }
}
