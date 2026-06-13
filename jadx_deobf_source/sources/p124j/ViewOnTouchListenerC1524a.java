package p124j;

import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p128k.C1667f;
import p128k.C1669g;
import p128k.C1671h;
import p128k.RunnableC1633B;

/* JADX INFO: renamed from: j.a */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC1524a implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final float f4266a;

    /* JADX INFO: renamed from: b */
    public final int f4267b;

    /* JADX INFO: renamed from: c */
    public final int f4268c;

    /* JADX INFO: renamed from: d */
    public final View f4269d;

    /* JADX INFO: renamed from: e */
    public RunnableC1633B f4270e;

    /* JADX INFO: renamed from: f */
    public RunnableC1633B f4271f;

    /* JADX INFO: renamed from: g */
    public boolean f4272g;

    /* JADX INFO: renamed from: h */
    public int f4273h;

    /* JADX INFO: renamed from: i */
    public final int[] f4274i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f4275j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ View f4276k;

    public ViewOnTouchListenerC1524a(View view) {
        this.f4274i = new int[2];
        this.f4269d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f4266a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f4267b = tapTimeout;
        this.f4268c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m3239a() {
        RunnableC1633B runnableC1633B = this.f4271f;
        View view = this.f4269d;
        if (runnableC1633B != null) {
            view.removeCallbacks(runnableC1633B);
        }
        RunnableC1633B runnableC1633B2 = this.f4270e;
        if (runnableC1633B2 != null) {
            view.removeCallbacks(runnableC1633B2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1535l m3240b() {
        C1667f c1667f;
        switch (this.f4275j) {
            case 0:
                AbstractC1525b abstractC1525b = ((ActionMenuItemView) this.f4276k).f2233o;
                if (abstractC1525b == null || (c1667f = ((C1669g) abstractC1525b).f4576a.f4604x) == null) {
                    return null;
                }
                return c1667f.m3294a();
            default:
                C1667f c1667f2 = ((C1671h) this.f4276k).f4577h.f4603w;
                if (c1667f2 == null) {
                    return null;
                }
                return c1667f2.m3294a();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m3241c() {
        AbstractC1535l abstractC1535lM3240b;
        switch (this.f4275j) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f4276k;
                InterfaceC1532i interfaceC1532i = actionMenuItemView.f2231m;
                return interfaceC1532i != null && interfaceC1532i.mo1724a(actionMenuItemView.f2228j) && (abstractC1535lM3240b = m3240b()) != null && abstractC1535lM3240b.mo3248g();
            default:
                ((C1671h) this.f4276k).f4577h.m3569h();
                return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0124  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p124j.ViewOnTouchListenerC1524a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f4272g = false;
        this.f4273h = -1;
        RunnableC1633B runnableC1633B = this.f4270e;
        if (runnableC1633B != null) {
            this.f4269d.removeCallbacks(runnableC1633B);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC1524a(ActionMenuItemView actionMenuItemView) {
        this((View) actionMenuItemView);
        this.f4275j = 0;
        this.f4276k = actionMenuItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC1524a(C1671h c1671h, C1671h c1671h2) {
        this(c1671h2);
        this.f4275j = 1;
        this.f4276k = c1671h;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
