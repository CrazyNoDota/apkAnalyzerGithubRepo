package p095b;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p003A2.AbstractC0011i;
import p184z2.InterfaceC2188a;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: b.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1005p implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2199l f2877a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC2199l f2878b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC2188a f2879c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC2188a f2880d;

    public C1005p(InterfaceC2199l interfaceC2199l, InterfaceC2199l interfaceC2199l2, InterfaceC2188a interfaceC2188a, InterfaceC2188a interfaceC2188a2) {
        this.f2877a = interfaceC2199l;
        this.f2878b = interfaceC2199l2;
        this.f2879c = interfaceC2188a;
        this.f2880d = interfaceC2188a2;
    }

    public final void onBackCancelled() {
        this.f2880d.mo901a();
    }

    public final void onBackInvoked() {
        this.f2879c.mo901a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractC0011i.m26e(backEvent, "backEvent");
        this.f2878b.mo32j(new C0991b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractC0011i.m26e(backEvent, "backEvent");
        this.f2877a.mo32j(new C0991b(backEvent));
    }
}
