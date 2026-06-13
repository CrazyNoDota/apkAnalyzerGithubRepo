package p136m0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.google.android.gms.internal.play_billing.AbstractC1154f1;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1065D0;
import com.google.android.gms.internal.play_billing.C1074G0;
import com.google.android.gms.internal.play_billing.C1083J0;
import com.google.android.gms.internal.play_billing.C1110S1;
import com.google.android.gms.internal.play_billing.C1116U1;
import com.google.android.gms.internal.play_billing.C1202r1;
import com.google.android.gms.internal.play_billing.C1211t2;
import com.google.android.gms.internal.play_billing.C1215u2;
import com.google.android.gms.internal.play_billing.C1219v2;
import com.google.android.gms.internal.play_billing.C1221w0;
import com.google.android.gms.internal.play_billing.C1223w2;
import com.google.android.gms.internal.play_billing.C1227x2;
import com.google.android.gms.internal.play_billing.EnumC1209t0;
import com.google.android.gms.internal.play_billing.InterfaceC1164i;
import com.google.android.gms.internal.play_billing.InterfaceExecutorServiceC1059B0;
import com.google.android.gms.internal.play_billing.InterfaceFutureC1056A0;
import com.google.android.gms.internal.play_billing.InterfaceScheduledExecutorServiceC1062C0;
import com.google.android.gms.internal.play_billing.RunnableC1077H0;
import com.google.android.gms.internal.play_billing.RunnableC1217v0;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;
import p009C0.C0110p;
import p021F0.C0178m;
import p033I1.C0294g;
import p033I1.C0304q;
import p047M1.RunnableC0516d;
import p052N2.C0575w;
import p066R1.AbstractActivityC0657d;
import p096b0.C1021n;
import p096b0.C1022o;
import p123i2.C1424F;

/* JADX INFO: renamed from: m0.C */
/* JADX INFO: loaded from: classes.dex */
public final class C1785C extends C1796d {

    /* JADX INFO: renamed from: F */
    public final Context f4920F;

    /* JADX INFO: renamed from: G */
    public volatile int f4921G;

    /* JADX INFO: renamed from: H */
    public volatile InterfaceC1164i f4922H;

    /* JADX INFO: renamed from: I */
    public volatile ServiceConnectionC1784B f4923I;

    /* JADX INFO: renamed from: J */
    public volatile InterfaceScheduledExecutorServiceC1062C0 f4924J;

