package b;

import android.window.OnBackInvokedCallback;

/* JADX INFO: renamed from: b.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0180q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0180q f2747a = new C0180q();

    public final OnBackInvokedCallback a(z2.l lVar, z2.l lVar2, z2.a aVar, z2.a aVar2) {
        A2.i.e(lVar, "onBackStarted");
        A2.i.e(lVar2, "onBackProgressed");
        A2.i.e(aVar, "onBackInvoked");
        A2.i.e(aVar2, "onBackCancelled");
        return new C0179p(lVar, lVar2, aVar, aVar2);
    }
}
