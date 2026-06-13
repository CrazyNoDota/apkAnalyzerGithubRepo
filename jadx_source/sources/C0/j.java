package C0;

import F0.u;
import I1.C0032g;
import I1.C0042q;
import I2.AbstractC0066w;
import N2.w;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.gms.internal.play_billing.A;
import com.google.android.gms.internal.play_billing.AbstractC0244q0;
import com.google.android.gms.internal.play_billing.D;
import com.google.android.gms.internal.play_billing.T;
import g2.C0340g;
import j.MenuC0410j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import k.C0461f;
import k.C0464i;
import k.C0473s;
import m0.C0543d;
import m0.C0547h;
import m0.H;
import r2.C0676j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f127h;

    public /* synthetic */ j(Object obj, int i3, Object obj2) {
        this.f125f = i3;
        this.f126g = obj;
        this.f127h = obj2;
    }

    private final void a() {
        try {
            b();
        } catch (Error e) {
            synchronized (((q1.j) this.f127h).f5272g) {
                ((q1.j) this.f127h).f5273h = 1;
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
    
        ((java.lang.Runnable) r10.f126g).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0062, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0063, code lost:
    
        q1.j.f5270k.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.f126g), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0080, code lost:
    
        r10.f126g = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0082, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.f127h     // Catch: java.lang.Throwable -> L5e
            q1.j r2 = (q1.j) r2     // Catch: java.lang.Throwable -> L5e
            java.util.ArrayDeque r2 = r2.f5272g     // Catch: java.lang.Throwable -> L5e
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L5e
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.f127h     // Catch: java.lang.Throwable -> L20
            q1.j r0 = (q1.j) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.f5273h     // Catch: java.lang.Throwable -> L20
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
            long r6 = r0.f5274i     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.f5274i = r6     // Catch: java.lang.Throwable -> L20
            r0.f5273h = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.f127h     // Catch: java.lang.Throwable -> L20
            q1.j r4 = (q1.j) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.f5272g     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            r10.f126g = r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L4d
            java.lang.Object r0 = r10.f127h     // Catch: java.lang.Throwable -> L20
            q1.j r0 = (q1.j) r0     // Catch: java.lang.Throwable -> L20
            r0.f5273h = r3     // Catch: java.lang.Throwable -> L20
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
            java.lang.Object r3 = r10.f126g     // Catch: java.lang.Throwable -> L60 java.lang.RuntimeException -> L62
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L60 java.lang.RuntimeException -> L62
            r3.run()     // Catch: java.lang.Throwable -> L60 java.lang.RuntimeException -> L62
        L5b:
            r10.f126g = r2     // Catch: java.lang.Throwable -> L5e
            goto L2
        L5e:
            r0 = move-exception
            goto L85
        L60:
            r0 = move-exception
            goto L80
        L62:
            r3 = move-exception
            java.util.logging.Logger r4 = q1.j.f5270k     // Catch: java.lang.Throwable -> L60
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L60
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            r6.<init>()     // Catch: java.lang.Throwable -> L60
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L60
            java.lang.Object r7 = r10.f126g     // Catch: java.lang.Throwable -> L60
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L60
            r6.append(r7)     // Catch: java.lang.Throwable -> L60
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L60
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L60
            goto L5b
        L80:
            r10.f126g = r2     // Catch: java.lang.Throwable -> L5e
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
        throw new UnsupportedOperationException("Method not decompiled: C0.j.b():void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        N2.i iVar;
        G0.d dVar;
        b0.o oVar;
        switch (this.f125f) {
            case 0:
                m mVar = (m) this.f126g;
                IBinder iBinder = (IBinder) this.f127h;
                synchronized (mVar) {
                    if (iBinder == null) {
                        mVar.a("Null service connection", 0);
                    } else {
                        try {
                            mVar.f134c = new z1.g(iBinder);
                            mVar.f132a = 2;
                            ((ScheduledExecutorService) mVar.f136f.f144h).execute(new k(mVar, i));
                        } catch (RemoteException e) {
                            mVar.a(e.getMessage(), 0);
                        }
                    }
                }
                return;
            case 1:
                m mVar2 = (m) this.f126g;
                int i3 = ((n) this.f127h).f137a;
                synchronized (mVar2) {
                    n nVar = (n) mVar2.e.get(i3);
                    if (nVar != null) {
                        Log.w("MessengerIpcClient", "Timing out request: " + i3);
                        mVar2.e.remove(i3);
                        nVar.b(new o("Timed out waiting for response", null));
                        mVar2.c();
                    }
                    break;
                }
                return;
            case 2:
                F0.m mVar3 = (F0.m) this.f127h;
                F0.k kVar = (F0.k) ((F0.d) mVar3.f299f).f275j.get((F0.a) mVar3.f297c);
                if (kVar == null) {
                    return;
                }
                D0.a aVar = (D0.a) this.f126g;
                if ((aVar.f183b == 0 ? 1 : 0) == 0) {
                    kVar.o(aVar, null);
                    return;
                }
                mVar3.f295a = true;
                E0.a aVar2 = (E0.a) mVar3.f296b;
                if (aVar2.l()) {
                    if (!mVar3.f295a || (dVar = (G0.d) mVar3.f298d) == null) {
                        return;
                    }
                    aVar2.e(dVar, (Set) mVar3.e);
                    return;
                }
                try {
                    aVar2.e(null, aVar2.g());
                    return;
                } catch (SecurityException e3) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e3);
                    aVar2.k("Failed to get service from broker.");
                    kVar.o(new D0.a(10), null);
                    return;
                }
            case 3:
                break;
            case 4:
                if (((W0.q) ((W0.h) this.f126g)).f1917d) {
                    ((W0.l) this.f127h).f1907i.n();
                    return;
                }
                try {
                    ((W0.l) this.f127h).f1907i.m(((W0.l) this.f127h).f1906h.m((W0.h) this.f126g));
                    return;
                } catch (W0.f e4) {
                    if (e4.getCause() instanceof Exception) {
                        ((W0.l) this.f127h).f1907i.l((Exception) e4.getCause());
                        return;
                    } else {
                        ((W0.l) this.f127h).f1907i.l(e4);
                        return;
                    }
                } catch (Exception e5) {
                    ((W0.l) this.f127h).f1907i.l(e5);
                    return;
                }
            case 5:
                W0.l lVar = (W0.l) this.f127h;
                try {
                    W0.h hVar = (W0.h) lVar.f1906h.m((W0.h) this.f126g);
                    if (hVar == null) {
                        lVar.d(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    W0.o oVar2 = W0.j.f1902b;
                    hVar.a(oVar2, lVar);
                    W0.q qVar = (W0.q) hVar;
                    W0.m mVar4 = new W0.m(oVar2, (W0.d) lVar);
                    u uVar = qVar.f1915b;
                    uVar.e(mVar4);
                    qVar.p();
                    uVar.e(new W0.m(oVar2, (W0.b) lVar));
                    qVar.p();
                    return;
                } catch (W0.f e6) {
                    if (e6.getCause() instanceof Exception) {
                        lVar.f1907i.l((Exception) e6.getCause());
                        return;
                    } else {
                        lVar.f1907i.l(e6);
                        return;
                    }
                } catch (Exception e7) {
                    lVar.f1907i.l(e7);
                    return;
                }
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                synchronized (((W0.m) this.f127h).f1909g) {
                    ((W0.c) ((W0.m) this.f127h).f1911i).c((W0.h) this.f126g);
                    break;
                }
                return;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                synchronized (((W0.m) this.f127h).f1909g) {
                    try {
                        W0.e eVar = (W0.e) ((W0.m) this.f127h).f1911i;
                        if (eVar != null) {
                            eVar.p(((W0.h) this.f126g).c());
                        }
                    } finally {
                    }
                    break;
                }
                return;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                W0.m mVar5 = (W0.m) this.f127h;
                try {
                    W0.q qVarA = ((W0.g) mVar5.f1909g).a(((W0.h) this.f126g).c());
                    if (qVarA == null) {
                        mVar5.d(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    W0.o oVar3 = W0.j.f1902b;
                    qVarA.a(oVar3, mVar5);
                    W0.m mVar6 = new W0.m(oVar3, (W0.d) mVar5);
                    u uVar2 = qVarA.f1915b;
                    uVar2.e(mVar6);
                    qVarA.p();
                    uVar2.e(new W0.m(oVar3, (W0.b) mVar5));
                    qVarA.p();
                    return;
                } catch (W0.f e8) {
                    if (e8.getCause() instanceof Exception) {
                        mVar5.d((Exception) e8.getCause());
                        return;
                    } else {
                        mVar5.d(e8);
                        return;
                    }
                } catch (CancellationException unused) {
                    mVar5.b();
                    return;
                } catch (Exception e9) {
                    mVar5.d(e9);
                    return;
                }
            case 9:
                W0.q qVar2 = (W0.q) this.f126g;
                try {
                    qVar2.m(((Callable) this.f127h).call());
                    return;
                } catch (Exception e10) {
                    qVar2.l(e10);
                    return;
                } catch (Throwable th) {
                    qVar2.l(new RuntimeException(th));
                    return;
                }
            case 10:
                C0464i c0464i = (C0464i) this.f127h;
                MenuC0410j menuC0410j = c0464i.f4383h;
                if (menuC0410j != null && (oVar = menuC0410j.e) != null) {
                    ((ActionMenuView) oVar.f2762g).getClass();
                }
                ActionMenuView actionMenuView = c0464i.f4387l;
                if (actionMenuView != null && actionMenuView.getWindowToken() != null) {
                    C0461f c0461f = (C0461f) this.f126g;
                    if (c0461f.b()) {
                        c0464i.w = c0461f;
                    } else if (c0461f.e != null) {
                        c0461f.d(0, 0, false, false);
                        c0464i.w = c0461f;
                    }
                }
                c0464i.f4399y = null;
                return;
            case 11:
                C0473s c0473s = (C0473s) ((WeakReference) this.f126g).get();
                if (c0473s != null && c0473s.f4466m) {
                    TextView textView = c0473s.f4455a;
                    Typeface typeface = (Typeface) this.f127h;
                    textView.setTypeface(typeface);
                    c0473s.f4465l = typeface;
                    return;
                }
                return;
            case 12:
                C0543d c0543d = (C0543d) this.f126g;
                c0543d.getClass();
                C0547h c0547h = H.f4724l;
                c0543d.H(24, 9, c0547h);
                A a3 = D.f2862g;
                ((C0042q) this.f127h).h(c0547h, T.f2926j);
                return;
            case 13:
                C0543d c0543d2 = (C0543d) this.f126g;
                c0543d2.getClass();
                c0543d2.A((C0042q) this.f127h, H.f4724l, 24, null);
                return;
            case 14:
                Future future = (Future) this.f126g;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                future.cancel(true);
                AbstractC0244q0.g("BillingClient", "Async task is taking too long, cancel it!");
                Runnable runnable = (Runnable) this.f127h;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                C0543d c0543d3 = (C0543d) this.f126g;
                c0543d3.getClass();
                C0547h c0547h2 = H.f4724l;
                c0543d3.H(24, 4, c0547h2);
                ((C0340g) ((C0042q) this.f127h).f627g).a(M0.a.s(c0547h2));
                return;
            case 16:
                C0543d c0543d4 = (C0543d) this.f126g;
                c0543d4.getClass();
                C0547h c0547h3 = H.f4724l;
                c0543d4.H(24, 11, c0547h3);
                ((C0042q) this.f127h).g(c0547h3, null);
                return;
            case 17:
                C0543d c0543d5 = (C0543d) this.f126g;
                C0547h c0547h4 = H.f4724l;
                c0543d5.H(24, 7, c0547h4);
                ((C0032g) this.f127h).a(c0547h4, new ArrayList());
                return;
            case 18:
                C0543d c0543d6 = (C0543d) this.f126g;
                C0547h c0547h5 = (C0547h) this.f127h;
                if (((b0.n) c0543d6.e.f1645c) != null) {
                    ((b0.n) c0543d6.e.f1645c).j(c0547h5, null);
                    return;
                } else {
                    AbstractC0244q0.g("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 19:
                C0543d c0543d7 = (C0543d) this.f126g;
                c0543d7.getClass();
                c0543d7.G((C0042q) this.f127h, H.f4724l, 24, null);
                return;
            case 20:
                C0543d c0543d8 = (C0543d) this.f126g;
                c0543d8.getClass();
                C0547h c0547h6 = H.f4724l;
                c0543d8.H(24, 3, c0547h6);
                ((C0042q) this.f127h).a(c0547h6);
                return;
            case 21:
                C0543d c0543d9 = (C0543d) this.f126g;
                c0543d9.getClass();
                C0547h c0547h7 = H.f4724l;
                c0543d9.H(24, 13, c0547h7);
                ((C0042q) this.f127h).e(c0547h7);
                return;
            case 22:
                C0543d c0543d10 = (C0543d) this.f126g;
                c0543d10.getClass();
                c0543d10.C((C0042q) this.f127h, H.f4724l, 24, null);
                return;
            case 23:
                a();
                return;
            case 24:
                q qVar3 = (q) ((b0.n) this.f126g).f2760f;
                if (qVar3 != null) {
                    qVar3.b((Typeface) this.f127h);
                    return;
                }
                return;
            default:
                ((y.d) this.f126g).accept(this.f127h);
                return;
        }
        do {
            try {
                ((Runnable) this.f126g).run();
            } catch (Throwable th2) {
                AbstractC0066w.d(th2, C0676j.f5373f);
            }
            iVar = (N2.i) this.f127h;
            Runnable runnableI = iVar.i();
            if (runnableI == null) {
                return;
            }
            this.f126g = runnableI;
            i++;
        } while (i < 16);
        P2.l lVar2 = iVar.f1251h;
        lVar2.getClass();
        lVar2.g(iVar, this);
    }

    public String toString() {
        switch (this.f125f) {
            case 23:
                Runnable runnable = (Runnable) this.f126g;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i3 = ((q1.j) this.f127h).f5273h;
                sb.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j(Object obj, Object obj2, int i3, boolean z3) {
        this.f125f = i3;
        this.f127h = obj;
        this.f126g = obj2;
    }

    public /* synthetic */ j(C0543d c0543d, C0042q c0042q, w wVar) {
        this.f125f = 15;
        this.f126g = c0543d;
        this.f127h = c0042q;
    }

    public j(q1.j jVar) {
        this.f125f = 23;
        this.f127h = jVar;
    }
}
