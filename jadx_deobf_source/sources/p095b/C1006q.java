package p095b;

import android.window.OnBackInvokedCallback;
import p003A2.AbstractC0011i;
import p184z2.InterfaceC2188a;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: b.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1006q {

    /* JADX INFO: renamed from: a */
    public static final C1006q f2881a = new C1006q();

    /* JADX INFO: renamed from: a */
    public final OnBackInvokedCallback m2196a(InterfaceC2199l interfaceC2199l, InterfaceC2199l interfaceC2199l2, InterfaceC2188a interfaceC2188a, InterfaceC2188a interfaceC2188a2) {
        AbstractC0011i.m26e(interfaceC2199l, "onBackStarted");
        AbstractC0011i.m26e(interfaceC2199l2, "onBackProgressed");
        AbstractC0011i.m26e(interfaceC2188a, "onBackInvoked");
        AbstractC0011i.m26e(interfaceC2188a2, "onBackCancelled");
        return new C1005p(interfaceC2199l, interfaceC2199l2, interfaceC2188a, interfaceC2188a2);
    }
}
