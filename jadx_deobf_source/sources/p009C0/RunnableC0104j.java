package p009C0;

import android.graphics.Typeface;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.gms.internal.play_billing.AbstractC1064D;
import com.google.android.gms.internal.play_billing.AbstractC1197q0;
import com.google.android.gms.internal.play_billing.C1055A;
import com.google.android.gms.internal.play_billing.C1111T;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import p013D0.C0130a;
import p017E0.InterfaceC0150a;
import p021F0.C0166a;
import p021F0.C0169d;
import p021F0.C0176k;
import p021F0.C0178m;
import p021F0.C0186u;
import p024G0.InterfaceC0212d;
import p033I1.C0294g;
import p033I1.C0304q;
import p034I2.AbstractC0374w;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p052N2.C0561i;
import p052N2.C0575w;
import p059P2.C0617l;
import p081W0.AbstractC0804h;
import p081W0.AbstractC0806j;
import p081W0.C0802f;
import p081W0.C0808l;
import p081W0.C0809m;
import p081W0.C0813q;
import p081W0.ExecutorC0811o;
import p081W0.InterfaceC0798b;
import p081W0.InterfaceC0799c;
import p081W0.InterfaceC0800d;
import p081W0.InterfaceC0801e;
import p081W0.InterfaceC0803g;
import p096b0.C1021n;
import p096b0.C1022o;
import p115g2.C1383g;
import p124j.MenuC1533j;
import p128k.C1667f;
import p128k.C1673i;
import p128k.C1693s;
import p136m0.AbstractC1790H;
import p136m0.C1796d;
import p136m0.C1800h;
import p153q1.ExecutorC1983j;
import p157r2.C2048j;
import p178y.C2150d;
import p183z1.C2186g;

