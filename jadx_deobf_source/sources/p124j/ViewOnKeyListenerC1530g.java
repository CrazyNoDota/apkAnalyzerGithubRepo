package p124j;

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
import kz.oigroup.sapar.R;
import p004B.AbstractC0024B;
import p096b0.C1021n;
import p128k.C1643L;

/* JADX INFO: renamed from: j.g */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC1530g extends AbstractC1535l implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: A */
    public boolean f4288A;

    /* JADX INFO: renamed from: B */
    public InterfaceC1538o f4289B;

    /* JADX INFO: renamed from: C */
    public ViewTreeObserver f4290C;

    /* JADX INFO: renamed from: D */
    public C1536m f4291D;

    /* JADX INFO: renamed from: E */
    public boolean f4292E;

    /* JADX INFO: renamed from: g */
    public final Context f4293g;

    /* JADX INFO: renamed from: h */
    public final int f4294h;

    /* JADX INFO: renamed from: i */
    public final int f4295i;

    /* JADX INFO: renamed from: j */
    public final boolean f4296j;

    /* JADX INFO: renamed from: k */
    public final Handler f4297k;

    /* JADX INFO: renamed from: n */
    public final ViewTreeObserverOnGlobalLayoutListenerC1526c f4300n;

    /* JADX INFO: renamed from: o */
    public final ViewOnAttachStateChangeListenerC1527d f4301o;

    /* JADX INFO: renamed from: s */
    public View f4305s;

    /* JADX INFO: renamed from: t */
    public View f4306t;

    /* JADX INFO: renamed from: u */
    public int f4307u;

    /* JADX INFO: renamed from: v */
    public boolean f4308v;

    /* JADX INFO: renamed from: w */
    public boolean f4309w;

    /* JADX INFO: renamed from: x */
    public int f4310x;

    /* JADX INFO: renamed from: y */
    public int f4311y;

    /* JADX INFO: renamed from: l */
    public final ArrayList f4298l = new ArrayList();

    /* JADX INFO: renamed from: m */
    public final ArrayList f4299m = new ArrayList();

    /* JADX INFO: renamed from: p */
    public final C1021n f4302p = new C1021n(this);

    /* JADX INFO: renamed from: q */
    public int f4303q = 0;

    /* JADX INFO: renamed from: r */
    public int f4304r = 0;

    /* JADX INFO: renamed from: z */
    public boolean f4312z = false;

    public ViewOnKeyListenerC1530g(Context context, View view, int i3, boolean z3) {
        this.f4300n = new ViewTreeObserverOnGlobalLayoutListenerC1526c(this, i);
        this.f4301o = new ViewOnAttachStateChangeListenerC1527d(this, i);
        this.f4293g = context;
        this.f4305s = view;
        this.f4295i = i3;
        this.f4296j = z3;
        Field field = AbstractC0024B.f28a;
        this.f4307u = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f4294h = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f4297k = new Handler();
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: a */
    public final void mo3244a(MenuC1533j menuC1533j, boolean z3) {
        ArrayList arrayList = this.f4299m;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (menuC1533j == ((C1529f) arrayList.get(i3)).f4286b) {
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
            ((C1529f) arrayList.get(i4)).f4286b.m3265c(false);
        }
        C1529f c1529f = (C1529f) arrayList.remove(i3);
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = c1529f.f4286b.f4337r;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC1539p interfaceC1539p = (InterfaceC1539p) weakReference.get();
            if (interfaceC1539p == null || interfaceC1539p == this) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        boolean z4 = this.f4292E;
        C1643L c1643l = c1529f.f4285a;
        if (z4) {
            c1643l.f4487A.setExitTransition(null);
            c1643l.f4487A.setAnimationStyle(0);
        }
        c1643l.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f4307u = ((C1529f) arrayList.get(size2 - 1)).f4287c;
        } else {
            View view = this.f4305s;
            Field field = AbstractC0024B.f28a;
            this.f4307u = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z3) {
                ((C1529f) arrayList.get(0)).f4286b.m3265c(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC1538o interfaceC1538o = this.f4289B;
        if (interfaceC1538o != null) {
            interfaceC1538o.mo2200a(menuC1533j, true);
        }
        ViewTreeObserver viewTreeObserver = this.f4290C;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f4290C.removeGlobalOnLayoutListener(this.f4300n);
            }
            this.f4290C = null;
        }
        this.f4306t.removeOnAttachStateChangeListener(this.f4301o);
        this.f4291D.onDismiss();
    }

    @Override // p124j.InterfaceC1541r
    /* JADX INFO: renamed from: c */
    public final void mo3245c() {
        if (mo3248g()) {
            return;
        }
        ArrayList arrayList = this.f4298l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m3260v((MenuC1533j) it.next());
        }
        arrayList.clear();
        View view = this.f4305s;
        this.f4306t = view;
        if (view != null) {
            boolean z3 = this.f4290C == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f4290C = viewTreeObserver;
            if (z3) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f4300n);
            }
            this.f4306t.addOnAttachStateChangeListener(this.f4301o);
        }
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: d */
    public final boolean mo3246d() {
        return false;
    }

    @Override // p124j.InterfaceC1541r
    public final void dismiss() {
        ArrayList arrayList = this.f4299m;
        int size = arrayList.size();
        if (size > 0) {
            C1529f[] c1529fArr = (C1529f[]) arrayList.toArray(new C1529f[size]);
            for (int i3 = size - 1; i3 >= 0; i3--) {
                C1529f c1529f = c1529fArr[i3];
                if (c1529f.f4285a.f4487A.isShowing()) {
                    c1529f.f4285a.dismiss();
                }
            }
        }
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: f */
    public final void mo3247f() {
        Iterator it = this.f4299m.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((C1529f) it.next()).f4285a.f4490h.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C1531h) adapter).notifyDataSetChanged();
        }
    }

    @Override // p124j.InterfaceC1541r
    /* JADX INFO: renamed from: g */
    public final boolean mo3248g() {
        ArrayList arrayList = this.f4299m;
        return arrayList.size() > 0 && ((C1529f) arrayList.get(0)).f4285a.f4487A.isShowing();
    }

    @Override // p124j.InterfaceC1541r
    /* JADX INFO: renamed from: h */
    public final ListView mo3249h() {
        ArrayList arrayList = this.f4299m;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C1529f) arrayList.get(arrayList.size() - 1)).f4285a.f4490h;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: j */
    public final void mo3250j(InterfaceC1538o interfaceC1538o) {
        this.f4289B = interfaceC1538o;
    }

    @Override // p124j.InterfaceC1539p
    /* JADX INFO: renamed from: k */
    public final boolean mo3251k(SubMenuC1543t subMenuC1543t) {
        for (C1529f c1529f : this.f4299m) {
            if (subMenuC1543t == c1529f.f4286b) {
                c1529f.f4285a.f4490h.requestFocus();
                return true;
            }
        }
        if (!subMenuC1543t.hasVisibleItems()) {
            return false;
        }
        mo3252l(subMenuC1543t);
        InterfaceC1538o interfaceC1538o = this.f4289B;
        if (interfaceC1538o != null) {
            interfaceC1538o.mo2203e(subMenuC1543t);
        }
        return true;
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: l */
    public final void mo3252l(MenuC1533j menuC1533j) {
        menuC1533j.m3264b(this, this.f4293g);
        if (mo3248g()) {
            m3260v(menuC1533j);
        } else {
            this.f4298l.add(menuC1533j);
        }
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: n */
    public final void mo3253n(View view) {
        if (this.f4305s != view) {
            this.f4305s = view;
            int i3 = this.f4303q;
            Field field = AbstractC0024B.f28a;
            this.f4304r = Gravity.getAbsoluteGravity(i3, view.getLayoutDirection());
        }
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: o */
    public final void mo3254o(boolean z3) {
        this.f4312z = z3;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C1529f c1529f;
        ArrayList arrayList = this.f4299m;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                c1529f = null;
                break;
            }
            c1529f = (C1529f) arrayList.get(i3);
            if (!c1529f.f4285a.f4487A.isShowing()) {
                break;
            } else {
                i3++;
            }
        }
        if (c1529f != null) {
            c1529f.f4286b.m3265c(false);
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
        if (this.f4303q != i3) {
            this.f4303q = i3;
            View view = this.f4305s;
            Field field = AbstractC0024B.f28a;
            this.f4304r = Gravity.getAbsoluteGravity(i3, view.getLayoutDirection());
        }
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: q */
    public final void mo3256q(int i3) {
        this.f4308v = true;
        this.f4310x = i3;
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: r */
    public final void mo3257r(PopupWindow.OnDismissListener onDismissListener) {
        this.f4291D = (C1536m) onDismissListener;
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: s */
    public final void mo3258s(boolean z3) {
        this.f4288A = z3;
    }

    @Override // p124j.AbstractC1535l
    /* JADX INFO: renamed from: t */
    public final void mo3259t(int i3) {
        this.f4309w = true;
        this.f4311y = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01be  */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m3260v(p124j.MenuC1533j r18) {
        /*
            Method dump skipped, instruction units count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p124j.ViewOnKeyListenerC1530g.m3260v(j.j):void");
    }
}
