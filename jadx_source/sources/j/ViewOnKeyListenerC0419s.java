package j;

import B.B;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.reflect.Field;
import k.K;
import k.L;
import kz.oigroup.sapar.R;

/* JADX INFO: renamed from: j.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC0419s extends AbstractC0412l implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f4186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MenuC0410j f4187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0408h f4188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4189j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4190k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final L f4192m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC0403c f4193n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0404d f4194o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C0413m f4195p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f4196q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f4197r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public InterfaceC0415o f4198s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ViewTreeObserver f4199t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4200u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4201v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4202x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4203y;

    public ViewOnKeyListenerC0419s(int i3, Context context, View view, MenuC0410j menuC0410j, boolean z3) {
        int i4 = 1;
        this.f4193n = new ViewTreeObserverOnGlobalLayoutListenerC0403c(this, i4);
        this.f4194o = new ViewOnAttachStateChangeListenerC0404d(this, i4);
        this.f4186g = context;
        this.f4187h = menuC0410j;
        this.f4189j = z3;
        this.f4188i = new C0408h(menuC0410j, LayoutInflater.from(context), z3, R.layout.abc_popup_menu_item_layout);
        this.f4191l = i3;
        Resources resources = context.getResources();
        this.f4190k = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f4196q = view;
        this.f4192m = new L(context, i3);
        menuC0410j.b(this, context);
    }

    @Override // j.InterfaceC0416p
    public final void a(MenuC0410j menuC0410j, boolean z3) {
        if (menuC0410j != this.f4187h) {
            return;
        }
        dismiss();
        InterfaceC0415o interfaceC0415o = this.f4198s;
        if (interfaceC0415o != null) {
            interfaceC0415o.a(menuC0410j, z3);
        }
    }

    @Override // j.InterfaceC0418r
    public final void c() {
        View view;
        if (g()) {
            return;
        }
        if (this.f4200u || (view = this.f4196q) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f4197r = view;
        L l3 = this.f4192m;
        l3.f4289A.setOnDismissListener(this);
        l3.f4302r = this;
        l3.f4309z = true;
        l3.f4289A.setFocusable(true);
        View view2 = this.f4197r;
        boolean z3 = this.f4199t == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f4199t = viewTreeObserver;
        if (z3) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f4193n);
        }
        view2.addOnAttachStateChangeListener(this.f4194o);
        l3.f4301q = view2;
        l3.f4299o = this.f4202x;
        boolean z4 = this.f4201v;
        Context context = this.f4186g;
        C0408h c0408h = this.f4188i;
        if (!z4) {
            this.w = AbstractC0412l.m(c0408h, context, this.f4190k);
            this.f4201v = true;
        }
        int i3 = this.w;
        Drawable background = l3.f4289A.getBackground();
        if (background != null) {
            Rect rect = l3.f4307x;
            background.getPadding(rect);
            l3.f4293i = rect.left + rect.right + i3;
        } else {
            l3.f4293i = i3;
        }
        l3.f4289A.setInputMethodMode(2);
        Rect rect2 = this.f4174f;
        l3.f4308y = rect2 != null ? new Rect(rect2) : null;
        l3.c();
        K k3 = l3.f4292h;
        k3.setOnKeyListener(this);
        if (this.f4203y) {
            MenuC0410j menuC0410j = this.f4187h;
            if (menuC0410j.f4139l != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) k3, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(menuC0410j.f4139l);
                }
                frameLayout.setEnabled(false);
                k3.addHeaderView(frameLayout, null, false);
            }
        }
        l3.a(c0408h);
        l3.c();
    }

    @Override // j.InterfaceC0416p
    public final boolean d() {
        return false;
    }

    @Override // j.InterfaceC0418r
    public final void dismiss() {
        if (g()) {
            this.f4192m.dismiss();
        }
    }

    @Override // j.InterfaceC0416p
    public final void f() {
        this.f4201v = false;
        C0408h c0408h = this.f4188i;
        if (c0408h != null) {
            c0408h.notifyDataSetChanged();
        }
    }

    @Override // j.InterfaceC0418r
    public final boolean g() {
        return !this.f4200u && this.f4192m.f4289A.isShowing();
    }

    @Override // j.InterfaceC0418r
    public final ListView h() {
        return this.f4192m.f4292h;
    }

    @Override // j.InterfaceC0416p
    public final void j(InterfaceC0415o interfaceC0415o) {
        this.f4198s = interfaceC0415o;
    }

    @Override // j.InterfaceC0416p
    public final boolean k(SubMenuC0420t subMenuC0420t) {
        if (subMenuC0420t.hasVisibleItems()) {
            C0414n c0414n = new C0414n(this.f4191l, this.f4186g, this.f4197r, subMenuC0420t, this.f4189j);
            InterfaceC0415o interfaceC0415o = this.f4198s;
            c0414n.f4182h = interfaceC0415o;
            AbstractC0412l abstractC0412l = c0414n.f4183i;
            if (abstractC0412l != null) {
                abstractC0412l.j(interfaceC0415o);
            }
            boolean zU = AbstractC0412l.u(subMenuC0420t);
            c0414n.f4181g = zU;
            AbstractC0412l abstractC0412l2 = c0414n.f4183i;
            if (abstractC0412l2 != null) {
                abstractC0412l2.o(zU);
            }
            c0414n.f4184j = this.f4195p;
            this.f4195p = null;
            this.f4187h.c(false);
            L l3 = this.f4192m;
            int width = l3.f4294j;
            int i3 = !l3.f4296l ? 0 : l3.f4295k;
            int i4 = this.f4202x;
            View view = this.f4196q;
            Field field = B.f28a;
            if ((Gravity.getAbsoluteGravity(i4, view.getLayoutDirection()) & 7) == 5) {
                width += this.f4196q.getWidth();
            }
            if (!c0414n.b()) {
                if (c0414n.e != null) {
                    c0414n.d(width, i3, true, true);
                }
            }
            InterfaceC0415o interfaceC0415o2 = this.f4198s;
            if (interfaceC0415o2 != null) {
                interfaceC0415o2.e(subMenuC0420t);
            }
            return true;
        }
        return false;
    }

    @Override // j.AbstractC0412l
    public final void n(View view) {
        this.f4196q = view;
    }

    @Override // j.AbstractC0412l
    public final void o(boolean z3) {
        this.f4188i.f4124h = z3;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f4200u = true;
        this.f4187h.c(true);
        ViewTreeObserver viewTreeObserver = this.f4199t;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f4199t = this.f4197r.getViewTreeObserver();
            }
            this.f4199t.removeGlobalOnLayoutListener(this.f4193n);
            this.f4199t = null;
        }
        this.f4197r.removeOnAttachStateChangeListener(this.f4194o);
        C0413m c0413m = this.f4195p;
        if (c0413m != null) {
            c0413m.onDismiss();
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
        this.f4202x = i3;
    }

    @Override // j.AbstractC0412l
    public final void q(int i3) {
        this.f4192m.f4294j = i3;
    }

    @Override // j.AbstractC0412l
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f4195p = (C0413m) onDismissListener;
    }

    @Override // j.AbstractC0412l
    public final void s(boolean z3) {
        this.f4203y = z3;
    }

    @Override // j.AbstractC0412l
    public final void t(int i3) {
        L l3 = this.f4192m;
        l3.f4295k = i3;
        l3.f4296l = true;
    }

    @Override // j.AbstractC0412l
    public final void l(MenuC0410j menuC0410j) {
    }
}