/* JADX INFO: renamed from: C0.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0104j implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f134f;

    /* JADX INFO: renamed from: g */
    public Object f135g;

    /* JADX INFO: renamed from: h */
    public final Object f136h;

    public /* synthetic */ RunnableC0104j(Object obj, int i3, Object obj2) {
        this.f134f = i3;
        this.f135g = obj;
        this.f136h = obj2;
    }

    /* JADX INFO: renamed from: a */
    private final void m449a() {
        try {
            m450b();
        } catch (Error e) {
            synchronized (((ExecutorC1983j) this.f136h).f5519g) {
                ((ExecutorC1983j) this.f136h).f5520h = 1;
                throw e;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        ((java.lang.Runnable) r10.f135g).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0062, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0063, code lost:
    
        p153q1.ExecutorC1983j.f5517k.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.f135g), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0080, code lost:
    
        r10.f135g = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0082, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m450b() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.f136h     // Catch: java.lang.Throwable -> L5e
            q1.j r2 = (p153q1.ExecutorC1983j) r2     // Catch: java.lang.Throwable -> L5e
            java.util.ArrayDeque r2 = r2.f5519g     // Catch: java.lang.Throwable -> L5e
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L5e
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.f136h     // Catch: java.lang.Throwable -> L20
            q1.j r0 = (p153q1.ExecutorC1983j) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.f5520h     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L1f
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L1f:
            return
        L20:
            r0 = move-exception
            goto L83
        L22:
            long r6 = r0.f5521i     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.f5521i = r6     // Catch: java.lang.Throwable -> L20
            r0.f5520h = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.f136h     // Catch: java.lang.Throwable -> L20
            q1.j r4 = (p153q1.ExecutorC1983j) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.f5519g     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            r10.f135g = r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L4d
            java.lang.Object r0 = r10.f136h     // Catch: java.lang.Throwable -> L20
            q1.j r0 = (p153q1.ExecutorC1983j) r0     // Catch: java.lang.Throwable -> L20
            r0.f5520h = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L4c
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L4c:
            return
        L4d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L5e
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r10.f135g     // Catch: java.lang.Throwable -> L60 java.lang.RuntimeException -> L62
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L60 java.lang.RuntimeException -> L62
            r3.run()     // Catch: java.lang.Throwable -> L60 java.lang.RuntimeException -> L62
        L5b:
            r10.f135g = r2     // Catch: java.lang.Throwable -> L5e
            goto L2
        L5e:
            r0 = move-exception
            goto L85
        L60:
            r0 = move-exception
            goto L80
        L62:
            r3 = move-exception
            java.util.logging.Logger r4 = p153q1.ExecutorC1983j.f5517k     // Catch: java.lang.Throwable -> L60
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L60
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            r6.<init>()     // Catch: java.lang.Throwable -> L60
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L60
            java.lang.Object r7 = r10.f135g     // Catch: java.lang.Throwable -> L60
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L60
            r6.append(r7)     // Catch: java.lang.Throwable -> L60
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L60
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L60
            goto L5b
        L80:
            r10.f135g = r2     // Catch: java.lang.Throwable -> L5e
            throw r0     // Catch: java.lang.Throwable -> L5e
        L83:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L5e
        L85:
            if (r1 == 0) goto L8e
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L8e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p009C0.RunnableC0104j.m450b():void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0561i c0561i;
        InterfaceC0212d interfaceC0212d;
        C1022o c1022o;
        switch (this.f134f) {
            case 0:
                ServiceConnectionC0107m serviceConnectionC0107m = (ServiceConnectionC0107m) this.f135g;
                IBinder iBinder = (IBinder) this.f136h;
                synchronized (serviceConnectionC0107m) {
                    if (iBinder == null) {
                        serviceConnectionC0107m.m451a("Null service connection", 0);
                    } else {
                        try {
                            serviceConnectionC0107m.f143c = new C2186g(iBinder);
                            serviceConnectionC0107m.f141a = 2;
                            ((ScheduledExecutorService) serviceConnectionC0107m.f146f.f155h).execute(new RunnableC0105k(serviceConnectionC0107m, i));
                        } catch (RemoteException e) {
                            serviceConnectionC0107m.m451a(e.getMessage(), 0);
                        }
                    }
                }
                return;
            case 1:
                ServiceConnectionC0107m serviceConnectionC0107m2 = (ServiceConnectionC0107m) this.f135g;
                int i3 = ((C0108n) this.f136h).f147a;
                synchronized (serviceConnectionC0107m2) {
                    C0108n c0108n = (C0108n) serviceConnectionC0107m2.f145e.get(i3);
                    if (c0108n != null) {
                        Log.w("MessengerIpcClient", "Timing out request: " + i3);
                        serviceConnectionC0107m2.f145e.remove(i3);
                        c0108n.m456b(new C0109o("Timed out waiting for response", null));
                        serviceConnectionC0107m2.m453c();
                    }
                    break;
                }
                return;
            case 2:
                C0178m c0178m = (C0178m) this.f136h;
                C0176k c0176k = (C0176k) ((C0169d) c0178m.f321f).f295j.get((C0166a) c0178m.f318c);
                if (c0176k == null) {
                    return;
                }
                C0130a c0130a = (C0130a) this.f135g;
                if ((c0130a.f196b == 0 ? 1 : 0) == 0) {
                    c0176k.m559o(c0130a, null);
                    return;
                }
                c0178m.f316a = true;
                InterfaceC0150a interfaceC0150a = (InterfaceC0150a) c0178m.f317b;
                if (interfaceC0150a.mo513l()) {
                    if (!c0178m.f316a || (interfaceC0212d = (InterfaceC0212d) c0178m.f319d) == null) {
                        return;
                    }
                    interfaceC0150a.mo506e(interfaceC0212d, (Set) c0178m.f320e);
                    return;
                }
                try {
                    interfaceC0150a.mo506e(null, interfaceC0150a.mo508g());
                    return;
                } catch (SecurityException e3) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e3);
                    interfaceC0150a.mo512k("Failed to get service from broker.");
                    c0176k.m559o(new C0130a(10), null);
                    return;
                }
            case 3:
                break;
            case 4:
                if (((C0813q) ((AbstractC0804h) this.f135g)).f2007d) {
                    ((C0808l) this.f136h).f1997i.m1507n();
                    return;
                }
                try {
                    ((C0808l) this.f136h).f1997i.m1506m(((C0808l) this.f136h).f1996h.mo156m((AbstractC0804h) this.f135g));
                    return;
                } catch (C0802f e4) {
                    if (e4.getCause() instanceof Exception) {
                        ((C0808l) this.f136h).f1997i.m1505l((Exception) e4.getCause());
                        return;
                    } else {
                        ((C0808l) this.f136h).f1997i.m1505l(e4);
                        return;
                    }
                } catch (Exception e5) {
                    ((C0808l) this.f136h).f1997i.m1505l(e5);
                    return;
                }
            case 5:
                C0808l c0808l = (C0808l) this.f136h;
                try {
                    AbstractC0804h abstractC0804h = (AbstractC0804h) c0808l.f1996h.mo156m((AbstractC0804h) this.f135g);
                    if (abstractC0804h == null) {
                        c0808l.mo1487d(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    ExecutorC0811o executorC0811o = AbstractC0806j.f1992b;
                    abstractC0804h.mo1488a(executorC0811o, c0808l);
                    C0813q c0813q = (C0813q) abstractC0804h;
                    C0809m c0809m = new C0809m(executorC0811o, (InterfaceC0800d) c0808l);
                    C0186u c0186u = c0813q.f2005b;
                    c0186u.m575e(c0809m);
                    c0813q.m1509p();
                    c0186u.m575e(new C0809m(executorC0811o, (InterfaceC0798b) c0808l));
                    c0813q.m1509p();
                    return;
                } catch (C0802f e6) {
                    if (e6.getCause() instanceof Exception) {
                        c0808l.f1997i.m1505l((Exception) e6.getCause());
                        return;
                    } else {
                        c0808l.f1997i.m1505l(e6);
                        return;
                    }
                } catch (Exception e7) {
                    c0808l.f1997i.m1505l(e7);
                    return;
                }
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                synchronized (((C0809m) this.f136h).f1999g) {
                    ((InterfaceC0799c) ((C0809m) this.f136h).f2001i).mo428c((AbstractC0804h) this.f135g);
                    break;
                }
                return;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                synchronized (((C0809m) this.f136h).f1999g) {
                    try {
                        InterfaceC0801e interfaceC0801e = (InterfaceC0801e) ((C0809m) this.f136h).f2001i;
                        if (interfaceC0801e != null) {
                            interfaceC0801e.mo758p(((AbstractC0804h) this.f135g).mo1490c());
                        }
                    } finally {
                    }
                    break;
                }
                return;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                C0809m c0809m2 = (C0809m) this.f136h;
                try {
                    C0813q c0813qMo406a = ((InterfaceC0803g) c0809m2.f1999g).mo406a(((AbstractC0804h) this.f135g).mo1490c());
                    if (c0813qMo406a == null) {
                        c0809m2.mo1487d(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    ExecutorC0811o executorC0811o2 = AbstractC0806j.f1992b;
                    c0813qMo406a.mo1488a(executorC0811o2, c0809m2);
                    C0809m c0809m3 = new C0809m(executorC0811o2, (InterfaceC0800d) c0809m2);
                    C0186u c0186u2 = c0813qMo406a.f2005b;
                    c0186u2.m575e(c0809m3);
                    c0813qMo406a.m1509p();
                    c0186u2.m575e(new C0809m(executorC0811o2, (InterfaceC0798b) c0809m2));
                    c0813qMo406a.m1509p();
                    return;
                } catch (C0802f e8) {
                    if (e8.getCause() instanceof Exception) {
                        c0809m2.mo1487d((Exception) e8.getCause());
                        return;
                    } else {
                        c0809m2.mo1487d(e8);
                        return;
                    }
                } catch (CancellationException unused) {
                    c0809m2.mo1486b();
                    return;
                } catch (Exception e9) {
                    c0809m2.mo1487d(e9);
                    return;
                }
            case 9:
                C0813q c0813q2 = (C0813q) this.f135g;
                try {
                    c0813q2.m1506m(((Callable) this.f136h).call());
                    return;
                } catch (Exception e10) {
                    c0813q2.m1505l(e10);
                    return;
                } catch (Throwable th) {
                    c0813q2.m1505l(new RuntimeException(th));
                    return;
                }
            case 10:
                C1673i c1673i = (C1673i) this.f136h;
                MenuC1533j menuC1533j = c1673i.f4588h;
                if (menuC1533j != null && (c1022o = menuC1533j.f4324e) != null) {
                    ((ActionMenuView) c1022o.f2897g).getClass();
                }
                ActionMenuView actionMenuView = c1673i.f4592l;
                if (actionMenuView != null && actionMenuView.getWindowToken() != null) {
                    C1667f c1667f = (C1667f) this.f135g;
                    if (c1667f.m3295b()) {
                        c1673i.f4603w = c1667f;
                    } else if (c1667f.f4374e != null) {
                        c1667f.m3297d(0, 0, false, false);
                        c1673i.f4603w = c1667f;
                    }
                }
                c1673i.f4605y = null;
                return;
            case 11:
                C1693s c1693s = (C1693s) ((WeakReference) this.f135g).get();
                if (c1693s != null && c1693s.f4677m) {
                    TextView textView = c1693s.f4665a;
                    Typeface typeface = (Typeface) this.f136h;
                    textView.setTypeface(typeface);
                    c1693s.f4676l = typeface;
                    return;
                }
                return;
            case 12:
                C1796d c1796d = (C1796d) this.f135g;
                c1796d.getClass();
                C1800h c1800h = AbstractC1790H.f4943l;
                c1796d.m3704H(24, 9, c1800h);
                C1055A c1055a = AbstractC1064D.f3000g;
                ((C0304q) this.f136h).m757h(c1800h, C1111T.f3066j);
                return;
            case 13:
                C1796d c1796d2 = (C1796d) this.f135g;
                c1796d2.getClass();
                c1796d2.m3697A((C0304q) this.f136h, AbstractC1790H.f4943l, 24, null);
                return;
            case 14:
                Future future = (Future) this.f135g;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                future.cancel(true);
                AbstractC1197q0.m2555g("BillingClient", "Async task is taking too long, cancel it!");
                Runnable runnable = (Runnable) this.f136h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                C1796d c1796d3 = (C1796d) this.f135g;
                c1796d3.getClass();
                C1800h c1800h2 = AbstractC1790H.f4943l;
                c1796d3.m3704H(24, 4, c1800h2);
                ((C1383g) ((C0304q) this.f136h).f665g).m3049a(AbstractC0511a.m1034s(c1800h2));
                return;
            case 16:
                C1796d c1796d4 = (C1796d) this.f135g;
                c1796d4.getClass();
                C1800h c1800h3 = AbstractC1790H.f4943l;
                c1796d4.m3704H(24, 11, c1800h3);
                ((C0304q) this.f136h).m756g(c1800h3, null);
                return;
            case 17:
                C1796d c1796d5 = (C1796d) this.f135g;
                C1800h c1800h4 = AbstractC1790H.f4943l;
                c1796d5.m3704H(24, 7, c1800h4);
                ((C0294g) this.f136h).m744a(c1800h4, new ArrayList());
                return;
            case 18:
                C1796d c1796d6 = (C1796d) this.f135g;
                C1800h c1800h5 = (C1800h) this.f136h;
                if (((C1021n) c1796d6.f4982e.f1717c) != null) {
                    ((C1021n) c1796d6.f4982e.f1717c).m2206j(c1800h5, null);
                    return;
                } else {
                    AbstractC1197q0.m2555g("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 19:
                C1796d c1796d7 = (C1796d) this.f135g;
                c1796d7.getClass();
                c1796d7.m3703G((C0304q) this.f136h, AbstractC1790H.f4943l, 24, null);
                return;
            case 20:
                C1796d c1796d8 = (C1796d) this.f135g;
                c1796d8.getClass();
                C1800h c1800h6 = AbstractC1790H.f4943l;
                c1796d8.m3704H(24, 3, c1800h6);
                ((C0304q) this.f136h).m753a(c1800h6);
                return;
            case 21:
                C1796d c1796d9 = (C1796d) this.f135g;
                c1796d9.getClass();
                C1800h c1800h7 = AbstractC1790H.f4943l;
                c1796d9.m3704H(24, 13, c1800h7);
                ((C0304q) this.f136h).m755e(c1800h7);
                return;
            case 22:
                C1796d c1796d10 = (C1796d) this.f135g;
                c1796d10.getClass();
                c1796d10.m3699C((C0304q) this.f136h, AbstractC1790H.f4943l, 24, null);
                return;
            case 23:
                m449a();
                return;
            case 24:
                C0111q c0111q = (C0111q) ((C1021n) this.f135g).f2895f;
                if (c0111q != null) {
                    c0111q.m462b((Typeface) this.f136h);
                    return;
                }
                return;
            default:
                ((C2150d) this.f135g).accept(this.f136h);
                return;
        }
        do {
            try {
                ((Runnable) this.f135g).run();
            } catch (Throwable th2) {
                AbstractC0374w.m872d(th2, C2048j.f5625f);
            }
            c0561i = (C0561i) this.f136h;
            Runnable runnableM1098i = c0561i.m1098i();
            if (runnableM1098i == null) {
                return;
            }
            this.f135g = runnableM1098i;
            i++;
        } while (i < 16);
        C0617l c0617l = c0561i.f1302h;
        c0617l.getClass();
        c0617l.mo781g(c0561i, this);
    }

    public String toString() {
        switch (this.f134f) {
            case 23:
                Runnable runnable = (Runnable) this.f135g;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i3 = ((ExecutorC1983j) this.f136h).f5520h;
                sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ RunnableC0104j(Object obj, Object obj2, int i3, boolean z3) {
        this.f134f = i3;
        this.f136h = obj;
        this.f135g = obj2;
    }

    public /* synthetic */ RunnableC0104j(C1796d c1796d, C0304q c0304q, C0575w c0575w) {
        this.f134f = 15;
        this.f135g = c1796d;
        this.f136h = c0304q;
    }

    public RunnableC0104j(ExecutorC1983j executorC1983j) {
        this.f134f = 23;
        this.f136h = executorC1983j;
    }
}
