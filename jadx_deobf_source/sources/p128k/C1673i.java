package p128k;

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
import java.util.ArrayList;
import kz.oigroup.sapar.R;
import p009C0.RunnableC0104j;
import p096b0.C1021n;
import p124j.AbstractC1535l;
import p124j.InterfaceC1538o;
import p124j.InterfaceC1539p;
import p124j.InterfaceC1540q;
import p124j.MenuC1533j;
import p124j.MenuItemC1534k;
import p124j.SubMenuC1543t;

/* JADX INFO: renamed from: k.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1673i implements InterfaceC1539p {

    /* JADX INFO: renamed from: f */
    public final Context f4586f;

    /* JADX INFO: renamed from: g */
    public Context f4587g;

    /* JADX INFO: renamed from: h */
    public MenuC1533j f4588h;

    /* JADX INFO: renamed from: i */
    public final LayoutInflater f4589i;

    /* JADX INFO: renamed from: j */
    public InterfaceC1538o f4590j;

    /* JADX INFO: renamed from: l */
    public ActionMenuView f4592l;

    /* JADX INFO: renamed from: m */
    public C1671h f4593m;

    /* JADX INFO: renamed from: n */
    public Drawable f4594n;

    /* JADX INFO: renamed from: o */
    public boolean f4595o;

    /* JADX INFO: renamed from: p */
    public boolean f4596p;

    /* JADX INFO: renamed from: q */
    public boolean f4597q;

    /* JADX INFO: renamed from: r */
    public int f4598r;

    /* JADX INFO: renamed from: s */
    public int f4599s;

    /* JADX INFO: renamed from: t */
    public int f4600t;

    /* JADX INFO: renamed from: u */
    public boolean f4601u;

    /* JADX INFO: renamed from: w */
    public C1667f f4603w;

    /* JADX INFO: renamed from: x */
    public C1667f f4604x;

    /* JADX INFO: renamed from: y */
    public RunnableC0104j f4605y;

    /* JADX INFO: renamed from: z */
    public C1669g f4606z;

    /* JADX INFO: renamed from: k */
    public final int f4591k = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: v */
    public final SparseBooleanArray f4602v = new SparseBooleanArray();

    /* JADX INFO: renamed from: A */
    public final C1021n f4585A = new C1021n(this);

    public C1673i(Context context) {
        this.f4586f = context;
        this.f4589i = LayoutInflater.from(context);
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: a */
    public final void mo3244a(MenuC1533j menuC1533j, boolean z3) {
        m3568g();
        C1667f c1667f = this.f4604x;
        if (c1667f != null && c1667f.m3295b()) {
            c1667f.f4378i.dismiss();
        }
        InterfaceC1538o interfaceC1538o = this.f4590j;
        if (interfaceC1538o != null) {
            interfaceC1538o.mo2200a(menuC1533j, z3);
        }
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: b */
    public final void mo3291b(Context context, MenuC1533j menuC1533j) {
        this.f4587g = context;
        LayoutInflater.from(context);
        this.f4588h = menuC1533j;
        Resources resources = context.getResources();
        if (!this.f4597q) {
            this.f4596p = true;
        }
        int i3 = 2;
        this.f4598r = context.getResources().getDisplayMetrics().widthPixels / 2;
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
        this.f4600t = i3;
        int measuredWidth = this.f4598r;
        if (this.f4596p) {
            if (this.f4593m == null) {
                C1671h c1671h = new C1671h(this, this.f4586f);
                this.f4593m = c1671h;
                if (this.f4595o) {
                    c1671h.setImageDrawable(this.f4594n);
                    this.f4594n = null;
                    this.f4595o = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f4593m.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f4593m.getMeasuredWidth();
        } else {
            this.f4593m = null;
        }
        this.f4599s = measuredWidth;
        float f2 = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final View m3567c(MenuItemC1534k menuItemC1534k, View view, ActionMenuView actionMenuView) {
        View view2 = menuItemC1534k.f4367z;
        if (view2 == null) {
            view2 = null;
        }
        if (view2 == null || menuItemC1534k.m3284c()) {
            InterfaceC1540q interfaceC1540q = view instanceof InterfaceC1540q ? (InterfaceC1540q) view : (InterfaceC1540q) this.f4589i.inflate(this.f4591k, (ViewGroup) actionMenuView, false);
            interfaceC1540q.mo1721c(menuItemC1534k);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) interfaceC1540q;
            actionMenuItemView.setItemInvoker(this.f4592l);
            if (this.f4606z == null) {
                this.f4606z = new C1669g(this);
            }
            actionMenuItemView.setPopupCallback(this.f4606z);
            view2 = (View) interfaceC1540q;
        }
        view2.setVisibility(menuItemC1534k.f4341B ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        actionMenuView.getClass();
        if (!(layoutParams instanceof C1677k)) {
            view2.setLayoutParams(ActionMenuView.m1733i(layoutParams));
        }
        return view2;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: d */
    public final boolean mo3246d() {
        int size;
        ArrayList arrayListM3273k;
        int i3;
        boolean z3;
        MenuC1533j menuC1533j = this.f4588h;
        if (menuC1533j != null) {
            arrayListM3273k = menuC1533j.m3273k();
            size = arrayListM3273k.size();
        } else {
            size = 0;
            arrayListM3273k = null;
        }
        int i4 = this.f4600t;
        int i5 = this.f4599s;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ActionMenuView actionMenuView = this.f4592l;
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
            MenuItemC1534k menuItemC1534k = (MenuItemC1534k) arrayListM3273k.get(i6);
            int i9 = menuItemC1534k.f4366y;
            if ((i9 & 2) == 2) {
                i7++;
            } else if ((i9 & 1) == 1) {
                i8++;
            } else {
                z4 = true;
            }
            if (this.f4601u && menuItemC1534k.f4341B) {
                i4 = 0;
            }
            i6++;
        }
        if (this.f4596p && (z4 || i8 + i7 > i4)) {
            i4--;
        }
        int i10 = i4 - i7;
        SparseBooleanArray sparseBooleanArray = this.f4602v;
        sparseBooleanArray.clear();
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            MenuItemC1534k menuItemC1534k2 = (MenuItemC1534k) arrayListM3273k.get(i11);
            int i13 = menuItemC1534k2.f4366y;
            boolean z5 = (i13 & 2) == i3 ? z3 : false;
            int i14 = menuItemC1534k2.f4343b;
            if (z5) {
                View viewM3567c = m3567c(menuItemC1534k2, null, actionMenuView);
                viewM3567c.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewM3567c.getMeasuredWidth();
                i5 -= measuredWidth;
                if (i12 == 0) {
                    i12 = measuredWidth;
                }
                if (i14 != 0) {
                    sparseBooleanArray.put(i14, z3);
                }
                menuItemC1534k2.m3287f(z3);
            } else if ((i13 & 1) == z3) {
                boolean z6 = sparseBooleanArray.get(i14);
                boolean z7 = ((i10 > 0 || z6) && i5 > 0) ? z3 : false;
                if (z7) {
                    View viewM3567c2 = m3567c(menuItemC1534k2, null, actionMenuView);
                    viewM3567c2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewM3567c2.getMeasuredWidth();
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
                        MenuItemC1534k menuItemC1534k3 = (MenuItemC1534k) arrayListM3273k.get(i15);
                        if (menuItemC1534k3.f4343b == i14) {
                            if (menuItemC1534k3.m3285d()) {
                                i10++;
                            }
                            menuItemC1534k3.m3287f(false);
                        }
                    }
                }
                if (z7) {
                    i10--;
                }
                menuItemC1534k2.m3287f(z7);
            } else {
                menuItemC1534k2.m3287f(false);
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

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: e */
    public final boolean mo3292e(MenuItemC1534k menuItemC1534k) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: f */
    public final void mo3247f() {
        int i3;
        ActionMenuView actionMenuView = this.f4592l;
        ArrayList arrayList = null;
        boolean z3 = false;
        if (actionMenuView != null) {
            MenuC1533j menuC1533j = this.f4588h;
            if (menuC1533j != null) {
                menuC1533j.m3271i();
                ArrayList arrayListM3273k = this.f4588h.m3273k();
                int size = arrayListM3273k.size();
                i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    MenuItemC1534k menuItemC1534k = (MenuItemC1534k) arrayListM3273k.get(i4);
                    if (menuItemC1534k.m3285d()) {
                        View childAt = actionMenuView.getChildAt(i3);
                        MenuItemC1534k itemData = childAt instanceof InterfaceC1540q ? ((InterfaceC1540q) childAt).getItemData() : null;
                        View viewM3567c = m3567c(menuItemC1534k, childAt, actionMenuView);
                        if (menuItemC1534k != itemData) {
                            viewM3567c.setPressed(false);
                            viewM3567c.jumpDrawablesToCurrentState();
                        }
                        if (viewM3567c != childAt) {
                            ViewGroup viewGroup = (ViewGroup) viewM3567c.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(viewM3567c);
                            }
                            this.f4592l.addView(viewM3567c, i3);
                        }
                        i3++;
                    }
                }
            } else {
                i3 = 0;
            }
            while (i3 < actionMenuView.getChildCount()) {
                if (actionMenuView.getChildAt(i3) == this.f4593m) {
                    i3++;
                } else {
                    actionMenuView.removeViewAt(i3);
                }
            }
        }
        this.f4592l.requestLayout();
        MenuC1533j menuC1533j2 = this.f4588h;
        if (menuC1533j2 != null) {
            menuC1533j2.m3271i();
            ArrayList arrayList2 = menuC1533j2.f4328i;
            int size2 = arrayList2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                ((MenuItemC1534k) arrayList2.get(i5)).getClass();
            }
        }
        MenuC1533j menuC1533j3 = this.f4588h;
        if (menuC1533j3 != null) {
            menuC1533j3.m3271i();
            arrayList = menuC1533j3.f4329j;
        }
        if (this.f4596p && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z3 = !((MenuItemC1534k) arrayList.get(0)).f4341B;
            } else if (size3 > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if (this.f4593m == null) {
                this.f4593m = new C1671h(this, this.f4586f);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f4593m.getParent();
            if (viewGroup2 != this.f4592l) {
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.f4593m);
                }
                ActionMenuView actionMenuView2 = this.f4592l;
                C1671h c1671h = this.f4593m;
                actionMenuView2.getClass();
                C1677k c1677kM1732h = ActionMenuView.m1732h();
                c1677kM1732h.f4608c = true;
                actionMenuView2.addView(c1671h, c1677kM1732h);
            }
        } else {
            C1671h c1671h2 = this.f4593m;
            if (c1671h2 != null) {
                ViewParent parent = c1671h2.getParent();
                ActionMenuView actionMenuView3 = this.f4592l;
                if (parent == actionMenuView3) {
                    actionMenuView3.removeView(this.f4593m);
                }
            }
        }
        this.f4592l.setOverflowReserved(this.f4596p);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3568g() {
        ActionMenuView actionMenuView;
        RunnableC0104j runnableC0104j = this.f4605y;
        if (runnableC0104j != null && (actionMenuView = this.f4592l) != null) {
            actionMenuView.removeCallbacks(runnableC0104j);
            this.f4605y = null;
            return true;
        }
        C1667f c1667f = this.f4603w;
        if (c1667f == null) {
            return false;
        }
        if (c1667f.m3295b()) {
            c1667f.f4378i.dismiss();
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m3569h() {
        MenuC1533j menuC1533j;
        if (!this.f4596p) {
            return false;
        }
        C1667f c1667f = this.f4603w;
        if ((c1667f != null && c1667f.m3295b()) || (menuC1533j = this.f4588h) == null || this.f4592l == null || this.f4605y != null) {
            return false;
        }
        menuC1533j.m3271i();
        if (menuC1533j.f4329j.isEmpty()) {
            return false;
        }
        RunnableC0104j runnableC0104j = new RunnableC0104j(this, new C1667f(this, this.f4587g, this.f4588h, this.f4593m), 10, false);
        this.f4605y = runnableC0104j;
        this.f4592l.post(runnableC0104j);
        InterfaceC1538o interfaceC1538o = this.f4590j;
        if (interfaceC1538o == null) {
            return true;
        }
        interfaceC1538o.mo2203e(null);
        return true;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: i */
    public final boolean mo3293i(MenuItemC1534k menuItemC1534k) {
        return false;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: j */
    public final void mo3250j(InterfaceC1538o interfaceC1538o) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: k */
    public final boolean mo3251k(SubMenuC1543t subMenuC1543t) {
        boolean z3;
        if (!subMenuC1543t.hasVisibleItems()) {
            return false;
        }
        SubMenuC1543t subMenuC1543t2 = subMenuC1543t;
        while (true) {
            MenuC1533j menuC1533j = subMenuC1543t2.f4400v;
            if (menuC1533j == this.f4588h) {
                break;
            }
            subMenuC1543t2 = (SubMenuC1543t) menuC1533j;
        }
        ActionMenuView actionMenuView = this.f4592l;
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
                if ((childAt instanceof InterfaceC1540q) && ((InterfaceC1540q) childAt).getItemData() == subMenuC1543t2.f4401w) {
                    view = childAt;
                    break;
                }
                i3++;
            }
        }
        if (view == null) {
            return false;
        }
        subMenuC1543t.f4401w.getClass();
        int size = subMenuC1543t.f4325f.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                z3 = false;
                break;
            }
            MenuItem item = subMenuC1543t.getItem(i4);
            if (item.isVisible() && item.getIcon() != null) {
                z3 = true;
                break;
            }
            i4++;
        }
        C1667f c1667f = new C1667f(this, this.f4587g, subMenuC1543t, view);
        this.f4604x = c1667f;
        c1667f.f4376g = z3;
        AbstractC1535l abstractC1535l = c1667f.f4378i;
        if (abstractC1535l != null) {
            abstractC1535l.mo3254o(z3);
        }
        C1667f c1667f2 = this.f4604x;
        if (!c1667f2.m3295b()) {
            if (c1667f2.f4374e == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            c1667f2.m3297d(0, 0, false, false);
        }
        InterfaceC1538o interfaceC1538o = this.f4590j;
        if (interfaceC1538o != null) {
            interfaceC1538o.mo2203e(subMenuC1543t);
        }
        return true;
    }
}
