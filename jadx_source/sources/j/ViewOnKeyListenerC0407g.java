package j;

import B.B;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import k.L;
import kz.oigroup.sapar.R;

/* JADX INFO: renamed from: j.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC0407g extends AbstractC0412l implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f4098A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public InterfaceC0415o f4099B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ViewTreeObserver f4100C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public C0413m f4101D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f4102E;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f4103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f4107k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC0403c f4110n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0404d f4111o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f4115s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f4116t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4117u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4118v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4119x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4120y;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f4108l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f4109m = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b0.n f4112p = new b0.n(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4113q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4114r = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4121z = false;

    public ViewOnKeyListenerC0407g(Context context, View view, int i3, boolean z3) {
        this.f4110n = new ViewTreeObserverOnGlobalLayoutListenerC0403c(this, i);
        this.f4111o = new ViewOnAttachStateChangeListenerC0404d(this, i);
        this.f4103g = context;
        this.f4115s = view;
        this.f4105i = i3;
        this.f4106j = z3;
        Field field = B.f28a;
        this.f4117u = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f4104h = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f4107k = new Handler();
    }

    @Override // j.InterfaceC0416p
    public final void a(MenuC0410j menuC0410j, boolean z3) {
        ArrayList arrayList = this.f4109m;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (menuC0410j == ((C0406f) arrayList.get(i3)).f4096b) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0) {
            return;
        }
        int i4 = i3 + 1;
        if (i4 < arrayList.size()) {
            ((C0406f) arrayList.get(i4)).f4096b.c(false);
        }
        C0406f c0406f = (C0406f) arrayList.remove(i3);
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = c0406f.f4096b.f4145r;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC0416p interfaceC0416p = (InterfaceC0416p) weakReference.get();
            if (interfaceC0416p == null || interfaceC0416p == this) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        boolean z4 = this.f4102E;
        L l3 = c0406f.f4095a;
        if (z4) {
            l3.f4289A.setExitTransition(null);
            l3.f4289A.setAnimationStyle(0);
        }
        l3.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f4117u = ((C0406f) arrayList.get(size2 - 1)).f4097c;
        } else {
            View view = this.f4115s;
            Field field = B.f28a;
            this.f4117u = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z3) {
                ((C0406f) arrayList.get(0)).f4096b.c(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC0415o interfaceC0415o = this.f4099B;
        if (interfaceC0415o != null) {
            interfaceC0415o.a(menuC0410j, true);
        }
        ViewTreeObserver viewTreeObserver = this.f4100C;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f4100C.removeGlobalOnLayoutListener(this.f4110n);
            }
            this.f4100C = null;
        }
        this.f4116t.removeOnAttachStateChangeListener(this.f4111o);
        this.f4101D.onDismiss();
    }

    @Override // j.InterfaceC0418r
    public final void c() {
        if (g()) {
            return;
        }
        ArrayList arrayList = this.f4108l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v((MenuC0410j) it.next());
        }
        arrayList.clear();
        View view = this.f4115s;
        this.f4116t = view;
        if (view != null) {
            boolean z3 = this.f4100C == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f4100C = viewTreeObserver;
            if (z3) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f4110n);
            }
            this.f4116t.addOnAttachStateChangeListener(this.f4111o);
        }
    }

    @Override // j.InterfaceC0416p
    public final boolean d() {
        return false;
    }

    @Override // j.InterfaceC0418r
    public final void dismiss() {
        ArrayList arrayList = this.f4109m;
        int size = arrayList.size();
        if (size > 0) {
            C0406f[] c0406fArr = (C0406f[]) arrayList.toArray(new C0406f[size]);
            for (int i3 = size - 1; i3 >= 0; i3--) {
                C0406f c0406f = c0406fArr[i3];
                if (c0406f.f4095a.f4289A.isShowing()) {
                    c0406f.f4095a.dismiss();
                }
            }
        }
    }

    @Override // j.InterfaceC0416p
    public final void f() {
        Iterator it = this.f4109m.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((C0406f) it.next()).f4095a.f4292h.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C0408h) adapter).notifyDataSetChanged();
        }
    }

    @Override // j.InterfaceC0418r
    public final boolean g() {
        ArrayList arrayList = this.f4109m;
        return arrayList.size() > 0 && ((C0406f) arrayList.get(0)).f4095a.f4289A.isShowing();
    }

    @Override // j.InterfaceC0418r
    public final ListView h() {
        ArrayList arrayList = this.f4109m;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C0406f) arrayList.get(arrayList.size() - 1)).f4095a.f4292h;
    }

    @Override // j.InterfaceC0416p
    public final void j(InterfaceC0415o interfaceC0415o) {
        this.f4099B = interfaceC0415o;
    }

    @Override // j.InterfaceC0416p
    public final boolean k(SubMenuC0420t subMenuC0420t) {
        for (C0406f c0406f : this.f4109m) {
            if (subMenuC0420t == c0406f.f4096b) {
                c0406f.f4095a.f4292h.requestFocus();
                return true;
            }
        }
        if (!subMenuC0420t.hasVisibleItems()) {
            return false;
        }
        l(subMenuC0420t);
        InterfaceC0415o interfaceC0415o = this.f4099B;
        if (interfaceC0415o != null) {
            interfaceC0415o.e(subMenuC0420t);
        }
        return true;
    }

    @Override // j.AbstractC0412l
    public final void l(MenuC0410j menuC0410j) {
        menuC0410j.b(this, this.f4103g);
        if (g()) {
            v(menuC0410j);
        } else {
            this.f4108l.add(menuC0410j);
        }
    }

    @Override // j.AbstractC0412l
    public final void n(View view) {
        if (this.f4115s != view) {
            this.f4115s = view;
            int i3 = this.f4113q;
            Field field = B.f28a;
            this.f4114r = Gravity.getAbsoluteGravity(i3, view.getLayoutDirection());
        }
    }

    @Override // j.AbstractC0412l
    public final void o(boolean z3) {
        this.f4121z = z3;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C0406f c0406f;
        ArrayList arrayList = this.f4109m;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                c0406f = null;
                break;
            }
            c0406f = (C0406f) arrayList.get(i3);
            if (!c0406f.f4095a.f4289A.isShowing()) {
                break;
            } else {
                i3++;
            }
        }
        if (c0406f != null) {
            c0406f.f4096b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i3 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // j.AbstractC0412l
    public final void p(int i3) {
        if (this.f4113q != i3) {
            this.f4113q = i3;
            View view = this.f4115s;
            Field field = B.f28a;
            this.f4114r = Gravity.getAbsoluteGravity(i3, view.getLayoutDirection());
        }
    }

    @Override // j.AbstractC0412l
    public final void q(int i3) {
        this.f4118v = true;
        this.f4119x = i3;
    }

    @Override // j.AbstractC0412l
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f4101D = (C0413m) onDismissListener;
    }

    @Override // j.AbstractC0412l
    public final void s(boolean z3) {
        this.f4098A = z3;
    }

    @Override // j.AbstractC0412l
    public final void t(int i3) {
        this.w = true;
        this.f4120y = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(j.MenuC0410j r18) {
        /*
            Method dump skipped, instruction units count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j.ViewOnKeyListenerC0407g.v(j.j):void");
    }
}
