package m0;

import I1.C0032g;
import I1.C0042q;
import R1.AbstractActivityC0099d;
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
import b2.C0184a;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.B0;
import com.google.android.gms.internal.play_billing.C0198b;
import com.google.android.gms.internal.play_billing.InterfaceC0204d;
import com.google.android.gms.internal.play_billing.R1;
import com.google.android.gms.internal.play_billing.S1;
import com.google.android.gms.internal.play_billing.T;
import com.google.android.gms.internal.play_billing.T1;
import com.google.android.gms.internal.play_billing.U1;
import com.google.android.gms.internal.play_billing.V1;
import com.google.android.gms.internal.play_billing.W1;
import com.google.android.gms.internal.play_billing.b2;
import com.google.android.gms.internal.play_billing.c2;
import com.google.android.gms.internal.play_billing.e2;
import com.google.android.gms.internal.play_billing.g2;
import com.google.android.gms.internal.play_billing.p2;
import com.google.android.gms.internal.play_billing.q2;
import g2.C0340g;
import i2.C0369F;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: m0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0543d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C0548i f4752A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f4753B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ExecutorService f4754C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public volatile B0 f4755D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Long f4756E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f4758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f4760d;
    public volatile S1.d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f4761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0184a f4762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile InterfaceC0204d f4763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile t f4764i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4767l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4768m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4769n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4770o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4771p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4772q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4773r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4774s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4775t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4776u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4777v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4778x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4779y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4780z;

    public C0543d(Context context) {
        this.f4757a = new Object();
        this.f4758b = 0;
        this.f4760d = new Handler(Looper.getMainLooper());
        this.f4767l = 0;
        long jNextLong = new Random().nextLong();
        this.f4756E = Long.valueOf(jNextLong);
        String strP = p();
        this.f4759c = strP;
        this.f4761f = context.getApplicationContext();
        b2 b2VarR = c2.r();
        b2VarR.d();
        c2.q((c2) b2VarR.f3021g, strP);
        String packageName = this.f4761f.getPackageName();
        b2VarR.d();
        c2.p((c2) b2VarR.f3021g, packageName);
        b2VarR.d();
        c2.o((c2) b2VarR.f3021g, jNextLong);
        this.f4762g = new C0184a(this.f4761f, (c2) b2VarR.b());
        this.f4761f.getPackageName();
    }

    public static Future m(Callable callable, long j3, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new C0.j(futureSubmit, 14, runnable), (long) (j3 * 0.95d));
            return futureSubmit;
        } catch (Exception e) {
            AbstractC0244q0.h("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static String p() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return "7.1.1";
        }
    }

    public final void A(C0042q c0042q, C0547h c0547h, int i3, Exception exc) {
        I(i3, 14, c0547h, F.a(exc));
        ((C0340g) c0042q.f627g).a(M0.a.s(c0547h));
    }

    public final void B(C0042q c0042q, C0547h c0547h, int i3, String str, Exception exc) {
        AbstractC0244q0.h("BillingClient", str, exc);
        I(i3, 4, c0547h, F.a(exc));
        ((C0340g) c0042q.f627g).a(M0.a.s(c0547h));
    }

    public final void C(C0042q c0042q, C0547h c0547h, int i3, Exception exc) {
        I(i3, 15, c0547h, F.a(exc));
        c0042q.d(c0547h);
    }

    public final Handler D() {
        return Looper.myLooper() == null ? this.f4760d : new Handler(Looper.myLooper());
    }

    public final C0547h E() {
        AbstractC0244q0.f("BillingClient", "Service connection is valid. No need to re-initialize.");
        T1 t1Q = U1.q();
        t1Q.d();
        U1.p((U1) t1Q.f3021g, 6);
        p2 p2VarO = q2.o();
        p2VarO.d();
        q2.n((q2) p2VarO.f3021g);
        t1Q.d();
        U1.o((U1) t1Q.f3021g, (q2) p2VarO.b());
        s((U1) t1Q.b());
        return H.f4722j;
    }

    public final void F(C0042q c0042q, C0547h c0547h, int i3, Exception exc) {
        AbstractC0244q0.h("BillingClient", "getBillingConfig got an exception.", exc);
        I(i3, 13, c0547h, F.a(exc));
        c0042q.e(c0547h);
    }

    public final void G(C0042q c0042q, C0547h c0547h, int i3, Exception exc) {
        I(i3, 16, c0547h, F.a(exc));
        ((C0340g) c0042q.f627g).a(M0.a.s(c0547h));
    }

    public final void H(int i3, int i4, C0547h c0547h) {
        try {
            r(F.b(i3, i4, c0547h));
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingClient", "Unable to log.", th);
        }
    }

    public final void I(int i3, int i4, C0547h c0547h, String str) {
        try {
            r(F.c(i3, i4, c0547h, str));
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingClient", "Unable to log.", th);
        }
    }

    public final void J(int i3) {
        try {
            s(F.d(i3));
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingClient", "Unable to log.", th);
        }
    }

    public final void K(C0547h c0547h) {
        if (Thread.interrupted()) {
            return;
        }
        this.f4760d.post(new C0.j(this, 18, c0547h));
    }

    public void a(C0541b c0541b, C0042q c0042q) {
        if (!g()) {
            C0547h c0547h = H.f4723k;
            H(2, 3, c0547h);
            c0042q.a(c0547h);
            return;
        }
        if (TextUtils.isEmpty(c0541b.f4747a)) {
            AbstractC0244q0.g("BillingClient", "Please provide a valid purchase token.");
            C0547h c0547h2 = H.f4720h;
            H(26, 3, c0547h2);
            c0042q.a(c0547h2);
            return;
        }
        if (!this.f4770o) {
            C0547h c0547h3 = H.f4715b;
            H(27, 3, c0547h3);
            c0042q.a(c0547h3);
        } else if (m(new p(this, c0042q, c0541b, 5), 30000L, new C0.j(this, 20, c0042q), D(), q()) == null) {
            C0547h c0547hN = n();
            H(25, 3, c0547hN);
            c0042q.a(c0547hN);
        }
    }

    public void b(C0042q c0042q, N2.w wVar) {
        boolean zG = g();
        C0340g c0340g = (C0340g) c0042q.f627g;
        if (!zG) {
            C0547h c0547h = H.f4723k;
            H(2, 4, c0547h);
            c0340g.a(M0.a.s(c0547h));
        } else if (m(new p(this, wVar, c0042q, 0), 30000L, new C0.j(this, c0042q, wVar), D(), q()) == null) {
            C0547h c0547hN = n();
            H(25, 4, c0547hN);
            c0340g.a(M0.a.s(c0547hN));
        }
    }

    public final void c(C0042q c0042q) {
        if (!g()) {
            C(c0042q, H.f4723k, 2, null);
            return;
        }
        if (!this.f4778x) {
            AbstractC0244q0.g("BillingClient", "Current client doesn't support alternative billing only.");
            C(c0042q, H.f4711C, 66, null);
        } else if (m(new V1.c(this, c0042q, 3), 30000L, new C0.j(this, 22, c0042q), D(), q()) == null) {
            C(c0042q, n(), 25, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d() {
        /*
            r5 = this;
            r0 = 12
            r5.J(r0)
            java.lang.Object r0 = r5.f4757a
            monitor-enter(r0)
            S1.d r1 = r5.e     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L29
            S1.d r1 = r5.e     // Catch: java.lang.Throwable -> L21
            java.lang.Object r2 = r1.f1647f     // Catch: java.lang.Throwable -> L21
            m0.I r2 = (m0.I) r2     // Catch: java.lang.Throwable -> L21
            java.lang.Object r3 = r1.f1644b     // Catch: java.lang.Throwable -> L21
            android.content.Context r3 = (android.content.Context) r3     // Catch: java.lang.Throwable -> L21
            r2.b(r3)     // Catch: java.lang.Throwable -> L21
            java.lang.Object r1 = r1.f1648g     // Catch: java.lang.Throwable -> L21
            m0.I r1 = (m0.I) r1     // Catch: java.lang.Throwable -> L21
            r1.b(r3)     // Catch: java.lang.Throwable -> L21
            goto L29
        L21:
            r1 = move-exception
            java.lang.String r2 = "BillingClient"
            java.lang.String r3 = "There was an exception while shutting down broadcast manager while ending connection!"
            com.google.android.gms.internal.play_billing.AbstractC0244q0.h(r2, r3, r1)     // Catch: java.lang.Throwable -> L52
        L29:
            java.lang.String r1 = "BillingClient"
            java.lang.String r2 = "Unbinding from service."
            com.google.android.gms.internal.play_billing.AbstractC0244q0.f(r1, r2)     // Catch: java.lang.Throwable -> L34
            r5.u()     // Catch: java.lang.Throwable -> L34
            goto L3c
        L34:
            r1 = move-exception
            java.lang.String r2 = "BillingClient"
            java.lang.String r3 = "There was an exception while unbinding from the service while ending connection!"
            com.google.android.gms.internal.play_billing.AbstractC0244q0.h(r2, r3, r1)     // Catch: java.lang.Throwable -> L52
        L3c:
            r1 = 3
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L56
            java.util.concurrent.ExecutorService r2 = r5.f4754C     // Catch: java.lang.Throwable -> L4c
            if (r2 == 0) goto L4a
            r2.shutdownNow()     // Catch: java.lang.Throwable -> L4c
            r2 = 0
            r5.f4754C = r2     // Catch: java.lang.Throwable -> L4c
            r5.f4755D = r2     // Catch: java.lang.Throwable -> L4c
        L4a:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L56
            goto L4e
        L4c:
            r2 = move-exception
            goto L54
        L4e:
            r5.t(r1)     // Catch: java.lang.Throwable -> L52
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
            com.google.android.gms.internal.play_billing.AbstractC0244q0.h(r3, r4, r2)     // Catch: java.lang.Throwable -> L61
            goto L4e
        L5f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L52
            return
        L61:
            r2 = move-exception
            r5.t(r1)     // Catch: java.lang.Throwable -> L52
            throw r2     // Catch: java.lang.Throwable -> L52
        L66:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L52
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.C0543d.d():void");
    }

    public final void e(C0042q c0042q) {
        if (!g()) {
            AbstractC0244q0.g("BillingClient", "Service disconnected.");
            C0547h c0547h = H.f4723k;
            H(2, 13, c0547h);
            c0042q.e(c0547h);
            return;
        }
        if (!this.f4776u) {
            AbstractC0244q0.g("BillingClient", "Current client doesn't support get billing config.");
            C0547h c0547h2 = H.f4736y;
            H(32, 13, c0547h2);
            c0042q.e(c0547h2);
            return;
        }
        if (m(new V1.c(this, c0042q, 2), 30000L, new C0.j(this, 21, c0042q), D(), q()) == null) {
            C0547h c0547hN = n();
            H(25, 13, c0547hN);
            c0042q.e(c0547hN);
        }
    }

    public final void f(C0042q c0042q) {
        if (!g()) {
            A(c0042q, H.f4723k, 2, null);
            return;
        }
        if (!this.f4778x) {
            AbstractC0244q0.g("BillingClient", "Current client doesn't support alternative billing only.");
            A(c0042q, H.f4711C, 66, null);
        } else if (m(new V1.c(this, c0042q, 1), 30000L, new C0.j(this, 13, c0042q), D(), q()) == null) {
            A(c0042q, n(), 25, null);
        }
    }

    public final boolean g() {
        boolean z3;
        synchronized (this.f4757a) {
            try {
                z3 = false;
                if (this.f4758b == 2 && this.f4763h != null && this.f4764i != null) {
                    z3 = true;
                }
            } finally {
            }
        }
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public m0.C0547h h(R1.AbstractActivityC0099d r27, final F0.m r28) {
        /*
            Method dump skipped, instruction units count: 1760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.C0543d.h(R1.d, F0.m):m0.h");
    }

    public void i(b0.o oVar, C0032g c0032g) {
        if (!g()) {
            C0547h c0547h = H.f4723k;
            H(2, 7, c0547h);
            c0032g.a(c0547h, new ArrayList());
        } else {
            if (!this.f4775t) {
                AbstractC0244q0.g("BillingClient", "Querying product details is not supported.");
                C0547h c0547h2 = H.f4732t;
                H(20, 7, c0547h2);
                c0032g.a(c0547h2, new ArrayList());
                return;
            }
            if (m(new p(this, oVar, c0032g, 1), 30000L, new C0.j(this, 17, c0032g), D(), q()) == null) {
                C0547h c0547hN = n();
                H(25, 7, c0547hN);
                c0032g.a(c0547hN, new ArrayList());
            }
        }
    }

    public final void j(C0042q c0042q, N2.w wVar) {
        int i3 = 2;
        if (!g()) {
            C0547h c0547h = H.f4723k;
            H(2, 9, c0547h);
            com.google.android.gms.internal.play_billing.A a3 = com.google.android.gms.internal.play_billing.D.f2862g;
            c0042q.h(c0547h, T.f2926j);
            return;
        }
        String str = wVar.f1276b;
        if (TextUtils.isEmpty(str)) {
            AbstractC0244q0.g("BillingClient", "Please provide a valid product type.");
            C0547h c0547h2 = H.f4718f;
            H(50, 9, c0547h2);
            com.google.android.gms.internal.play_billing.A a4 = com.google.android.gms.internal.play_billing.D.f2862g;
            c0042q.h(c0547h2, T.f2926j);
            return;
        }
        if (m(new p(this, str, c0042q, i3), 30000L, new C0.j(this, 12, c0042q), D(), q()) == null) {
            C0547h c0547hN = n();
            H(25, 9, c0547hN);
            com.google.android.gms.internal.play_billing.A a5 = com.google.android.gms.internal.play_billing.D.f2862g;
            c0042q.h(c0547hN, T.f2926j);
        }
    }

    public final void k(final AbstractActivityC0099d abstractActivityC0099d, final C0042q c0042q) {
        if (abstractActivityC0099d == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        if (!g()) {
            H(2, 16, H.f4723k);
            return;
        }
        if (!this.f4778x) {
            AbstractC0244q0.g("BillingClient", "Current Play Store version doesn't support alternative billing only.");
            H(66, 16, H.f4711C);
            return;
        }
        Handler handler = this.f4760d;
        final r rVar = new r(this, handler, c0042q);
        if (m(new Callable() { // from class: m0.J
            @Override // java.util.concurrent.Callable
            public final Object call() {
                InterfaceC0204d interfaceC0204d;
                C0543d c0543d = this.f4741a;
                C0042q c0042q2 = c0042q;
                AbstractActivityC0099d abstractActivityC0099d2 = abstractActivityC0099d;
                r rVar2 = rVar;
                c0543d.getClass();
                try {
                    synchronized (c0543d.f4757a) {
                        interfaceC0204d = c0543d.f4763h;
                    }
                    if (interfaceC0204d == null) {
                        c0543d.G(c0042q2, H.f4723k, 119, null);
                    } else {
                        String packageName = c0543d.f4761f.getPackageName();
                        String str = c0543d.f4759c;
                        long jLongValue = c0543d.f4756E.longValue();
                        int i3 = AbstractC0244q0.f3058a;
                        Bundle bundle = new Bundle();
                        AbstractC0244q0.b(bundle, str, jLongValue);
                        ((C0198b) interfaceC0204d).n(packageName, bundle, new v(new WeakReference(abstractActivityC0099d2), rVar2));
                    }
                } catch (DeadObjectException e) {
                    c0543d.G(c0042q2, H.f4723k, 74, e);
                } catch (Exception e3) {
                    c0543d.G(c0042q2, H.f4721i, 74, e3);
                }
                return null;
            }
        }, 30000L, new C0.j(this, 19, c0042q), handler, q()) == null) {
            H(25, 16, n());
        } else {
            C0547h c0547h = H.f4714a;
        }
    }

    public void l(C0369F c0369f) {
        C0547h c0547hE;
        synchronized (this.f4757a) {
            try {
                if (g()) {
                    c0547hE = E();
                } else if (this.f4758b == 1) {
                    AbstractC0244q0.g("BillingClient", "Client is already in the process of connecting to billing service.");
                    c0547hE = H.e;
                    H(37, 6, c0547hE);
                } else if (this.f4758b == 3) {
                    AbstractC0244q0.g("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    c0547hE = H.f4723k;
                    H(38, 6, c0547hE);
                } else {
                    t(1);
                    u();
                    AbstractC0244q0.f("BillingClient", "Starting in-app billing setup.");
                    this.f4764i = new t(this, c0369f);
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> listQueryIntentServices = this.f4761f.getPackageManager().queryIntentServices(intent, 0);
                    int i3 = 41;
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        t(0);
                        AbstractC0244q0.f("BillingClient", "Billing service unavailable on device.");
                        c0547hE = H.f4716c;
                        H(i3, 6, c0547hE);
                    } else {
                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                        i3 = 40;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                AbstractC0244q0.g("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.f4759c);
                                synchronized (this.f4757a) {
                                    try {
                                        if (this.f4758b == 2) {
                                            c0547hE = E();
                                        } else if (this.f4758b != 1) {
                                            AbstractC0244q0.g("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                            c0547hE = H.f4723k;
                                            H(117, 6, c0547hE);
                                        } else {
                                            t tVar = this.f4764i;
                                            if (this.f4761f.bindService(intent2, tVar, 1)) {
                                                AbstractC0244q0.f("BillingClient", "Service was bonded successfully.");
                                                c0547hE = null;
                                            } else {
                                                AbstractC0244q0.g("BillingClient", "Connection to Billing service is blocked.");
                                                i3 = 39;
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            }
                        } else {
                            AbstractC0244q0.g("BillingClient", "The device doesn't have valid Play Store.");
                        }
                        t(0);
                        AbstractC0244q0.f("BillingClient", "Billing service unavailable on device.");
                        c0547hE = H.f4716c;
                        H(i3, 6, c0547hE);
                    }
                }
            } finally {
            }
        }
        if (c0547hE != null) {
            if (c0369f.f3623a) {
                Log.d("InAppPurchasePlugin", "Tried to call onBillingSetupFinished multiple times.");
                return;
            }
            c0369f.f3623a = true;
            c0369f.f3624b.a(M0.a.s(c0547hE));
        }
    }

    public final C0547h n() {
        C0547h c0547h;
        int i3 = 0;
        int[] iArr = {0, 3};
        synchronized (this.f4757a) {
            while (true) {
                if (i3 >= 2) {
                    c0547h = H.f4721i;
                    break;
                }
                if (this.f4758b == iArr[i3]) {
                    c0547h = H.f4723k;
                    break;
                }
                i3++;
            }
        }
        return c0547h;
    }

    public final void o() {
        if (TextUtils.isEmpty(null)) {
            this.f4761f.getPackageName();
        }
    }

    public final synchronized ExecutorService q() {
        try {
            if (this.f4754C == null) {
                this.f4754C = Executors.newFixedThreadPool(AbstractC0244q0.f3058a, new L0.a());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f4754C;
    }

    public final void r(S1 s1) {
        try {
            this.f4762g.B(s1, this.f4767l);
        } catch (Throwable th) {
            AbstractC0244q0.h("BillingClient", "Unable to log.", th);
        }
    }

    public final void s(U1 u12) {
        try {
            C0184a c0184a = this.f4762g;
            int i3 = this.f4767l;
            c0184a.getClass();
            try {
                b2 b2Var = (b2) ((c2) c0184a.f2767g).g();
                b2Var.d();
                c2.n((c2) b2Var.f3021g, i3);
                c0184a.f2767g = (c2) b2Var.b();
                c0184a.C(u12);
            } catch (Throwable th) {
                AbstractC0244q0.h("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            AbstractC0244q0.h("BillingClient", "Unable to log.", th2);
        }
    }

    public final void t(int i3) {
        synchronized (this.f4757a) {
            try {
                if (this.f4758b == 3) {
                    return;
                }
                int i4 = this.f4758b;
                AbstractC0244q0.f("BillingClient", "Setting clientState from " + (i4 != 0 ? i4 != 1 ? i4 != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i3 != 0 ? i3 != 1 ? i3 != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
                this.f4758b = i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u() {
        synchronized (this.f4757a) {
            if (this.f4764i != null) {
                try {
                    this.f4761f.unbindService(this.f4764i);
                } catch (Throwable th) {
                    try {
                        AbstractC0244q0.h("BillingClient", "There was an exception while unbinding service!", th);
                        this.f4763h = null;
                        this.f4764i = null;
                    } finally {
                        this.f4763h = null;
                        this.f4764i = null;
                    }
                }
            }
        }
    }

    public final E1.b v(C0547h c0547h, int i3, String str, Exception exc) {
        AbstractC0244q0.h("BillingClient", str, exc);
        I(i3, 7, c0547h, F.a(exc));
        return new E1.b(c0547h.f4788a, c0547h.f4789b, new ArrayList());
    }

    public final w w(C0547h c0547h, int i3, String str, Exception exc) {
        AbstractC0244q0.h("BillingClient", str, exc);
        I(i3, 11, c0547h, F.a(exc));
        return new w(c0547h, null);
    }

    public final w x(C0547h c0547h, int i3, String str, Exception exc) {
        I(i3, 9, c0547h, F.a(exc));
        AbstractC0244q0.h("BillingClient", str, exc);
        return new w(c0547h, null);
    }

    public final void y(int i3, int i4, C0547h c0547h) {
        U1 u12 = null;
        S1 s1 = null;
        if (c0547h.f4788a == 0) {
            int i5 = F.f4708a;
            try {
                T1 t1Q = U1.q();
                t1Q.d();
                U1.p((U1) t1Q.f3021g, 5);
                e2 e2VarO = g2.o();
                e2VarO.d();
                g2.n((g2) e2VarO.f3021g, i4);
                g2 g2Var = (g2) e2VarO.b();
                t1Q.d();
                U1.n((U1) t1Q.f3021g, g2Var);
                u12 = (U1) t1Q.b();
            } catch (Exception e) {
                AbstractC0244q0.h("BillingLogger", "Unable to create logging payload", e);
            }
            s(u12);
            return;
        }
        int i6 = F.f4708a;
        try {
            R1 r1R = S1.r();
            V1 v1R = W1.r();
            v1R.e(c0547h.f4788a);
            String str = c0547h.f4789b;
            v1R.d();
            W1.o((W1) v1R.f3021g, str);
            v1R.f(i3);
            r1R.e(v1R);
            r1R.f(5);
            e2 e2VarO2 = g2.o();
            e2VarO2.d();
            g2.n((g2) e2VarO2.f3021g, i4);
            g2 g2Var2 = (g2) e2VarO2.b();
            r1R.d();
            S1.p((S1) r1R.f3021g, g2Var2);
            s1 = (S1) r1R.b();
        } catch (Exception e3) {
            AbstractC0244q0.h("BillingLogger", "Unable to create logging payload", e3);
        }
        r(s1);
    }

    public final void z(C0042q c0042q, C0547h c0547h, int i3, Exception exc) {
        AbstractC0244q0.h("BillingClient", "Error in acknowledge purchase!", exc);
        I(i3, 3, c0547h, F.a(exc));
        c0042q.a(c0547h);
    }

    public C0543d(C0548i c0548i, Context context) {
        this.f4757a = new Object();
        this.f4758b = 0;
        this.f4760d = new Handler(Looper.getMainLooper());
        this.f4767l = 0;
        long jNextLong = new Random().nextLong();
        this.f4756E = Long.valueOf(jNextLong);
        this.f4759c = p();
        this.f4761f = context.getApplicationContext();
        b2 b2VarR = c2.r();
        String strP = p();
        b2VarR.d();
        c2.q((c2) b2VarR.f3021g, strP);
        String packageName = this.f4761f.getPackageName();
        b2VarR.d();
        c2.p((c2) b2VarR.f3021g, packageName);
        b2VarR.d();
        c2.o((c2) b2VarR.f3021g, jNextLong);
        this.f4762g = new C0184a(this.f4761f, (c2) b2VarR.b());
        AbstractC0244q0.g("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.e = new S1.d(this.f4761f, null, null, this.f4762g);
        this.f4752A = c0548i;
        this.f4761f.getPackageName();
    }

    public C0543d(C0548i c0548i, Context context, b0.n nVar) {
        String strP = p();
        this.f4757a = new Object();
        this.f4758b = 0;
        this.f4760d = new Handler(Looper.getMainLooper());
        this.f4767l = 0;
        long jNextLong = new Random().nextLong();
        this.f4756E = Long.valueOf(jNextLong);
        this.f4759c = strP;
        this.f4761f = context.getApplicationContext();
        b2 b2VarR = c2.r();
        b2VarR.d();
        c2.q((c2) b2VarR.f3021g, strP);
        String packageName = this.f4761f.getPackageName();
        b2VarR.d();
        c2.p((c2) b2VarR.f3021g, packageName);
        b2VarR.d();
        c2.o((c2) b2VarR.f3021g, jNextLong);
        this.f4762g = new C0184a(this.f4761f, (c2) b2VarR.b());
        if (nVar == null) {
            AbstractC0244q0.g("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.e = new S1.d(this.f4761f, nVar, null, this.f4762g);
        this.f4752A = c0548i;
        this.f4753B = false;
        this.f4761f.getPackageName();
    }

    public C0543d(C0548i c0548i, Context context, b0.n nVar, C0032g c0032g) {
        String strP = p();
        this.f4757a = new Object();
        this.f4758b = 0;
        this.f4760d = new Handler(Looper.getMainLooper());
        this.f4767l = 0;
        long jNextLong = new Random().nextLong();
        this.f4756E = Long.valueOf(jNextLong);
        this.f4759c = strP;
        this.f4761f = context.getApplicationContext();
        b2 b2VarR = c2.r();
        b2VarR.d();
        c2.q((c2) b2VarR.f3021g, strP);
        String packageName = this.f4761f.getPackageName();
        b2VarR.d();
        c2.p((c2) b2VarR.f3021g, packageName);
        b2VarR.d();
        c2.o((c2) b2VarR.f3021g, jNextLong);
        this.f4762g = new C0184a(this.f4761f, (c2) b2VarR.b());
        if (nVar == null) {
            AbstractC0244q0.g("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.e = new S1.d(this.f4761f, nVar, c0032g, this.f4762g);
        this.f4752A = c0548i;
        this.f4753B = c0032g != null;
    }
}