    public C1785C(Context context) {
        super(context);
        this.f4921G = 0;
        this.f4920F = context;
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ void m3673L(C1794b c1794b, C0304q c0304q) {
        super.mo3680a(c1794b, c0304q);
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ void m3674M(C0304q c0304q, C0575w c0575w) {
        super.mo3681b(c0304q, c0575w);
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ void m3675N(C1022o c1022o, C0294g c0294g) {
        super.mo3684i(c1022o, c0294g);
    }

    /* JADX INFO: renamed from: O */
    public final synchronized boolean m3676O() {
        if (this.f4921G == 2 && this.f4922H != null) {
            if (this.f4923I != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    public final InterfaceFutureC1056A0 m3677P(int i3) {
        if (!m3676O()) {
            AbstractC1197q0.m2555g("BillingClientTesting", "Billing Override Service is not ready.");
            m3678Q(106, 28, AbstractC1790H.m3690a("Billing Override Service connection is disconnected.", -1));
            return new C1221w0();
        }
        C1817y c1817y = new C1817y(i3, this);
        C1215u2 c1215u2 = new C1215u2();
        c1215u2.f3236c = new C1227x2();
        C1223w2 c1223w2 = new C1223w2(c1215u2);
        c1215u2.f3235b = c1223w2;
        c1215u2.f3234a = C1817y.class;
        try {
            c1817y.m3736a(c1215u2);
            c1215u2.f3234a = "billingOverrideService.getBillingOverride";
        } catch (Exception e) {
            C1202r1 c1202r1 = new C1202r1(e);
            AbstractC1154f1 abstractC1154f1 = C1211t2.f3224k;
            C1219v2 c1219v2 = c1223w2.f3247g;
            if (abstractC1154f1.mo2495C(c1219v2, null, c1202r1)) {
                C1211t2.m2584c(c1219v2);
            }
        }
        return c1223w2;
    }

    /* JADX INFO: renamed from: Q */
    public final void m3678Q(int i3, int i4, C1800h c1800h) {
        C1110S1 c1110s1M3687b = AbstractC1788F.m3687b(i3, i4, c1800h);
        Objects.requireNonNull(c1110s1M3687b, "ApiFailure should not be null");
        this.f4984g.m2219A(c1110s1M3687b);
    }

    /* JADX INFO: renamed from: R */
    public final void m3679R(int i3, Consumer consumer, Runnable runnable) {
        InterfaceScheduledExecutorServiceC1062C0 interfaceScheduledExecutorServiceC1062C0;
        InterfaceExecutorServiceC1059B0 interfaceExecutorServiceC1059B0;
        InterfaceExecutorServiceC1059B0 c1074g0;
        InterfaceFutureC1056A0 interfaceFutureC1056A0M3677P = m3677P(i3);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.f4924J == null) {
                    ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                    this.f4924J = scheduledExecutorServiceNewSingleThreadScheduledExecutor instanceof InterfaceScheduledExecutorServiceC1062C0 ? (InterfaceScheduledExecutorServiceC1062C0) scheduledExecutorServiceNewSingleThreadScheduledExecutor : new C1074G0(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
                }
                interfaceScheduledExecutorServiceC1062C0 = this.f4924J;
            } finally {
            }
        }
        if (!interfaceFutureC1056A0M3677P.isDone()) {
            C1083J0 c1083j0 = new C1083J0();
            c1083j0.f3030m = interfaceFutureC1056A0M3677P;
            RunnableC1077H0 runnableC1077H0 = new RunnableC1077H0();
            runnableC1077H0.f3022f = c1083j0;
            c1083j0.f3031n = ((C1074G0) interfaceScheduledExecutorServiceC1062C0).schedule(runnableC1077H0, 28500L, timeUnit);
            interfaceFutureC1056A0M3677P.mo2275a(runnableC1077H0, EnumC1209t0.f3218f);
            interfaceFutureC1056A0M3677P = c1083j0;
        }
        C0110p c0110p = new C0110p(this, i3, consumer, runnable);
        synchronized (this) {
            try {
                if (this.f4976D == null) {
                    ExecutorService executorServiceM3716q = m3716q();
                    if (executorServiceM3716q instanceof InterfaceExecutorServiceC1059B0) {
                        c1074g0 = (InterfaceExecutorServiceC1059B0) executorServiceM3716q;
                    } else {
                        c1074g0 = executorServiceM3716q instanceof ScheduledExecutorService ? new C1074G0((ScheduledExecutorService) executorServiceM3716q) : new C1065D0(executorServiceM3716q);
                    }
                    this.f4976D = c1074g0;
                }
                interfaceExecutorServiceC1059B0 = this.f4976D;
            } finally {
            }
        }
        interfaceFutureC1056A0M3677P.mo2275a(new RunnableC1217v0(interfaceFutureC1056A0M3677P, c0110p), interfaceExecutorServiceC1059B0);
    }

    @Override // p136m0.C1796d
    /* JADX INFO: renamed from: a */
    public final void mo3680a(C1794b c1794b, C0304q c0304q) {
        m3679R(3, new C1816x(2, c0304q), new RunnableC0516d(this, c1794b, c0304q, 3));
    }

    @Override // p136m0.C1796d
    /* JADX INFO: renamed from: b */
    public final void mo3681b(C0304q c0304q, C0575w c0575w) {
        m3679R(4, new C1816x(c0304q, c0575w), new RunnableC0516d(this, c0575w, c0304q, 2));
    }

    @Override // p136m0.C1796d
    /* JADX INFO: renamed from: d */
    public final void mo3682d() {
        synchronized (this) {
            C1116U1 c1116u1M3689d = AbstractC1788F.m3689d(27);
            Objects.requireNonNull(c1116u1M3689d, "ApiSuccess should not be null");
            this.f4984g.m2221C(c1116u1M3689d);
            try {
                try {
                    if (this.f4923I != null && this.f4922H != null) {
                        AbstractC1197q0.m2554f("BillingClientTesting", "Unbinding from Billing Override Service.");
                        this.f4920F.unbindService(this.f4923I);
                        this.f4923I = new ServiceConnectionC1784B(this);
                    }
                    this.f4922H = null;
                    if (this.f4924J != null) {
                        ((C1065D0) this.f4924J).shutdownNow();
                        this.f4924J = null;
                    }
                } catch (RuntimeException e) {
                    AbstractC1197q0.m2556h("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e);
                }
                this.f4921G = 3;
            } catch (Throwable th) {
                this.f4921G = 3;
                throw th;
            }
        }
        super.mo3682d();
    }

    @Override // p136m0.C1796d
    /* JADX INFO: renamed from: h */
    public final C1800h mo3683h(AbstractActivityC0657d abstractActivityC0657d, C0178m c0178m) {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) m3677P(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            m3678Q(114, 28, AbstractC1790H.f4931E);
            AbstractC1197q0.m2556h("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e3) {
            if (e3 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            m3678Q(107, 28, AbstractC1790H.f4931E);
            AbstractC1197q0.m2556h("BillingClientTesting", "An error occurred while retrieving billing override.", e3);
        }
        if (iIntValue > 0) {
            C1800h c1800hM3690a = AbstractC1790H.m3690a("Billing override value was set by a license tester.", iIntValue);
            m3678Q(105, 2, c1800hM3690a);
            m3707K(c1800hM3690a);
            return c1800hM3690a;
        }
        try {
            return super.mo3683h(abstractActivityC0657d, c0178m);
        } catch (Exception e4) {
            C1800h c1800h = AbstractC1790H.f4940i;
            m3678Q(115, 2, c1800h);
            AbstractC1197q0.m2556h("BillingClientTesting", "An internal error occurred.", e4);
            return c1800h;
        }
    }

    @Override // p136m0.C1796d
    /* JADX INFO: renamed from: i */
    public final void mo3684i(C1022o c1022o, C0294g c0294g) {
        m3679R(7, new C1816x(0, c0294g), new RunnableC0516d(this, c1022o, c0294g, 1));
    }

    @Override // p136m0.C1796d
    /* JADX INFO: renamed from: l */
    public final void mo3685l(C1424F c1424f) {
        synchronized (this) {
            if (m3676O()) {
                AbstractC1197q0.m2554f("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                C1116U1 c1116u1M3689d = AbstractC1788F.m3689d(26);
                Objects.requireNonNull(c1116u1M3689d, "ApiSuccess should not be null");
                this.f4984g.m2221C(c1116u1M3689d);
            } else {
                int i3 = 1;
                if (this.f4921G == 1) {
                    AbstractC1197q0.m2555g("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.f4921G == 3) {
                    AbstractC1197q0.m2555g("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    m3678Q(38, 26, AbstractC1790H.m3690a("Billing Override Service connection is disconnected.", -1));
                } else {
                    this.f4921G = 1;
                    AbstractC1197q0.m2554f("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.f4923I = new ServiceConnectionC1784B(this);
                    Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                    intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                    List<ResolveInfo> listQueryIntentServices = this.f4920F.getPackageManager().queryIntentServices(intent, 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        i3 = 41;
                    } else {
                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                                AbstractC1197q0.m2555g("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (this.f4920F.bindService(intent2, this.f4923I, 1)) {
                                    AbstractC1197q0.m2554f("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    AbstractC1197q0.m2555g("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i3 = 39;
                        }
                    }
                    this.f4921G = 0;
                    AbstractC1197q0.m2554f("BillingClientTesting", "Billing Override Service unavailable on device.");
                    m3678Q(i3, 26, AbstractC1790H.m3690a("Billing Override Service unavailable on device.", 2));
                }
            }
        }
        super.mo3685l(c1424f);
    }

    public C1785C(C1801i c1801i, Context context) {
        super(c1801i, context);
        this.f4921G = 0;
        this.f4920F = context;
    }

    public C1785C(C1801i c1801i, Context context, C1021n c1021n) {
        super(c1801i, context, c1021n);
        this.f4921G = 0;
        this.f4920F = context;
    }

    public C1785C(C1801i c1801i, Context context, C1021n c1021n, C0294g c0294g) {
        super(c1801i, context, c1021n, c0294g);
        this.f4921G = 0;
        this.f4920F = context;
    }
}
