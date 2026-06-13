package b;

import R1.C0097b;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: renamed from: b.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0178o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0178o f2742a = new C0178o();

    public final OnBackInvokedCallback a(z2.a aVar) {
        A2.i.e(aVar, "onBackInvoked");
        return new C0097b(1, aVar);
    }

    public final void b(Object obj, int i3, Object obj2) {
        A2.i.e(obj, "dispatcher");
        A2.i.e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i3, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        A2.i.e(obj, "dispatcher");
        A2.i.e(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
