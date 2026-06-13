package m0;

import I1.C0032g;
import I1.C0042q;
import R1.AbstractActivityC0099d;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.google.android.gms.internal.play_billing.A0;
import com.google.android.gms.internal.play_billing.AbstractC0212f1;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.B0;
import com.google.android.gms.internal.play_billing.C0;
import com.google.android.gms.internal.play_billing.C0247r1;
import com.google.android.gms.internal.play_billing.C0261w0;
import com.google.android.gms.internal.play_billing.D0;
import com.google.android.gms.internal.play_billing.EnumC0252t0;
import com.google.android.gms.internal.play_billing.G0;
import com.google.android.gms.internal.play_billing.H0;
import com.google.android.gms.internal.play_billing.InterfaceC0219i;
import com.google.android.gms.internal.play_billing.J0;
import com.google.android.gms.internal.play_billing.RunnableC0258v0;
import com.google.android.gms.internal.play_billing.S1;
import com.google.android.gms.internal.play_billing.U1;
import com.google.android.gms.internal.play_billing.t2;
import com.google.android.gms.internal.play_billing.u2;
import com.google.android.gms.internal.play_billing.v2;
import com.google.android.gms.internal.play_billing.w2;
import com.google.android.gms.internal.play_billing.x2;
import i2.C0369F;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class C extends C0543d {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final Context f4703F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public volatile int f4704G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public volatile InterfaceC0219i f4705H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public volatile ServiceConnectionC0539B f4706I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public volatile C0 f4707J;

    public C(Context context) {
        super(context);
        this.f4704G = 0;
        this.f4703F = context;
    }

    public final /* synthetic */ void L(C0541b c0541b, C0042q c0042q) {
        super.a(c0541b, c0042q);
    }

    public final /* synthetic */ void M(C0042q c0042q, N2.w wVar) {
        super.b(c0042q, wVar);
    }

    public final /* synthetic */ void N(b0.o oVar, C0032g c0032g) {
        super.i(oVar, c0032g);
    }

    public final synchronized boolean O() {
        if (this.f4704G == 2 && this.f4705H != null) {
            if (this.f4706I != null) {
                return true;
            }
        }
        return false;
    }

    public final A0 P(int i3) {
        if (!O()) {
            AbstractC0244q0.g("BillingClientTesting", "Billing Override Service is not ready.");
            Q(106, 28, H.a("Billing Override Service connection is disconnected.", -1));
            return new C0261w0();
        }
        y yVar = new y(i3, this);
        u2 u2Var = new u2();
        u2Var.f3095c = new x2();
        w2 w2Var = new w2(u2Var);
        u2Var.f3094b = w2Var;
        u2Var.f3093a = y.class;
        try {
            yVar.a(u2Var);
            u2Var.f3093a = "billingOverrideService.getBillingOverride";
        } catch (Exception e) {
            C0247r1 c0247r1 = new C0247r1(e);
            AbstractC0212f1 abstractC0212f1 = t2.f3083k;
            v2 v2Var = w2Var.f3106g;
            if (abstractC0212f1.C(v2Var, null, c0247r1)) {
                t2.c(v2Var);
            }
        }
        return w2Var;
    }

    public final void Q(int i3, int i4, C0547h c0547h) {
        S1 s1B = F.b(i3, i4, c0547h);
        Objects.requireNonNull(s1B, "ApiFailure should not be null");
        this.f4762g.A(s1B);
    }

    public final void R(int i3, Consumer consumer, Runnable runnable) {
        C0 c02;
        B0 b02;
        B0 g02;
        A0 a0P = P(i3);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.f4707J == null) {
                    ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                    this.f4707J = scheduledExecutorServiceNewSingleThreadScheduledExecutor instanceof C0 ? (C0) scheduledExecutorServiceNewSingleThreadScheduledExecutor : new G0(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
                }
                c02 = this.f4707J;
            } finally {
            }
        }
        if (!a0P.isDone()) {
            J0 j02 = new J0();
            j02.f2892m = a0P;
            H0 h02 = new H0();
            h02.f2884f = j02;
            j02.f2893n = ((G0) c02).schedule(h02, 28500L, timeUnit);
            a0P.a(h02, EnumC0252t0.f3077f);
            a0P = j02;
        }
        C0.p pVar = new C0.p(this, i3, consumer, runnable);
        synchronized (this) {
            try {
                if (this.f4755D == null) {
                    ExecutorService executorServiceQ = q();
                    if (executorServiceQ instanceof B0) {
                        g02 = (B0) executorServiceQ;
                    } else {
                        g02 = executorServiceQ instanceof ScheduledExecutorService ? new G0((ScheduledExecutorService) executorServiceQ) : new D0(executorServiceQ);
                    }
                    this.f4755D = g02;
                }
                b02 = this.f4755D;
            } finally {
            }
        }
        a0P.a(new RunnableC0258v0(a0P, pVar), b02);
    }

    @Override // m0.C0543d
    public final void a(C0541b c0541b, C0042q c0042q) {
        R(3, new x(2, c0042q), new M1.d(this, c0541b, c0042q, 3));
    }

    @Override // m0.C0543d
    public final void b(C0042q c0042q, N2.w wVar) {
        R(4, new x(c0042q, wVar), new M1.d(this, wVar, c0042q, 2));
    }

    @Override // m0.C0543d
    public final void d() {
        synchronized (this) {
            U1 u1D = F.d(27);
            Objects.requireNonNull(u1D, "ApiSuccess should not be null");
            this.f4762g.C(u1D);
            try {
                try {
                    if (this.f4706I != null && this.f4705H != null) {
                        AbstractC0244q0.f("BillingClientTesting", "Unbinding from Billing Override Service.");
                        this.f4703F.unbindService(this.f4706I);
                        this.f4706I = new ServiceConnectionC0539B(this);
                    }
                    this.f4705H = null;
                    if (this.f4707J != null) {
                        ((D0) this.f4707J).shutdownNow();
                        this.f4707J = null;
                    }
                } catch (RuntimeException e) {
                    AbstractC0244q0.h("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e);
                }
                this.f4704G = 3;
            } catch (Throwable th) {
                this.f4704G = 3;
                throw th;
            }
        }
        super.d();
    }

    @Override // m0.C0543d
    public final C0547h h(AbstractActivityC0099d abstractActivityC0099d, F0.m mVar) {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) P(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            Q(114, 28, H.f4713E);
            AbstractC0244q0.h("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e3) {
            if (e3 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            Q(107, 28, H.f4713E);
            AbstractC0244q0.h("BillingClientTesting", "An error occurred while retrieving billing override.", e3);
        }
        if (iIntValue > 0) {
            C0547h c0547hA = H.a("Billing override value was set by a license tester.", iIntValue);
            Q(105, 2, c0547hA);
            K(c0547hA);
            return c0547hA;
        }
        try {
            return super.h(abstractActivityC0099d, mVar);
        } catch (Exception e4) {
            C0547h c0547h = H.f4721i;
            Q(115, 2, c0547h);
            AbstractC0244q0.h("BillingClientTesting", "An internal error occurred.", e4);
            return c0547h;
        }
    }

    @Override // m0.C0543d
    public final void i(b0.o oVar, C0032g c0032g) {
        R(7, new x(0, c0032g), new M1.d(this, oVar, c0032g, 1));
    }

    @Override // m0.C0543d
    public final void l(C0369F c0369f) {
        synchronized (this) {
            if (O()) {
                AbstractC0244q0.f("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                U1 u1D = F.d(26);
                Objects.requireNonNull(u1D, "ApiSuccess should not be null");
                this.f4762g.C(u1D);
            } else {
                int i3 = 1;
                if (this.f4704G == 1) {
                    AbstractC0244q0.g("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.f4704G == 3) {
                    AbstractC0244q0.g("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    Q(38, 26, H.a("Billing Override Service connection is disconnected.", -1));
                } else {
                    this.f4704G = 1;
                    AbstractC0244q0.f("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.f4706I = new ServiceConnectionC0539B(this);
                    Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                    intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                    List<ResolveInfo> listQueryIntentServices = this.f4703F.getPackageManager().queryIntentServices(intent, 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        i3 = 41;
                    } else {
                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                                AbstractC0244q0.g("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (this.f4703F.bindService(intent2, this.f4706I, 1)) {
                                    AbstractC0244q0.f("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    AbstractC0244q0.g("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i3 = 39;
                        }
                    }
                    this.f4704G = 0;
                    AbstractC0244q0.f("BillingClientTesting", "Billing Override Service unavailable on device.");
                    Q(i3, 26, H.a("Billing Override Service unavailable on device.", 2));
                }
            }
        }
        super.l(c0369f);
    }

    public C(C0548i c0548i, Context context) {
        super(c0548i, context);
        this.f4704G = 0;
        this.f4703F = context;
    }

    public C(C0548i c0548i, Context context, b0.n nVar) {
        super(c0548i, context, nVar);
        this.f4704G = 0;
        this.f4703F = context;
    }

    public C(C0548i c0548i, Context context, b0.n nVar, C0032g c0032g) {
        super(c0548i, context, nVar, c0032g);
        this.f4704G = 0;
        this.f4703F = context;
    }
}
