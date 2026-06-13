package p124j;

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
import kz.oigroup.sapar.R;
import p004B.AbstractC0024B;
import p128k.C1642K;
import p128k.C1643L;

/* JADX INFO: renamed from: j.s */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC1542s extends AbstractC1535l implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: g */
    public final Context f4381g;

    /* JADX INFO: renamed from: h */
    public final MenuC1533j f4382h;

    /* JADX INFO: renamed from: i */
    public final C1531h f4383i;

    /* JADX INFO: renamed from: j */
    public final boolean f4384j;

    /* JADX INFO: renamed from: k */
    public final int f4385k;

    /* JADX INFO: renamed from: l */
    public final int f4386l;

    /* JADX INFO: renamed from: m */
    public final C1643L f4387m;

    /* JADX INFO: renamed from: n */
    public final ViewTreeObserverOnGlobalLayoutListenerC1526c f4388n;

    /* JADX INFO: renamed from: o */
    public final ViewOnAttachStateChangeListenerC1527d f4389o;

    /* JADX INFO: renamed from: p */
    public C1536m f4390p;

    /* JADX INFO: renamed from: q */
    public View f4391q;

    /* JADX INFO: renamed from: r */
    public View f4392r;

    /* JADX INFO: renamed from: s */
    public InterfaceC1538o f4393s;

    /* JADX INFO: renamed from: t */
    public ViewTreeObserver f4394t;

    /* JADX INFO: renamed from: u */
    public boolean f4395u;

    /* JADX INFO: renamed from: v */
    public boolean f4396v;

    /* JADX INFO: renamed from: w */
    public int f4397w;

    /* JADX INFO: renamed from: x */
    public int f4398x = 0;

    /* JADX INFO: renamed from: y */
    public boolean f4399y;

    public ViewOnKeyListenerC1542s(int i3, Context context, View view, MenuC1533j menuC1533j, boolean z3) {
        int i4 = 1;
        this.f4388n = new ViewTreeObserverOnGlobalLayoutListenerC1526c(this, i4);
        this.f4389o = new ViewOnAttachStateChangeListenerC1527d(this, i4);
        this.f4381g = context;
        this.f4382h = menuC1533j;
        this.f4384j = z3;
        this.f4383i = new C1531h(menuC1533j, LayoutInflater.from(context), z3, R.layout.abc_popup_menu_item_layout);
        this.f4386l = i3;
        Resources resources = context.getResources();
        this.f4385k = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f4391q = view;
        this.f4387m = new C1643L(context, i3);
        menuC1533j.m3264b(this, context);
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: a */
    public final void mo3244a(MenuC1533j menuC1533j, boolean z3) {
        if (menuC1533j != this.f4382h) {
            return;
        }
        dismiss();
        InterfaceC1538o interfaceC1538o = this.f4393s;
        if (interfaceC1538o != null) {
            interfaceC1538o.mo2200a(menuC1533j, z3);
        }
    }

    @Override // p124j.InterfaceC1541r
    /* JADX INFO: renamed from: c */
    public final void mo3245c() {
        View view;
        if (mo3248g()) {
            return;
        }
        if (this.f4395u || (view = this.f4391q) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f4392r = view;
        C1643L c1643l = this.f4387m;
        c1643l.f4487A.setOnDismissListener(this);
        c1643l.f4500r = this;
        c1643l.f4508z = true;
        c1643l.f4487A.setFocusable(true);
        View view2 = this.f4392r;
        boolean z3 = this.f4394t == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f4394t = viewTreeObserver;
        if (z3) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f4388n);
        }
        view2.addOnAttachStateChangeListener(this.f4389o);
        c1643l.f4499q = view2;
        c1643l.f4497o = this.f4398x;
        boolean z4 = this.f4396v;
        Context context = this.f4381g;
        C1531h c1531h = this.f4383i;
        if (!z4) {
            this.f4397w = AbstractC1535l.m3289m(c1531h, context, this.f4385k);
            this.f4396v = true;
        }
        int i3 = this.f4397w;
        Drawable background = c1643l.f4487A.getBackground();
        if (background != null) {
            Rect rect = c1643l.f4506x;
            background.getPadding(rect);
            c1643l.f4491i = rect.left + rect.right + i3;
        } else {
            c1643l.f4491i = i3;
        }
        c1643l.f4487A.setInputMethodMode(2);
        Rect rect2 = this.f4368f;
        c1643l.f4507y = rect2 != null ? new Rect(rect2) : null;
        c1643l.mo3245c();
        C1642K c1642k = c1643l.f4490h;
        c1642k.setOnKeyListener(this);
        if (this.f4399y) {
            MenuC1533j menuC1533j = this.f4382h;
            if (menuC1533j.f4331l != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c1642k, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(menuC1533j.f4331l);
                }
                frameLayout.setEnabled(false);
                c1642k.addHeaderView(frameLayout, null, false);
            }
        }
        c1643l.m3542a(c1531h);
        c1643l.mo3245c();
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: d */
    public final boolean mo3246d() {
        return false;
    }

    @Override // p124j.InterfaceC1541r
    public final void dismiss() {
        if (mo3248g()) {
            this.f4387m.dismiss();
        }
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: f */
    public final void mo3247f() {
        this.f4396v = false;
        C1531h c1531h = this.f4383i;
        if (c1531h != null) {
            c1531h.notifyDataSetChanged();
        }
    }

    @Override // p124j.InterfaceC1541r
    /* JADX INFO: renamed from: g */
    public final boolean mo3248g() {
        return !this.f4395u && this.f4387m.f4487A.isShowing();
    }

    @Override // p124j.InterfaceC1541r
    /* JADX INFO: renamed from: h */
    public final ListView mo3249h() {
        return this.f4387m.f4490h;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: j */
    public final void mo3250j(InterfaceC1538o interfaceC1538o) {
        this.f4393s = interfaceC1538o;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: k */
    public final boolean mo3251k(SubMenuC1543t subMenuC1543t) {
        if (subMenuC1543t.hasVisibleItems()) {
            C1537n c1537n = new C1537n(this.f4386l, this.f4381g, this.f4392r, subMenuC1543t, this.f4384j);
            InterfaceC1538o interfaceC1538o = this.f4393s;
            c1537n.f4377h = interfaceC1538o;
            AbstractC1535l abstractC1535l = c1537n.f4378i;
            if (abstractC1535l != null) {
                abstractC1535l.mo3250j(interfaceC1538o);
            }
            boolean zM3290u = AbstractC1535l.m3290u(subMenuC1543t);
            c1537n.f4376g = zM3290u;
            AbstractC1535l abstractC1535l2 = c1537n.f4378i;
            if (abstractC1535l2 != null) {
                abstractC1535l2.mo3254o(zM3290u);
            }
            c1537n.f4379j = this.f4390p;
            this.f4390p = null;
            this.f4382h.m3265c(false);
            C1643L c1643l = this.f4387m;
            int width = c1643l.f4492j;
            int i3 = !c1643l.f4494l ? 0 : c1643l.f4493k;
            int i4 = this.f4398x;
            View view = this.f4391q;
            Field field = AbstractC0024B.f28a;
            if ((Gravity.getAbsoluteGravity(i4, view.getLayoutDirection()) & 7) == 5) {
                width += this.f4391q.getWidth();
            }
            if (!c1537n.m3295b()) {
                if (c1537n.f4374e != null) {
                    c1537n.m3297d(width, i3, true, true);
                }
            }
            InterfaceC1538o interfaceC1538o2 = this.f4393s;
            if (interfaceC1538o2 != null) {
                interfaceC1538o2.mo2203e(subMenuC1543t);
            }
            return true;
        }
        return false;
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: n */
    public final void mo3253n(View view) {
        this.f4391q = view;
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: o */
    public final void mo3254o(boolean z3) {
        this.f4383i.f4315h = z3;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f4395u = true;
        this.f4382h.m3265c(true);
        ViewTreeObserver viewTreeObserver = this.f4394t;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f4394t = this.f4392r.getViewTreeObserver();
            }
            this.f4394t.removeGlobalOnLayoutListener(this.f4388n);
            this.f4394t = null;
        }
        this.f4392r.removeOnAttachStateChangeListener(this.f4389o);
        C1536m c1536m = this.f4390p;
        if (c1536m != null) {
            c1536m.onDismiss();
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

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: p */
    public final void mo3255p(int i3) {
        this.f4398x = i3;
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: q */
    public final void mo3256q(int i3) {
        this.f4387m.f4492j = i3;
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: r */
    public final void mo3257r(PopupWindow.OnDismissListener onDismissListener) {
        this.f4390p = (C1536m) onDismissListener;
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: s */
    public final void mo3258s(boolean z3) {
        this.f4399y = z3;
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: t */
    public final void mo3259t(int i3) {
        C1643L c1643l = this.f4387m;
        c1643l.f4493k = i3;
        c1643l.f4494l = true;
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: l */
    public final void mo3252l(MenuC1533j menuC1533j) {
    }
}
