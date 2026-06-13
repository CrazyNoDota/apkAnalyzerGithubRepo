package j;

import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;
import k.B;
import k.C0461f;
import k.C0462g;
import k.C0463h;

/* JADX INFO: renamed from: j.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC0401a implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f4080d;
    public B e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public B f4081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f4084i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4085j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f4086k;

    public ViewOnTouchListenerC0401a(View view) {
        this.f4084i = new int[2];
        this.f4080d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f4077a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f4078b = tapTimeout;
        this.f4079c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        B b3 = this.f4081f;
        View view = this.f4080d;
        if (b3 != null) {
            view.removeCallbacks(b3);
        }
        B b4 = this.e;
        if (b4 != null) {
            view.removeCallbacks(b4);
        }
    }

    public final AbstractC0412l b() {
        C0461f c0461f;
        switch (this.f4085j) {
            case 0:
                AbstractC0402b abstractC0402b = ((ActionMenuItemView) this.f4086k).f2128o;
                if (abstractC0402b == null || (c0461f = ((C0462g) abstractC0402b).f4372a.f4398x) == null) {
                    return null;
                }
                return c0461f.a();
            default:
                C0461f c0461f2 = ((C0463h) this.f4086k).f4373h.w;
                if (c0461f2 == null) {
                    return null;
                }
                return c0461f2.a();
        }
    }

    public final boolean c() {
        AbstractC0412l abstractC0412lB;
        switch (this.f4085j) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f4086k;
                InterfaceC0409i interfaceC0409i = actionMenuItemView.f2126m;
                return interfaceC0409i != null && interfaceC0409i.a(actionMenuItemView.f2123j) && (abstractC0412lB = b()) != null && abstractC0412lB.g();
            default:
                ((C0463h) this.f4086k).f4373h.h();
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
        throw new UnsupportedOperationException("Method not decompiled: j.ViewOnTouchListenerC0401a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f4082g = false;
        this.f4083h = -1;
        B b3 = this.e;
        if (b3 != null) {
            this.f4080d.removeCallbacks(b3);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC0401a(ActionMenuItemView actionMenuItemView) {
        this((View) actionMenuItemView);
        this.f4085j = 0;
        this.f4086k = actionMenuItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC0401a(C0463h c0463h, C0463h c0463h2) {
        this(c0463h2);
        this.f4085j = 1;
        this.f4086k = c0463h;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
