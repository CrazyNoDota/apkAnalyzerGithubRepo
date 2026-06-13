package m0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import b2.C0184a;
import com.google.android.gms.internal.play_billing.AbstractBinderC0201c;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.C0198b;
import com.google.android.gms.internal.play_billing.InterfaceC0204d;
import com.google.android.gms.internal.play_billing.R1;
import com.google.android.gms.internal.play_billing.S1;
import com.google.android.gms.internal.play_billing.V1;
import com.google.android.gms.internal.play_billing.W1;
import com.google.android.gms.internal.play_billing.Y1;
import com.google.android.gms.internal.play_billing.o2;
import i2.C0369F;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class t implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0369F f4832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0543d f4833b;

    public /* synthetic */ t(C0543d c0543d, C0369F c0369f) {
        this.f4833b = c0543d;
        this.f4832a = c0369f;
    }

    public final void a(C0547h c0547h) {
        synchronized (this.f4833b.f4757a) {
            try {
                if (this.f4833b.f4758b == 3) {
                    return;
                }
                C0369F c0369f = this.f4832a;
                if (c0369f.f3623a) {
                    Log.d("InAppPurchasePlugin", "Tried to call onBillingSetupFinished multiple times.");
                    return;
                }
                c0369f.f3623a = true;
                c0369f.f3624b.a(M0.a.s(c0547h));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z3;
        AbstractC0244q0.g("BillingClient", "Billing service died.");
        try {
            C0543d c0543d = this.f4833b;
            synchronized (c0543d.f4757a) {
                z3 = true;
                if (c0543d.f4758b != 1) {
                    z3 = false;
                }
            }
            if (z3) {
                C0184a c0184a = this.f4833b.f4762g;
                R1 r1R = S1.r();
                r1R.f(6);
                V1 v1R = W1.r();
                v1R.f(122);
                r1R.e(v1R);
                c0184a.A((S1) r1R.b());
            } else {
                this.f4833b.f4762g.D(Y1.n());
            }
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingClient", "Unable to log.", th);
        }
        synchronized (this.f4833b.f4757a) {
            if (this.f4833b.f4758b != 3 && this.f4833b.f4758b != 0) {
                this.f4833b.t(0);
                this.f4833b.u();
                this.f4832a.a();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC0204d c0198b;
        AbstractC0244q0.f("BillingClient", "Billing service connected.");
        synchronized (this.f4833b.f4757a) {
            try {
                if (this.f4833b.f4758b == 3) {
                    return;
                }
                C0543d c0543d = this.f4833b;
                int i3 = AbstractBinderC0201c.f2989b;
                if (iBinder == null) {
                    c0198b = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                    c0198b = iInterfaceQueryLocalInterface instanceof InterfaceC0204d ? (InterfaceC0204d) iInterfaceQueryLocalInterface : new C0198b(iBinder, "com.android.vending.billing.IInAppBillingService");
                }
                c0543d.f4763h = c0198b;
                C0543d c0543d2 = this.f4833b;
                if (C0543d.m(new Callable() { // from class: m0.s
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
                        throw new UnsupportedOperationException("Method not decompiled: m0.s.call():java.lang.Object");
                    }
                }, 30000L, new C0.c(14, this), c0543d2.D(), c0543d2.q()) == null) {
                    C0543d c0543d3 = this.f4833b;
                    C0547h c0547hN = c0543d3.n();
                    c0543d3.H(25, 6, c0547hN);
                    a(c0547hN);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z3;
        AbstractC0244q0.g("BillingClient", "Billing service disconnected.");
        try {
            C0543d c0543d = this.f4833b;
            synchronized (c0543d.f4757a) {
                z3 = true;
                if (c0543d.f4758b != 1) {
                    z3 = false;
                }
            }
            if (z3) {
                C0184a c0184a = this.f4833b.f4762g;
                R1 r1R = S1.r();
                r1R.f(6);
                V1 v1R = W1.r();
                v1R.f(121);
                r1R.e(v1R);
                c0184a.A((S1) r1R.b());
            } else {
                this.f4833b.f4762g.F(o2.n());
            }
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingClient", "Unable to log.", th);
        }
        synchronized (this.f4833b.f4757a) {
            try {
                if (this.f4833b.f4758b == 3) {
                    return;
                }
                this.f4833b.t(0);
                this.f4832a.a();
            } finally {
            }
        }
    }
}
