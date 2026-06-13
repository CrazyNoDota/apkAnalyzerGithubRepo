package p136m0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.google.android.gms.internal.play_billing.AbstractBinderC1140c;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1107R1;
import com.google.android.gms.internal.play_billing.C1110S1;
import com.google.android.gms.internal.play_billing.C1119V1;
import com.google.android.gms.internal.play_billing.C1122W1;
import com.google.android.gms.internal.play_billing.C1128Y1;
import com.google.android.gms.internal.play_billing.C1136b;
import com.google.android.gms.internal.play_billing.C1191o2;
import com.google.android.gms.internal.play_billing.InterfaceC1144d;
import java.util.concurrent.Callable;
import p009C0.RunnableC0097c;
import p046M0.AbstractC0511a;
import p098b2.C1024a;
import p123i2.C1424F;

/* JADX INFO: renamed from: m0.t */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC1812t implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final C1424F f5060a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1796d f5061b;

    public /* synthetic */ ServiceConnectionC1812t(C1796d c1796d, C1424F c1424f) {
        this.f5061b = c1796d;
        this.f5060a = c1424f;
    }

    /* JADX INFO: renamed from: a */
    public final void m3735a(C1800h c1800h) {
        synchronized (this.f5061b.f4978a) {
            try {
                if (this.f5061b.f4979b == 3) {
                    return;
                }
                C1424F c1424f = this.f5060a;
                if (c1424f.f3785a) {
                    Log.d("InAppPurchasePlugin", "Tried to call onBillingSetupFinished multiple times.");
                    return;
                }
                c1424f.f3785a = true;
                c1424f.f3786b.m3049a(AbstractC0511a.m1034s(c1800h));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z3;
        AbstractC1197q0.m2555g("BillingClient", "Billing service died.");
        try {
            C1796d c1796d = this.f5061b;
            synchronized (c1796d.f4978a) {
                z3 = true;
                if (c1796d.f4979b != 1) {
                    z3 = false;
                }
            }
            if (z3) {
                C1024a c1024a = this.f5061b.f4984g;
                C1107R1 c1107r1M2390r = C1110S1.m2390r();
                c1107r1M2390r.m2383f(6);
                C1119V1 c1119v1M2407r = C1122W1.m2407r();
                c1119v1M2407r.m2402f(122);
                c1107r1M2390r.m2382e(c1119v1M2407r);
                c1024a.m2219A((C1110S1) c1107r1M2390r.m2513b());
            } else {
                this.f5061b.f4984g.m2222D(C1128Y1.m2409n());
            }
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingClient", "Unable to log.", th);
        }
        synchronized (this.f5061b.f4978a) {
            if (this.f5061b.f4979b != 3 && this.f5061b.f4979b != 0) {
                this.f5061b.m3719t(0);
                this.f5061b.m3720u();
                this.f5060a.m3073a();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC1144d c1136b;
        AbstractC1197q0.m2554f("BillingClient", "Billing service connected.");
        synchronized (this.f5061b.f4978a) {
            try {
                if (this.f5061b.f4979b == 3) {
                    return;
                }
                C1796d c1796d = this.f5061b;
                int i3 = AbstractBinderC1140c.f3130b;
                if (iBinder == null) {
                    c1136b = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                    c1136b = iInterfaceQueryLocalInterface instanceof InterfaceC1144d ? (InterfaceC1144d) iInterfaceQueryLocalInterface : new C1136b(iBinder, "com.android.vending.billing.IInAppBillingService");
                }
                c1796d.f4985h = c1136b;
                C1796d c1796d2 = this.f5061b;
                if (C1796d.m3695m(new Callable() { // from class: m0.s
                    /* JADX WARN: Removed duplicated region for block: B:158:0x0218  */
                    /* JADX WARN: Removed duplicated region for block: B:159:0x021d  */
                    @Override // java.util.concurrent.Callable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object call() {
                        /*
                            Method dump skipped, instruction units count: 721
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p136m0.CallableC1811s.call():java.lang.Object");
                    }
                }, 30000L, new RunnableC0097c(14, this), c1796d2.m3700D(), c1796d2.m3716q()) == null) {
                    C1796d c1796d3 = this.f5061b;
                    C1800h c1800hM3714n = c1796d3.m3714n();
                    c1796d3.m3704H(25, 6, c1800hM3714n);
                    m3735a(c1800hM3714n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z3;
        AbstractC1197q0.m2555g("BillingClient", "Billing service disconnected.");
        try {
            C1796d c1796d = this.f5061b;
            synchronized (c1796d.f4978a) {
                z3 = true;
                if (c1796d.f4979b != 1) {
                    z3 = false;
                }
            }
            if (z3) {
                C1024a c1024a = this.f5061b.f4984g;
                C1107R1 c1107r1M2390r = C1110S1.m2390r();
                c1107r1M2390r.m2383f(6);
                C1119V1 c1119v1M2407r = C1122W1.m2407r();
                c1119v1M2407r.m2402f(121);
                c1107r1M2390r.m2382e(c1119v1M2407r);
                c1024a.m2219A((C1110S1) c1107r1M2390r.m2513b());
            } else {
                this.f5061b.f4984g.m2224F(C1191o2.m2540n());
            }
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingClient", "Unable to log.", th);
        }
        synchronized (this.f5061b.f4978a) {
            try {
                if (this.f5061b.f4979b == 3) {
                    return;
                }
                this.f5061b.m3719t(0);
                this.f5060a.m3073a();
            } finally {
            }
        }
    }
}
