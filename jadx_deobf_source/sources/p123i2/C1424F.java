package p123i2;

import java.util.ArrayList;
import java.util.Collections;
import p013D0.C0136g;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.C0294g;
import p096b0.C1022o;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p115g2.C1383g;

/* JADX INFO: renamed from: i2.F */
/* JADX INFO: loaded from: classes.dex */
public final class C1424F {

    /* JADX INFO: renamed from: a */
    public boolean f3785a = false;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1383g f3786b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Long f3787c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1425G f3788d;

    public C1424F(C1425G c1425g, C1383g c1383g, Long l3) {
        this.f3788d = c1425g;
        this.f3786b = c1383g;
        this.f3787c = l3;
    }

    /* JADX INFO: renamed from: a */
    public final void m3073a() {
        C1022o c1022o = this.f3788d.f3793j;
        C0136g c0136g = new C0136g(13);
        c1022o.getClass();
        new C0271C((InterfaceC1030g) c1022o.f2897g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onBillingServiceDisconnected", (InterfaceC1035l) C1429d.f3800d, (C0214f) null).m699o(new ArrayList(Collections.singletonList(this.f3787c)), new C0294g(c0136g, 7, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onBillingServiceDisconnected"));
    }
}
