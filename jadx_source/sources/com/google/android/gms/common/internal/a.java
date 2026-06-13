package com.google.android.gms.common.internal;

import C.k;
import C0.d;
import D0.c;
import D0.e;
import F0.m;
import G0.A;
import G0.l;
import G0.n;
import G0.o;
import G0.p;
import G0.q;
import G0.r;
import G0.s;
import G0.t;
import G0.u;
import G0.v;
import G0.y;
import G0.z;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements E0.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final c[] f2829x = new c[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f2830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z f2831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f2833d;
    public final p e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f2834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f2835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f2836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f2837i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IInterface f2838j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f2839k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public r f2840l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2841m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k f2842n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final K1.c f2843o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2844p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f2845q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile String f2846r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public D0.a f2847s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2848t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile u f2849u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AtomicInteger f2850v;
    public final Set w;

    public a(Context context, Looper looper, int i3, d dVar, E0.c cVar, E0.d dVar2) {
        synchronized (y.f424g) {
            try {
                if (y.f425h == null) {
                    y.f425h = new y(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        y yVar = y.f425h;
        Object obj = D0.d.f192b;
        o.f(cVar);
        o.f(dVar2);
        k kVar = new k(2, cVar);
        K1.c cVar2 = new K1.c(4, dVar2);
        String str = (String) dVar.f115g;
        this.f2830a = null;
        this.f2834f = new Object();
        this.f2835g = new Object();
        this.f2839k = new ArrayList();
        this.f2841m = 1;
        this.f2847s = null;
        this.f2848t = false;
        this.f2849u = null;
        this.f2850v = new AtomicInteger(0);
        o.g(context, "Context must not be null");
        this.f2832c = context;
        o.g(looper, "Looper must not be null");
        o.g(yVar, "Supervisor must not be null");
        this.f2833d = yVar;
        this.e = new p(this, looper);
        this.f2844p = i3;
        this.f2842n = kVar;
        this.f2843o = cVar2;
        this.f2845q = str;
        Set set = (Set) dVar.f116h;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.w = set;
    }

    public static /* bridge */ /* synthetic */ boolean u(a aVar, int i3, int i4, IInterface iInterface) {
        synchronized (aVar.f2834f) {
            try {
                if (aVar.f2841m != i3) {
                    return false;
                }
                aVar.v(i4, iInterface);
                return true;
            } finally {
            }
        }
    }

    @Override // E0.a
    public final boolean a() {
        boolean z3;
        synchronized (this.f2834f) {
            int i3 = this.f2841m;
            z3 = true;
            if (i3 != 2 && i3 != 3) {
                z3 = false;
            }
        }
        return z3;
    }

    @Override // E0.a
    public final c[] b() {
        u uVar = this.f2849u;
        if (uVar == null) {
            return null;
        }
        return uVar.f411b;
    }

    @Override // E0.a
    public final boolean c() {
        boolean z3;
        synchronized (this.f2834f) {
            z3 = this.f2841m == 4;
        }
        return z3;
    }

    @Override // E0.a
    public final void d() {
        if (!c() || this.f2831b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // E0.a
    public final void e(G0.d dVar, Set set) {
        Bundle bundleQ = q();
        String str = this.f2846r;
        int i3 = e.f194a;
        Scope[] scopeArr = G0.c.f354o;
        Bundle bundle = new Bundle();
        int i4 = this.f2844p;
        c[] cVarArr = G0.c.f355p;
        G0.c cVar = new G0.c(6, i4, i3, null, null, scopeArr, bundle, null, cVarArr, cVarArr, true, 0, false, str);
        cVar.f359d = this.f2832c.getPackageName();
        cVar.f361g = bundleQ;
        if (set != null) {
            cVar.f360f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (l()) {
            cVar.f362h = new Account("<<default account>>", "com.google");
            if (dVar != null) {
                cVar.e = ((A) dVar).f347a;
            }
        }
        cVar.f363i = f2829x;
        cVar.f364j = p();
        try {
            synchronized (this.f2835g) {
                try {
                    n nVar = this.f2836h;
                    if (nVar != null) {
                        nVar.a(new q(this, this.f2850v.get()), cVar);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i5 = this.f2850v.get();
            p pVar = this.e;
            pVar.sendMessage(pVar.obtainMessage(6, i5, 3));
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i6 = this.f2850v.get();
            s sVar = new s(this, 8, null, null);
            p pVar2 = this.e;
            pVar2.sendMessage(pVar2.obtainMessage(1, i6, -1, sVar));
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i62 = this.f2850v.get();
            s sVar2 = new s(this, 8, null, null);
            p pVar22 = this.e;
            pVar22.sendMessage(pVar22.obtainMessage(1, i62, -1, sVar2));
        }
    }

    @Override // E0.a
    public final String f() {
        return this.f2830a;
    }

    @Override // E0.a
    public final Set g() {
        return l() ? this.w : Collections.emptySet();
    }

    @Override // E0.a
    public final void h(k kVar) {
        ((F0.k) kVar.f99g).f292k.f278m.post(new C0.c(2, kVar));
    }

    @Override // E0.a
    public final void i(m mVar) {
        this.f2837i = mVar;
        v(2, null);
    }

    @Override // E0.a
    public final void j() {
        this.f2850v.incrementAndGet();
        synchronized (this.f2839k) {
            try {
                int size = this.f2839k.size();
                for (int i3 = 0; i3 < size; i3++) {
                    l lVar = (l) this.f2839k.get(i3);
                    synchronized (lVar) {
                        lVar.f393a = null;
                    }
                }
                this.f2839k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f2835g) {
            this.f2836h = null;
        }
        v(1, null);
    }

    @Override // E0.a
    public final void k(String str) {
        this.f2830a = str;
        j();
    }

    @Override // E0.a
    public boolean l() {
        return false;
    }

    public abstract IInterface o(IBinder iBinder);

    public abstract c[] p();

    public abstract Bundle q();

    public abstract String r();

    public abstract String s();

    public abstract boolean t();

    public final void v(int i3, IInterface iInterface) {
        z zVar;
        if ((i3 == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f2834f) {
            try {
                this.f2841m = i3;
                this.f2838j = iInterface;
                if (i3 == 1) {
                    r rVar = this.f2840l;
                    if (rVar != null) {
                        y yVar = this.f2833d;
                        String str = (String) this.f2831b.f433b;
                        o.f(str);
                        this.f2831b.getClass();
                        if (this.f2845q == null) {
                            this.f2832c.getClass();
                        }
                        yVar.a(str, rVar, this.f2831b.f432a);
                        this.f2840l = null;
                    }
                } else if (i3 == 2 || i3 == 3) {
                    r rVar2 = this.f2840l;
                    if (rVar2 != null && (zVar = this.f2831b) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + ((String) zVar.f433b) + " on com.google.android.gms");
                        y yVar2 = this.f2833d;
                        String str2 = (String) this.f2831b.f433b;
                        o.f(str2);
                        this.f2831b.getClass();
                        if (this.f2845q == null) {
                            this.f2832c.getClass();
                        }
                        yVar2.a(str2, rVar2, this.f2831b.f432a);
                        this.f2850v.incrementAndGet();
                    }
                    r rVar3 = new r(this, this.f2850v.get());
                    this.f2840l = rVar3;
                    String strS = s();
                    boolean zT = t();
                    z zVar2 = new z();
                    zVar2.f433b = strS;
                    zVar2.f432a = zT;
                    this.f2831b = zVar2;
                    if (zT && n() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.f2831b.f433b)));
                    }
                    y yVar3 = this.f2833d;
                    String str3 = (String) this.f2831b.f433b;
                    o.f(str3);
                    this.f2831b.getClass();
                    String name = this.f2845q;
                    if (name == null) {
                        name = this.f2832c.getClass().getName();
                    }
                    if (!yVar3.b(new v(str3, this.f2831b.f432a), rVar3, name)) {
                        Log.w("GmsClient", "unable to connect to service: " + ((String) this.f2831b.f433b) + " on com.google.android.gms");
                        int i4 = this.f2850v.get();
                        t tVar = new t(this, 16);
                        p pVar = this.e;
                        pVar.sendMessage(pVar.obtainMessage(7, i4, -1, tVar));
                    }
                } else if (i3 == 4) {
                    o.f(iInterface);
                    System.currentTimeMillis();
                }
            } finally {
            }
        }
    }
}
