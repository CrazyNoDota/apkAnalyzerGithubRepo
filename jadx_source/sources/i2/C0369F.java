package i2;

import I1.C0032g;
import g2.C0340g;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: i2.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0369F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3623a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0340g f3624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Long f3625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0370G f3626d;

    public C0369F(C0370G c0370g, C0340g c0340g, Long l3) {
        this.f3626d = c0370g;
        this.f3624b = c0340g;
        this.f3625c = l3;
    }

    public final void a() {
        b0.o oVar = this.f3626d.f3631j;
        D0.g gVar = new D0.g(13);
        oVar.getClass();
        new I1.C((b2.g) oVar.f2762g, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onBillingServiceDisconnected", (b2.l) C0374d.f3638d, (G0.f) null).o(new ArrayList(Collections.singletonList(this.f3625c)), new C0032g(gVar, 7, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onBillingServiceDisconnected"));
    }
}
