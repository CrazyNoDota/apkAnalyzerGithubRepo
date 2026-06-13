package p095b;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import p003A2.AbstractC0011i;
import p066R1.C0655b;
import p184z2.InterfaceC2188a;

/* JADX INFO: renamed from: b.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1004o {

    /* JADX INFO: renamed from: a */
    public static final C1004o f2876a = new C1004o();

    /* JADX INFO: renamed from: a */
    public final OnBackInvokedCallback m2193a(InterfaceC2188a interfaceC2188a) {
        AbstractC0011i.m26e(interfaceC2188a, "onBackInvoked");
        return new C0655b(1, interfaceC2188a);
    }

    /* JADX INFO: renamed from: b */
    public final void m2194b(Object obj, int i3, Object obj2) {
        AbstractC0011i.m26e(obj, "dispatcher");
        AbstractC0011i.m26e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i3, (OnBackInvokedCallback) obj2);
    }

    /* JADX INFO: renamed from: c */
    public final void m2195c(Object obj, Object obj2) {
        AbstractC0011i.m26e(obj, "dispatcher");
        AbstractC0011i.m26e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
