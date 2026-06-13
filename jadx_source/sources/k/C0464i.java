package k;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import j.AbstractC0412l;
import j.InterfaceC0415o;
import j.InterfaceC0416p;
import j.InterfaceC0417q;
import j.MenuC0410j;
import j.MenuItemC0411k;
import j.SubMenuC0420t;
import java.util.ArrayList;
import kz.oigroup.sapar.R;

/* JADX INFO: renamed from: k.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0464i implements InterfaceC0416p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f4381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Context f4382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MenuC0410j f4383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LayoutInflater f4384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InterfaceC0415o f4385j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ActionMenuView f4387l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0463h f4388m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f4389n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4390o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4391p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4392q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4393r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4394s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4395t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4396u;
    public C0461f w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C0461f f4398x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0.j f4399y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C0462g f4400z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4386k = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final SparseBooleanArray f4397v = new SparseBooleanArray();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final b0.n f4380A = new b0.n(this);

    public C0464i(Context context) {
        this.f4381f = context;
        this.f4384i = LayoutInflater.from(context);
    }

    @Override // j.InterfaceC0416p
    public final void a(MenuC0410j menuC0410j, boolean z3) {
        g();
        C0461f c0461f = this.f4398x;
        if (c0461f != null && c0461f.b()) {
            c0461f.f4183i.dismiss();
        }
        InterfaceC0415o interfaceC0415o = this.f4385j;
        if (interfaceC0415o != null) {
            interfaceC0415o.a(menuC0410j, z3);
        }
    }

    @Override // j.InterfaceC0416p
    public final void b(Context context, MenuC0410j menuC0410j) {
        this.f4382g = context;
        LayoutInflater.from(context);
        this.f4383h = menuC0410j;
        Resources resources = context.getResources();
        if (!this.f4392q) {
            this.f4391p = true;
        }
        int i3 = 2;
        this.f4393r = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i4 = configuration.screenWidthDp;
        int i5 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i4 > 600 || ((i4 > 960 && i5 > 720) || (i4 > 720 && i5 > 960))) {
            i3 = 5;
        } else if (i4 >= 500 || ((i4 > 640 && i5 > 480) || (i4 > 480 && i5 > 640))) {
            i3 = 4;
        } else if (i4 >= 360) {
            i3 = 3;
        }
        this.f4395t = i3;
        int measuredWidth = this.f4393r;
        if (this.f4391p) {
            if (this.f4388m == null) {
                C0463h c0463h = new C0463h(this, this.f4381f);
                this.f4388m = c0463h;
                if (this.f4390o) {
                    c0463h.setImageDrawable(this.f4389n);
                    this.f4389n = null;
                    this.f4390o = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f4388m.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f4388m.getMeasuredWidth();
        } else {
            this.f4388m = null;
        }
        this.f4394s = measuredWidth;
        float f2 = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View c(MenuItemC0411k menuItemC0411k, View view, ActionMenuView actionMenuView) {
        View view2 = menuItemC0411k.f4173z;
        if (view2 == null) {
            view2 = null;
        }
        if (view2 == null || menuItemC0411k.c()) {
            InterfaceC0417q interfaceC0417q = view instanceof InterfaceC0417q ? (InterfaceC0417q) view : (InterfaceC0417q) this.f4384i.inflate(this.f4386k, (ViewGroup) actionMenuView, false);
            interfaceC0417q.c(menuItemC0411k);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) interfaceC0417q;
            actionMenuItemView.setItemInvoker(this.f4387l);
            if (this.f4400z == null) {
                this.f4400z = new C0462g(this);
            }
            actionMenuItemView.setPopupCallback(this.f4400z);
            view2 = (View) interfaceC0417q;
        }
        view2.setVisibility(menuItemC0411k.f4149B ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        actionMenuView.getClass();
        if (!(layoutParams instanceof C0466k)) {
            view2.setLayoutParams(ActionMenuView.i(layoutParams));
        }
        return view2;
    }

    @Override // j.InterfaceC0416p
    public final boolean d() {
        int size;
        ArrayList arrayListK;
        int i3;
        boolean z3;
        MenuC0410j menuC0410j = this.f4383h;
        if (menuC0410j != null) {
            arrayListK = menuC0410j.k();
            size = arrayListK.size();
        } else {
            size = 0;
            arrayListK = null;
        }
        int i4 = this.f4395t;
        int i5 = this.f4394s;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ActionMenuView actionMenuView = this.f4387l;
        int i6 = 0;
        boolean z4 = false;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i3 = 2;
            z3 = true;
            if (i6 >= size) {
                break;
            }
            MenuItemC0411k menuItemC0411k = (MenuItemC0411k) arrayListK.get(i6);
            int i9 = menuItemC0411k.f4172y;
            if ((i9 & 2) == 2) {
                i7++;
            } else if ((i9 & 1) == 1) {
                i8++;
            } else {
                z4 = true;
            }
            if (this.f4396u && menuItemC0411k.f4149B) {
                i4 = 0;
            }
            i6++;
        }
        if (this.f4391p && (z4 || i8 + i7 > i4)) {
            i4--;
        }
        int i10 = i4 - i7;
        SparseBooleanArray sparseBooleanArray = this.f4397v;
        sparseBooleanArray.clear();
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            MenuItemC0411k menuItemC0411k2 = (MenuItemC0411k) arrayListK.get(i11);
            int i13 = menuItemC0411k2.f4172y;
            boolean z5 = (i13 & 2) == i3 ? z3 : false;
            int i14 = menuItemC0411k2.f4151b;
            if (z5) {
                View viewC = c(menuItemC0411k2, null, actionMenuView);
                viewC.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewC.getMeasuredWidth();
                i5 -= measuredWidth;
                if (i12 == 0) {
                    i12 = measuredWidth;
                }
                if (i14 != 0) {
                    sparseBooleanArray.put(i14, z3);
                }
                menuItemC0411k2.f(z3);
            } else if ((i13 & 1) == z3) {
                boolean z6 = sparseBooleanArray.get(i14);
                boolean z7 = ((i10 > 0 || z6) && i5 > 0) ? z3 : false;
                if (z7) {
                    View viewC2 = c(menuItemC0411k2, null, actionMenuView);
                    viewC2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewC2.getMeasuredWidth();
                    i5 -= measuredWidth2;
                    if (i12 == 0) {
                        i12 = measuredWidth2;
                    }
                    z7 &= i5 + i12 > 0;
                }
                if (z7 && i14 != 0) {
                    sparseBooleanArray.put(i14, true);
                } else if (z6) {
                    sparseBooleanArray.put(i14, false);
                    for (int i15 = 0; i15 < i11; i15++) {
                        MenuItemC0411k menuItemC0411k3 = (MenuItemC0411k) arrayListK.get(i15);
                        if (menuItemC0411k3.f4151b == i14) {
                            if (menuItemC0411k3.d()) {
                                i10++;
                            }
                            menuItemC0411k3.f(false);
                        }
                    }
                }
                if (z7) {
                    i10--;
                }
                menuItemC0411k2.f(z7);
            } else {
                menuItemC0411k2.f(false);
                i11++;
                i3 = 2;
                z3 = true;
            }
            i11++;
            i3 = 2;
            z3 = true;
        }
        return z3;
    }

    @Override // j.InterfaceC0416p
    public final boolean e(MenuItemC0411k menuItemC0411k) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j.InterfaceC0416p
    public final void f() {
        int i3;
        ActionMenuView actionMenuView = this.f4387l;
        ArrayList arrayList = null;
        boolean z3 = false;
        if (actionMenuView != null) {
            MenuC0410j menuC0410j = this.f4383h;
            if (menuC0410j != null) {
                menuC0410j.i();
                ArrayList arrayListK = this.f4383h.k();
                int size = arrayListK.size();
                i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    MenuItemC0411k menuItemC0411k = (MenuItemC0411k) arrayListK.get(i4);
                    if (menuItemC0411k.d()) {
                        View childAt = actionMenuView.getChildAt(i3);
                        MenuItemC0411k itemData = childAt instanceof InterfaceC0417q ? ((InterfaceC0417q) childAt).getItemData() : null;
                        View viewC = c(menuItemC0411k, childAt, actionMenuView);
                        if (menuItemC0411k != itemData) {
                            viewC.setPressed(false);
                            viewC.jumpDrawablesToCurrentState();
                        }
                        if (viewC != childAt) {
                            ViewGroup viewGroup = (ViewGroup) viewC.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(viewC);
                            }
                            this.f4387l.addView(viewC, i3);
                        }
                        i3++;
                    }
                }
            } else {
                i3 = 0;
            }
            while (i3 < actionMenuView.getChildCount()) {
                if (actionMenuView.getChildAt(i3) == this.f4388m) {
                    i3++;
                } else {
                    actionMenuView.removeViewAt(i3);
                }
            }
        }
        this.f4387l.requestLayout();
        MenuC0410j menuC0410j2 = this.f4383h;
        if (menuC0410j2 != null) {
            menuC0410j2.i();
            ArrayList arrayList2 = menuC0410j2.f4136i;
            int size2 = arrayList2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                ((MenuItemC0411k) arrayList2.get(i5)).getClass();
            }
        }
        MenuC0410j menuC0410j3 = this.f4383h;
        if (menuC0410j3 != null) {
            menuC0410j3.i();
            arrayList = menuC0410j3.f4137j;
        }
        if (this.f4391p && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z3 = !((MenuItemC0411k) arrayList.get(0)).f4149B;
            } else if (size3 > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if (this.f4388m == null) {
                this.f4388m = new C0463h(this, this.f4381f);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f4388m.getParent();
            if (viewGroup2 != this.f4387l) {
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.f4388m);
                }
                ActionMenuView actionMenuView2 = this.f4387l;
                C0463h c0463h = this.f4388m;
                actionMenuView2.getClass();
                C0466k c0466kH = ActionMenuView.h();
                c0466kH.f4402c = true;
                actionMenuView2.addView(c0463h, c0466kH);
            }
        } else {
            C0463h c0463h2 = this.f4388m;
            if (c0463h2 != null) {
                ViewParent parent = c0463h2.getParent();
                ActionMenuView actionMenuView3 = this.f4387l;
                if (parent == actionMenuView3) {
                    actionMenuView3.removeView(this.f4388m);
                }
            }
        }
        this.f4387l.setOverflowReserved(this.f4391p);
    }

    public final boolean g() {
        ActionMenuView actionMenuView;
        C0.j jVar = this.f4399y;
        if (jVar != null && (actionMenuView = this.f4387l) != null) {
            actionMenuView.removeCallbacks(jVar);
            this.f4399y = null;
            return true;
        }
        C0461f c0461f = this.w;
        if (c0461f == null) {
            return false;
        }
        if (c0461f.b()) {
            c0461f.f4183i.dismiss();
        }
        return true;
    }

    public final boolean h() {
        MenuC0410j menuC0410j;
        if (!this.f4391p) {
            return false;
        }
        C0461f c0461f = this.w;
        if ((c0461f != null && c0461f.b()) || (menuC0410j = this.f4383h) == null || this.f4387l == null || this.f4399y != null) {
            return false;
        }
        menuC0410j.i();
        if (menuC0410j.f4137j.isEmpty()) {
            return false;
        }
        C0.j jVar = new C0.j(this, new C0461f(this, this.f4382g, this.f4383h, this.f4388m), 10, false);
        this.f4399y = jVar;
        this.f4387l.post(jVar);
        InterfaceC0415o interfaceC0415o = this.f4385j;
        if (interfaceC0415o == null) {
            return true;
        }
        interfaceC0415o.e(null);
        return true;
    }

    @Override // j.InterfaceC0416p
    public final boolean i(MenuItemC0411k menuItemC0411k) {
        return false;
    }

    @Override // j.InterfaceC0416p
    public final void j(InterfaceC0415o interfaceC0415o) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j.InterfaceC0416p
    public final boolean k(SubMenuC0420t subMenuC0420t) {
        boolean z3;
        if (!subMenuC0420t.hasVisibleItems()) {
            return false;
        }
        SubMenuC0420t subMenuC0420t2 = subMenuC0420t;
        while (true) {
            MenuC0410j menuC0410j = subMenuC0420t2.f4204v;
            if (menuC0410j == this.f4383h) {
                break;
            }
            subMenuC0420t2 = (SubMenuC0420t) menuC0410j;
        }
        ActionMenuView actionMenuView = this.f4387l;
        View view = null;
        view = null;
        if (actionMenuView != null) {
            int childCount = actionMenuView.getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                View childAt = actionMenuView.getChildAt(i3);
                if ((childAt instanceof InterfaceC0417q) && ((InterfaceC0417q) childAt).getItemData() == subMenuC0420t2.w) {
                    view = childAt;
                    break;
                }
                i3++;
            }
        }
        if (view == null) {
            return false;
        }
        subMenuC0420t.w.getClass();
        int size = subMenuC0420t.f4133f.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                z3 = false;
                break;
            }
            MenuItem item = subMenuC0420t.getItem(i4);
            if (item.isVisible() && item.getIcon() != null) {
                z3 = true;
                break;
            }
            i4++;
        }
        C0461f c0461f = new C0461f(this, this.f4382g, subMenuC0420t, view);
        this.f4398x = c0461f;
        c0461f.f4181g = z3;
        AbstractC0412l abstractC0412l = c0461f.f4183i;
        if (abstractC0412l != null) {
            abstractC0412l.o(z3);
        }
        C0461f c0461f2 = this.f4398x;
        if (!c0461f2.b()) {
            if (c0461f2.e == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            c0461f2.d(0, 0, false, false);
        }
        InterfaceC0415o interfaceC0415o = this.f4385j;
        if (interfaceC0415o != null) {
            interfaceC0415o.e(subMenuC0420t);
        }
        return true;
    }
}
