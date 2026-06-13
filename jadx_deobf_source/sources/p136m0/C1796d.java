package p136m0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.play_billing.AbstractC1064D;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1055A;
import com.google.android.gms.internal.play_billing.C1107R1;
import com.google.android.gms.internal.play_billing.C1110S1;
import com.google.android.gms.internal.play_billing.C1111T;
import com.google.android.gms.internal.play_billing.C1113T1;
import com.google.android.gms.internal.play_billing.C1116U1;
import com.google.android.gms.internal.play_billing.C1119V1;
import com.google.android.gms.internal.play_billing.C1122W1;
import com.google.android.gms.internal.play_billing.C1136b;
import com.google.android.gms.internal.play_billing.C1139b2;
import com.google.android.gms.internal.play_billing.C1143c2;
import com.google.android.gms.internal.play_billing.C1151e2;
import com.google.android.gms.internal.play_billing.C1159g2;
import com.google.android.gms.internal.play_billing.C1195p2;
import com.google.android.gms.internal.play_billing.C1199q2;
import com.google.android.gms.internal.play_billing.InterfaceC1144d;
import com.google.android.gms.internal.play_billing.InterfaceExecutorServiceC1059B0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import p009C0.RunnableC0104j;
import p018E1.C0158b;
import p033I1.C0294g;
import p033I1.C0304q;
import p043L0.ThreadFactoryC0478a;
import p046M0.AbstractC0511a;
import p052N2.C0575w;
import p066R1.AbstractActivityC0657d;
import p069S1.C0705d;
import p079V1.CallableC0792c;
import p096b0.C1021n;
import p096b0.C1022o;
import p098b2.C1024a;
import p115g2.C1383g;
import p123i2.C1424F;

/* JADX INFO: renamed from: m0.d */
/* JADX INFO: loaded from: classes.dex */
public class C1796d {

    /* JADX INFO: renamed from: A */
    public final C1801i f4973A;

    /* JADX INFO: renamed from: B */
    public final boolean f4974B;

    /* JADX INFO: renamed from: C */
    public ExecutorService f4975C;

    /* JADX INFO: renamed from: D */
    public volatile InterfaceExecutorServiceC1059B0 f4976D;

    /* JADX INFO: renamed from: E */
    public final Long f4977E;

    /* JADX INFO: renamed from: a */
    public final Object f4978a;

    /* JADX INFO: renamed from: b */
    public volatile int f4979b;

    /* JADX INFO: renamed from: c */
    public final String f4980c;

    /* JADX INFO: renamed from: d */
    public final Handler f4981d;

    /* JADX INFO: renamed from: e */
    public volatile C0705d f4982e;

    /* JADX INFO: renamed from: f */
    public final Context f4983f;

    /* JADX INFO: renamed from: g */
    public final C1024a f4984g;

    /* JADX INFO: renamed from: h */
    public volatile InterfaceC1144d f4985h;

    /* JADX INFO: renamed from: i */
    public volatile ServiceConnectionC1812t f4986i;

    /* JADX INFO: renamed from: j */
    public boolean f4987j;

    /* JADX INFO: renamed from: k */
    public boolean f4988k;

    /* JADX INFO: renamed from: l */
    public int f4989l;

    /* JADX INFO: renamed from: m */
    public boolean f4990m;

    /* JADX INFO: renamed from: n */
    public boolean f4991n;

    /* JADX INFO: renamed from: o */
    public boolean f4992o;

    /* JADX INFO: renamed from: p */
    public boolean f4993p;

    /* JADX INFO: renamed from: q */
    public boolean f4994q;

    /* JADX INFO: renamed from: r */
    public boolean f4995r;

    /* JADX INFO: renamed from: s */
    public boolean f4996s;

    /* JADX INFO: renamed from: t */
    public boolean f4997t;

    /* JADX INFO: renamed from: u */
    public boolean f4998u;

    /* JADX INFO: renamed from: v */
    public boolean f4999v;

    /* JADX INFO: renamed from: w */
    public boolean f5000w;

    /* JADX INFO: renamed from: x */
    public boolean f5001x;

    /* JADX INFO: renamed from: y */
    public boolean f5002y;

    /* JADX INFO: renamed from: z */
    public boolean f5003z;

    public C1796d(Context context) {
        this.f4978a = new Object();
        this.f4979b = 0;
        this.f4981d = new Handler(Looper.getMainLooper());
        this.f4989l = 0;
        long jNextLong = new Random().nextLong();
        this.f4977E = Long.valueOf(jNextLong);
        String strM3696p = m3696p();
        this.f4980c = strM3696p;
        this.f4983f = context.getApplicationContext();
        C1139b2 c1139b2M2454r = C1143c2.m2454r();
        c1139b2M2454r.m2515d();
        C1143c2.m2453q((C1143c2) c1139b2M2454r.f3162g, strM3696p);
        String packageName = this.f4983f.getPackageName();
        c1139b2M2454r.m2515d();
        C1143c2.m2452p((C1143c2) c1139b2M2454r.f3162g, packageName);
        c1139b2M2454r.m2515d();
        C1143c2.m2451o((C1143c2) c1139b2M2454r.f3162g, jNextLong);
        this.f4984g = new C1024a(this.f4983f, (C1143c2) c1139b2M2454r.m2513b());
        this.f4983f.getPackageName();
    }

    /* JADX INFO: renamed from: m */
    public static Future m3695m(Callable callable, long j3, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new RunnableC0104j(futureSubmit, 14, runnable), (long) (j3 * 0.95d));
            return futureSubmit;
        } catch (Exception e) {
            AbstractC1197q0.m2556h("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public static String m3696p() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return "7.1.1";
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m3697A(C0304q c0304q, C1800h c1800h, int i3, Exception exc) {
        m3705I(i3, 14, c1800h, AbstractC1788F.m3686a(exc));
        ((C1383g) c0304q.f665g).m3049a(AbstractC0511a.m1034s(c1800h));
    }

    /* JADX INFO: renamed from: B */
    public final void m3698B(C0304q c0304q, C1800h c1800h, int i3, String str, Exception exc) {
        AbstractC1197q0.m2556h("BillingClient", str, exc);
        m3705I(i3, 4, c1800h, AbstractC1788F.m3686a(exc));
        ((C1383g) c0304q.f665g).m3049a(AbstractC0511a.m1034s(c1800h));
    }

    /* JADX INFO: renamed from: C */
    public final void m3699C(C0304q c0304q, C1800h c1800h, int i3, Exception exc) {
        m3705I(i3, 15, c1800h, AbstractC1788F.m3686a(exc));
        c0304q.m754d(c1800h);
    }

    /* JADX INFO: renamed from: D */
    public final Handler m3700D() {
        return Looper.myLooper() == null ? this.f4981d : new Handler(Looper.myLooper());
    }

    /* JADX INFO: renamed from: E */
    public final C1800h m3701E() {
        AbstractC1197q0.m2554f("BillingClient", "Service connection is valid. No need to re-initialize.");
        C1113T1 c1113t1M2397q = C1116U1.m2397q();
        c1113t1M2397q.m2515d();
        C1116U1.m2396p((C1116U1) c1113t1M2397q.f3162g, 6);
        C1195p2 c1195p2M2560o = C1199q2.m2560o();
        c1195p2M2560o.m2515d();
        C1199q2.m2559n((C1199q2) c1195p2M2560o.f3162g);
        c1113t1M2397q.m2515d();
        C1116U1.m2395o((C1116U1) c1113t1M2397q.f3162g, (C1199q2) c1195p2M2560o.m2513b());
        m3718s((C1116U1) c1113t1M2397q.m2513b());
        return AbstractC1790H.f4941j;
    }

    /* JADX INFO: renamed from: F */
    public final void m3702F(C0304q c0304q, C1800h c1800h, int i3, Exception exc) {
        AbstractC1197q0.m2556h("BillingClient", "getBillingConfig got an exception.", exc);
        m3705I(i3, 13, c1800h, AbstractC1788F.m3686a(exc));
        c0304q.m755e(c1800h);
    }

    /* JADX INFO: renamed from: G */
    public final void m3703G(C0304q c0304q, C1800h c1800h, int i3, Exception exc) {
        m3705I(i3, 16, c1800h, AbstractC1788F.m3686a(exc));
        ((C1383g) c0304q.f665g).m3049a(AbstractC0511a.m1034s(c1800h));
    }

    /* JADX INFO: renamed from: H */
    public final void m3704H(int i3, int i4, C1800h c1800h) {
        try {
            m3717r(AbstractC1788F.m3687b(i3, i4, c1800h));
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m3705I(int i3, int i4, C1800h c1800h, String str) {
        try {
            m3717r(AbstractC1788F.m3688c(i3, i4, c1800h, str));
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m3706J(int i3) {
        try {
            m3718s(AbstractC1788F.m3689d(i3));
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m3707K(C1800h c1800h) {
        if (Thread.interrupted()) {
            return;
        }
        this.f4981d.post(new RunnableC0104j(this, 18, c1800h));
    }

    /* JADX INFO: renamed from: a */
    public void mo3680a(C1794b c1794b, C0304q c0304q) {
        if (!m3711g()) {
            C1800h c1800h = AbstractC1790H.f4942k;
            m3704H(2, 3, c1800h);
            c0304q.m753a(c1800h);
            return;
        }
        if (TextUtils.isEmpty(c1794b.f4967a)) {
            AbstractC1197q0.m2555g("BillingClient", "Please provide a valid purchase token.");
            C1800h c1800h2 = AbstractC1790H.f4939h;
            m3704H(26, 3, c1800h2);
            c0304q.m753a(c1800h2);
            return;
        }
        if (!this.f4992o) {
            C1800h c1800h3 = AbstractC1790H.f4933b;
            m3704H(27, 3, c1800h3);
            c0304q.m753a(c1800h3);
        } else if (m3695m(new CallableC1808p(this, c0304q, c1794b, 5), 30000L, new RunnableC0104j(this, 20, c0304q), m3700D(), m3716q()) == null) {
            C1800h c1800hM3714n = m3714n();
            m3704H(25, 3, c1800hM3714n);
            c0304q.m753a(c1800hM3714n);
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo3681b(C0304q c0304q, C0575w c0575w) {
        boolean zM3711g = m3711g();
        C1383g c1383g = (C1383g) c0304q.f665g;
        if (!zM3711g) {
            C1800h c1800h = AbstractC1790H.f4942k;
            m3704H(2, 4, c1800h);
            c1383g.m3049a(AbstractC0511a.m1034s(c1800h));
        } else if (m3695m(new CallableC1808p(this, c0575w, c0304q, 0), 30000L, new RunnableC0104j(this, c0304q, c0575w), m3700D(), m3716q()) == null) {
            C1800h c1800hM3714n = m3714n();
            m3704H(25, 4, c1800hM3714n);
            c1383g.m3049a(AbstractC0511a.m1034s(c1800hM3714n));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3708c(C0304q c0304q) {
        if (!m3711g()) {
            m3699C(c0304q, AbstractC1790H.f4942k, 2, null);
            return;
        }
        if (!this.f5001x) {
            AbstractC1197q0.m2555g("BillingClient", "Current client doesn't support alternative billing only.");
            m3699C(c0304q, AbstractC1790H.f4929C, 66, null);
        } else if (m3695m(new CallableC0792c(this, c0304q, 3), 30000L, new RunnableC0104j(this, 22, c0304q), m3700D(), m3716q()) == null) {
            m3699C(c0304q, m3714n(), 25, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo3682d() {
        /*
            r5 = this;
            r0 = 12
            r5.m3706J(r0)
            java.lang.Object r0 = r5.f4978a
            monitor-enter(r0)
            S1.d r1 = r5.f4982e     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L29
            S1.d r1 = r5.f4982e     // Catch: java.lang.Throwable -> L21
            java.lang.Object r2 = r1.f1720f     // Catch: java.lang.Throwable -> L21
            m0.I r2 = (p136m0.C1791I) r2     // Catch: java.lang.Throwable -> L21
            java.lang.Object r3 = r1.f1716b     // Catch: java.lang.Throwable -> L21
            android.content.Context r3 = (android.content.Context) r3     // Catch: java.lang.Throwable -> L21
            r2.m3692b(r3)     // Catch: java.lang.Throwable -> L21
            java.lang.Object r1 = r1.f1721g     // Catch: java.lang.Throwable -> L21
            m0.I r1 = (p136m0.C1791I) r1     // Catch: java.lang.Throwable -> L21
            r1.m3692b(r3)     // Catch: java.lang.Throwable -> L21
            goto L29
        L21:
            r1 = move-exception
            java.lang.String r2 = "BillingClient"
            java.lang.String r3 = "There was an exception while shutting down broadcast manager while ending connection!"
            com.google.android.gms.internal.play_billing.AbstractC1197q0.m2556h(r2, r3, r1)     // Catch: java.lang.Throwable -> L52
        L29:
            java.lang.String r1 = "BillingClient"
            java.lang.String r2 = "Unbinding from service."
            com.google.android.gms.internal.play_billing.AbstractC1197q0.m2554f(r1, r2)     // Catch: java.lang.Throwable -> L34
            r5.m3720u()     // Catch: java.lang.Throwable -> L34
            goto L3c
        L34:
            r1 = move-exception
            java.lang.String r2 = "BillingClient"
            java.lang.String r3 = "There was an exception while unbinding from the service while ending connection!"
            com.google.android.gms.internal.play_billing.AbstractC1197q0.m2556h(r2, r3, r1)     // Catch: java.lang.Throwable -> L52
        L3c:
            r1 = 3
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L56
            java.util.concurrent.ExecutorService r2 = r5.f4975C     // Catch: java.lang.Throwable -> L4c
            if (r2 == 0) goto L4a
            r2.shutdownNow()     // Catch: java.lang.Throwable -> L4c
            r2 = 0
            r5.f4975C = r2     // Catch: java.lang.Throwable -> L4c
            r5.f4976D = r2     // Catch: java.lang.Throwable -> L4c
        L4a:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L56
            goto L4e
        L4c:
            r2 = move-exception
            goto L54
        L4e:
            r5.m3719t(r1)     // Catch: java.lang.Throwable -> L52
            goto L5f
        L52:
            r1 = move-exception
            goto L66
        L54:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4c
            throw r2     // Catch: java.lang.Throwable -> L56
        L56:
            r2 = move-exception
            java.lang.String r3 = "BillingClient"
            java.lang.String r4 = "There was an exception while shutting down the executor service while ending connection!"
            com.google.android.gms.internal.play_billing.AbstractC1197q0.m2556h(r3, r4, r2)     // Catch: java.lang.Throwable -> L61
            goto L4e
        L5f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L52
            return
        L61:
            r2 = move-exception
            r5.m3719t(r1)     // Catch: java.lang.Throwable -> L52
            throw r2     // Catch: java.lang.Throwable -> L52
        L66:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L52
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p136m0.C1796d.mo3682d():void");
    }

    /* JADX INFO: renamed from: e */
    public final void m3709e(C0304q c0304q) {
        if (!m3711g()) {
            AbstractC1197q0.m2555g("BillingClient", "Service disconnected.");
            C1800h c1800h = AbstractC1790H.f4942k;
            m3704H(2, 13, c1800h);
            c0304q.m755e(c1800h);
            return;
        }
        if (!this.f4998u) {
            AbstractC1197q0.m2555g("BillingClient", "Current client doesn't support get billing config.");
            C1800h c1800h2 = AbstractC1790H.f4956y;
            m3704H(32, 13, c1800h2);
            c0304q.m755e(c1800h2);
            return;
        }
        if (m3695m(new CallableC0792c(this, c0304q, 2), 30000L, new RunnableC0104j(this, 21, c0304q), m3700D(), m3716q()) == null) {
            C1800h c1800hM3714n = m3714n();
            m3704H(25, 13, c1800hM3714n);
            c0304q.m755e(c1800hM3714n);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3710f(C0304q c0304q) {
        if (!m3711g()) {
            m3697A(c0304q, AbstractC1790H.f4942k, 2, null);
            return;
        }
        if (!this.f5001x) {
            AbstractC1197q0.m2555g("BillingClient", "Current client doesn't support alternative billing only.");
            m3697A(c0304q, AbstractC1790H.f4929C, 66, null);
        } else if (m3695m(new CallableC0792c(this, c0304q, 1), 30000L, new RunnableC0104j(this, 13, c0304q), m3700D(), m3716q()) == null) {
            m3697A(c0304q, m3714n(), 25, null);
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3711g() {
        boolean z3;
        synchronized (this.f4978a) {
            try {
                z3 = false;
                if (this.f4979b == 2 && this.f4985h != null && this.f4986i != null) {
                    z3 = true;
                }
            } finally {
            }
        }
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p136m0.C1800h mo3683h(p066R1.AbstractActivityC0657d r27, final p021F0.C0178m r28) {
        /*
            Method dump skipped, instruction units count: 1760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p136m0.C1796d.mo3683h(R1.d, F0.m):m0.h");
    }

    /* JADX INFO: renamed from: i */
    public void mo3684i(C1022o c1022o, C0294g c0294g) {
        if (!m3711g()) {
            C1800h c1800h = AbstractC1790H.f4942k;
            m3704H(2, 7, c1800h);
            c0294g.m744a(c1800h, new ArrayList());
        } else {
            if (!this.f4997t) {
                AbstractC1197q0.m2555g("BillingClient", "Querying product details is not supported.");
                C1800h c1800h2 = AbstractC1790H.f4951t;
                m3704H(20, 7, c1800h2);
                c0294g.m744a(c1800h2, new ArrayList());
                return;
            }
            if (m3695m(new CallableC1808p(this, c1022o, c0294g, 1), 30000L, new RunnableC0104j(this, 17, c0294g), m3700D(), m3716q()) == null) {
                C1800h c1800hM3714n = m3714n();
                m3704H(25, 7, c1800hM3714n);
                c0294g.m744a(c1800hM3714n, new ArrayList());
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3712j(C0304q c0304q, C0575w c0575w) {
        int i3 = 2;
        if (!m3711g()) {
            C1800h c1800h = AbstractC1790H.f4942k;
            m3704H(2, 9, c1800h);
            C1055A c1055a = AbstractC1064D.f3000g;
            c0304q.m757h(c1800h, C1111T.f3066j);
            return;
        }
        String str = c0575w.f1328b;
        if (TextUtils.isEmpty(str)) {
            AbstractC1197q0.m2555g("BillingClient", "Please provide a valid product type.");
            C1800h c1800h2 = AbstractC1790H.f4937f;
            m3704H(50, 9, c1800h2);
            C1055A c1055a2 = AbstractC1064D.f3000g;
            c0304q.m757h(c1800h2, C1111T.f3066j);
            return;
        }
        if (m3695m(new CallableC1808p(this, str, c0304q, i3), 30000L, new RunnableC0104j(this, 12, c0304q), m3700D(), m3716q()) == null) {
            C1800h c1800hM3714n = m3714n();
            m3704H(25, 9, c1800hM3714n);
            C1055A c1055a3 = AbstractC1064D.f3000g;
            c0304q.m757h(c1800hM3714n, C1111T.f3066j);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3713k(final AbstractActivityC0657d abstractActivityC0657d, final C0304q c0304q) {
        if (abstractActivityC0657d == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        if (!m3711g()) {
            m3704H(2, 16, AbstractC1790H.f4942k);
            return;
        }
        if (!this.f5001x) {
            AbstractC1197q0.m2555g("BillingClient", "Current Play Store version doesn't support alternative billing only.");
            m3704H(66, 16, AbstractC1790H.f4929C);
            return;
        }
        Handler handler = this.f4981d;
        final ResultReceiverC1810r resultReceiverC1810r = new ResultReceiverC1810r(this, handler, c0304q);
        if (m3695m(new Callable() { // from class: m0.J
            @Override // java.util.concurrent.Callable
            public final Object call() {
                InterfaceC1144d interfaceC1144d;
                C1796d c1796d = this.f4961a;
                C0304q c0304q2 = c0304q;
                AbstractActivityC0657d abstractActivityC0657d2 = abstractActivityC0657d;
                ResultReceiverC1810r resultReceiverC1810r2 = resultReceiverC1810r;
                c1796d.getClass();
                try {
                    synchronized (c1796d.f4978a) {
                        interfaceC1144d = c1796d.f4985h;
                    }
                    if (interfaceC1144d == null) {
                        c1796d.m3703G(c0304q2, AbstractC1790H.f4942k, 119, null);
                    } else {
                        String packageName = c1796d.f4983f.getPackageName();
                        String str = c1796d.f4980c;
                        long jLongValue = c1796d.f4977E.longValue();
                        int i3 = AbstractC1197q0.f3199a;
                        Bundle bundle = new Bundle();
                        AbstractC1197q0.m2550b(bundle, str, jLongValue);
                        ((C1136b) interfaceC1144d).m2428n(packageName, bundle, new BinderC1814v(new WeakReference(abstractActivityC0657d2), resultReceiverC1810r2));
                    }
                } catch (DeadObjectException e) {
                    c1796d.m3703G(c0304q2, AbstractC1790H.f4942k, 74, e);
                } catch (Exception e3) {
                    c1796d.m3703G(c0304q2, AbstractC1790H.f4940i, 74, e3);
                }
                return null;
            }
        }, 30000L, new RunnableC0104j(this, 19, c0304q), handler, m3716q()) == null) {
            m3704H(25, 16, m3714n());
        } else {
            C1800h c1800h = AbstractC1790H.f4932a;
        }
    }

    /* JADX INFO: renamed from: l */
    public void mo3685l(C1424F c1424f) {
        C1800h c1800hM3701E;
        synchronized (this.f4978a) {
            try {
                if (m3711g()) {
                    c1800hM3701E = m3701E();
                } else if (this.f4979b == 1) {
                    AbstractC1197q0.m2555g("BillingClient", "Client is already in the process of connecting to billing service.");
                    c1800hM3701E = AbstractC1790H.f4936e;
                    m3704H(37, 6, c1800hM3701E);
                } else if (this.f4979b == 3) {
                    AbstractC1197q0.m2555g("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    c1800hM3701E = AbstractC1790H.f4942k;
                    m3704H(38, 6, c1800hM3701E);
                } else {
                    m3719t(1);
                    m3720u();
                    AbstractC1197q0.m2554f("BillingClient", "Starting in-app billing setup.");
                    this.f4986i = new ServiceConnectionC1812t(this, c1424f);
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> listQueryIntentServices = this.f4983f.getPackageManager().queryIntentServices(intent, 0);
                    int i3 = 41;
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        m3719t(0);
                        AbstractC1197q0.m2554f("BillingClient", "Billing service unavailable on device.");
                        c1800hM3701E = AbstractC1790H.f4934c;
                        m3704H(i3, 6, c1800hM3701E);
                    } else {
                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                        i3 = 40;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                AbstractC1197q0.m2555g("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.f4980c);
                                synchronized (this.f4978a) {
                                    try {
                                        if (this.f4979b == 2) {
                                            c1800hM3701E = m3701E();
                                        } else if (this.f4979b != 1) {
                                            AbstractC1197q0.m2555g("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                            c1800hM3701E = AbstractC1790H.f4942k;
                                            m3704H(117, 6, c1800hM3701E);
                                        } else {
                                            ServiceConnectionC1812t serviceConnectionC1812t = this.f4986i;
                                            if (this.f4983f.bindService(intent2, serviceConnectionC1812t, 1)) {
                                                AbstractC1197q0.m2554f("BillingClient", "Service was bonded successfully.");
                                                c1800hM3701E = null;
                                            } else {
                                                AbstractC1197q0.m2555g("BillingClient", "Connection to Billing service is blocked.");
                                                i3 = 39;
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            }
                        } else {
                            AbstractC1197q0.m2555g("BillingClient", "The device doesn't have valid Play Store.");
                        }
                        m3719t(0);
                        AbstractC1197q0.m2554f("BillingClient", "Billing service unavailable on device.");
                        c1800hM3701E = AbstractC1790H.f4934c;
                        m3704H(i3, 6, c1800hM3701E);
                    }
                }
            } finally {
            }
        }
        if (c1800hM3701E != null) {
            if (c1424f.f3785a) {
                Log.d("InAppPurchasePlugin", "Tried to call onBillingSetupFinished multiple times.");
                return;
            }
            c1424f.f3785a = true;
            c1424f.f3786b.m3049a(AbstractC0511a.m1034s(c1800hM3701E));
        }
    }

    /* JADX INFO: renamed from: n */
    public final C1800h m3714n() {
        C1800h c1800h;
        int i3 = 0;
        int[] iArr = {0, 3};
        synchronized (this.f4978a) {
            while (true) {
                if (i3 >= 2) {
                    c1800h = AbstractC1790H.f4940i;
                    break;
                }
                if (this.f4979b == iArr[i3]) {
                    c1800h = AbstractC1790H.f4942k;
                    break;
                }
                i3++;
            }
        }
        return c1800h;
    }

    /* JADX INFO: renamed from: o */
    public final void m3715o() {
        if (TextUtils.isEmpty(null)) {
            this.f4983f.getPackageName();
        }
    }

    /* JADX INFO: renamed from: q */
    public final synchronized ExecutorService m3716q() {
        try {
            if (this.f4975C == null) {
                this.f4975C = Executors.newFixedThreadPool(AbstractC1197q0.f3199a, new ThreadFactoryC0478a());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f4975C;
    }

    /* JADX INFO: renamed from: r */
    public final void m3717r(C1110S1 c1110s1) {
        try {
            this.f4984g.m2220B(c1110s1, this.f4989l);
        } catch (Throwable th) {
            AbstractC1197q0.m2556h("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m3718s(C1116U1 c1116u1) {
        try {
            C1024a c1024a = this.f4984g;
            int i3 = this.f4989l;
            c1024a.getClass();
            try {
                C1139b2 c1139b2 = (C1139b2) ((C1143c2) c1024a.f2902g).m2523g();
                c1139b2.m2515d();
                C1143c2.m2450n((C1143c2) c1139b2.f3162g, i3);
                c1024a.f2902g = (C1143c2) c1139b2.m2513b();
                c1024a.m2221C(c1116u1);
            } catch (Throwable th) {
                AbstractC1197q0.m2556h("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            AbstractC1197q0.m2556h("BillingClient", "Unable to log.", th2);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m3719t(int i3) {
        synchronized (this.f4978a) {
            try {
                if (this.f4979b == 3) {
                    return;
                }
                int i4 = this.f4979b;
                AbstractC1197q0.m2554f("BillingClient", "Setting clientState from " + (i4 != 0 ? i4 != 1 ? i4 != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i3 != 0 ? i3 != 1 ? i3 != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
                this.f4979b = i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public final void m3720u() {
        synchronized (this.f4978a) {
            if (this.f4986i != null) {
                try {
                    this.f4983f.unbindService(this.f4986i);
                } catch (Throwable th) {
                    try {
                        AbstractC1197q0.m2556h("BillingClient", "There was an exception while unbinding service!", th);
                        this.f4985h = null;
                        this.f4986i = null;
                    } finally {
                        this.f4985h = null;
                        this.f4986i = null;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final C0158b m3721v(C1800h c1800h, int i3, String str, Exception exc) {
        AbstractC1197q0.m2556h("BillingClient", str, exc);
        m3705I(i3, 7, c1800h, AbstractC1788F.m3686a(exc));
        return new C0158b(c1800h.f5011a, c1800h.f5012b, new ArrayList());
    }

    /* JADX INFO: renamed from: w */
    public final C1815w m3722w(C1800h c1800h, int i3, String str, Exception exc) {
        AbstractC1197q0.m2556h("BillingClient", str, exc);
        m3705I(i3, 11, c1800h, AbstractC1788F.m3686a(exc));
        return new C1815w(c1800h, null);
    }

    /* JADX INFO: renamed from: x */
    public final C1815w m3723x(C1800h c1800h, int i3, String str, Exception exc) {
        m3705I(i3, 9, c1800h, AbstractC1788F.m3686a(exc));
        AbstractC1197q0.m2556h("BillingClient", str, exc);
        return new C1815w(c1800h, null);
    }

    /* JADX INFO: renamed from: y */
    public final void m3724y(int i3, int i4, C1800h c1800h) {
        C1116U1 c1116u1 = null;
        C1110S1 c1110s1 = null;
        if (c1800h.f5011a == 0) {
            int i5 = AbstractC1788F.f4925a;
            try {
                C1113T1 c1113t1M2397q = C1116U1.m2397q();
                c1113t1M2397q.m2515d();
                C1116U1.m2396p((C1116U1) c1113t1M2397q.f3162g, 5);
                C1151e2 c1151e2M2511o = C1159g2.m2511o();
                c1151e2M2511o.m2515d();
                C1159g2.m2510n((C1159g2) c1151e2M2511o.f3162g, i4);
                C1159g2 c1159g2 = (C1159g2) c1151e2M2511o.m2513b();
                c1113t1M2397q.m2515d();
                C1116U1.m2394n((C1116U1) c1113t1M2397q.f3162g, c1159g2);
                c1116u1 = (C1116U1) c1113t1M2397q.m2513b();
            } catch (Exception e) {
                AbstractC1197q0.m2556h("BillingLogger", "Unable to create logging payload", e);
            }
            m3718s(c1116u1);
            return;
        }
        int i6 = AbstractC1788F.f4925a;
        try {
            C1107R1 c1107r1M2390r = C1110S1.m2390r();
            C1119V1 c1119v1M2407r = C1122W1.m2407r();
            c1119v1M2407r.m2401e(c1800h.f5011a);
            String str = c1800h.f5012b;
            c1119v1M2407r.m2515d();
            C1122W1.m2404o((C1122W1) c1119v1M2407r.f3162g, str);
            c1119v1M2407r.m2402f(i3);
            c1107r1M2390r.m2382e(c1119v1M2407r);
            c1107r1M2390r.m2383f(5);
            C1151e2 c1151e2M2511o2 = C1159g2.m2511o();
            c1151e2M2511o2.m2515d();
            C1159g2.m2510n((C1159g2) c1151e2M2511o2.f3162g, i4);
            C1159g2 c1159g22 = (C1159g2) c1151e2M2511o2.m2513b();
            c1107r1M2390r.m2515d();
            C1110S1.m2388p((C1110S1) c1107r1M2390r.f3162g, c1159g22);
            c1110s1 = (C1110S1) c1107r1M2390r.m2513b();
        } catch (Exception e3) {
            AbstractC1197q0.m2556h("BillingLogger", "Unable to create logging payload", e3);
        }
        m3717r(c1110s1);
    }

    /* JADX INFO: renamed from: z */
    public final void m3725z(C0304q c0304q, C1800h c1800h, int i3, Exception exc) {
        AbstractC1197q0.m2556h("BillingClient", "Error in acknowledge purchase!", exc);
        m3705I(i3, 3, c1800h, AbstractC1788F.m3686a(exc));
        c0304q.m753a(c1800h);
    }

    public C1796d(C1801i c1801i, Context context) {
        this.f4978a = new Object();
        this.f4979b = 0;
        this.f4981d = new Handler(Looper.getMainLooper());
        this.f4989l = 0;
        long jNextLong = new Random().nextLong();
        this.f4977E = Long.valueOf(jNextLong);
        this.f4980c = m3696p();
        this.f4983f = context.getApplicationContext();
        C1139b2 c1139b2M2454r = C1143c2.m2454r();
        String strM3696p = m3696p();
        c1139b2M2454r.m2515d();
        C1143c2.m2453q((C1143c2) c1139b2M2454r.f3162g, strM3696p);
        String packageName = this.f4983f.getPackageName();
        c1139b2M2454r.m2515d();
        C1143c2.m2452p((C1143c2) c1139b2M2454r.f3162g, packageName);
        c1139b2M2454r.m2515d();
        C1143c2.m2451o((C1143c2) c1139b2M2454r.f3162g, jNextLong);
        this.f4984g = new C1024a(this.f4983f, (C1143c2) c1139b2M2454r.m2513b());
        AbstractC1197q0.m2555g("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f4982e = new C0705d(this.f4983f, null, null, this.f4984g);
        this.f4973A = c1801i;
        this.f4983f.getPackageName();
    }

    public C1796d(C1801i c1801i, Context context, C1021n c1021n) {
        String strM3696p = m3696p();
        this.f4978a = new Object();
        this.f4979b = 0;
        this.f4981d = new Handler(Looper.getMainLooper());
        this.f4989l = 0;
        long jNextLong = new Random().nextLong();
        this.f4977E = Long.valueOf(jNextLong);
        this.f4980c = strM3696p;
        this.f4983f = context.getApplicationContext();
        C1139b2 c1139b2M2454r = C1143c2.m2454r();
        c1139b2M2454r.m2515d();
        C1143c2.m2453q((C1143c2) c1139b2M2454r.f3162g, strM3696p);
        String packageName = this.f4983f.getPackageName();
        c1139b2M2454r.m2515d();
        C1143c2.m2452p((C1143c2) c1139b2M2454r.f3162g, packageName);
        c1139b2M2454r.m2515d();
        C1143c2.m2451o((C1143c2) c1139b2M2454r.f3162g, jNextLong);
        this.f4984g = new C1024a(this.f4983f, (C1143c2) c1139b2M2454r.m2513b());
        if (c1021n == null) {
            AbstractC1197q0.m2555g("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f4982e = new C0705d(this.f4983f, c1021n, null, this.f4984g);
        this.f4973A = c1801i;
        this.f4974B = false;
        this.f4983f.getPackageName();
    }

    public C1796d(C1801i c1801i, Context context, C1021n c1021n, C0294g c0294g) {
        String strM3696p = m3696p();
        this.f4978a = new Object();
        this.f4979b = 0;
        this.f4981d = new Handler(Looper.getMainLooper());
        this.f4989l = 0;
        long jNextLong = new Random().nextLong();
        this.f4977E = Long.valueOf(jNextLong);
        this.f4980c = strM3696p;
        this.f4983f = context.getApplicationContext();
        C1139b2 c1139b2M2454r = C1143c2.m2454r();
        c1139b2M2454r.m2515d();
        C1143c2.m2453q((C1143c2) c1139b2M2454r.f3162g, strM3696p);
        String packageName = this.f4983f.getPackageName();
        c1139b2M2454r.m2515d();
        C1143c2.m2452p((C1143c2) c1139b2M2454r.f3162g, packageName);
        c1139b2M2454r.m2515d();
        C1143c2.m2451o((C1143c2) c1139b2M2454r.f3162g, jNextLong);
        this.f4984g = new C1024a(this.f4983f, (C1143c2) c1139b2M2454r.m2513b());
        if (c1021n == null) {
            AbstractC1197q0.m2555g("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f4982e = new C0705d(this.f4983f, c1021n, c0294g, this.f4984g);
        this.f4973A = c1801i;
        this.f4974B = c0294g != null;
    }
}
