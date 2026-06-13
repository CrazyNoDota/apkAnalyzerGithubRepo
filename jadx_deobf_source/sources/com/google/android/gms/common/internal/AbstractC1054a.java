package com.google.android.gms.common.internal;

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
import p008C.C0087k;
import p009C0.C0098d;
import p009C0.RunnableC0097c;
import p013D0.AbstractC0134e;
import p013D0.C0130a;
import p013D0.C0132c;
import p013D0.C0133d;
import p017E0.InterfaceC0150a;
import p017E0.InterfaceC0152c;
import p017E0.InterfaceC0153d;
import p021F0.C0176k;
import p021F0.C0178m;
import p024G0.AbstractC0220l;
import p024G0.AbstractC0223o;
import p024G0.BinderC0225q;
import p024G0.C0208A;
import p024G0.C0211c;
import p024G0.C0222n;
import p024G0.C0227s;
import p024G0.C0228t;
import p024G0.C0229u;
import p024G0.C0230v;
import p024G0.C0233y;
import p024G0.C0234z;
import p024G0.HandlerC0224p;
import p024G0.InterfaceC0212d;
import p024G0.ServiceConnectionC0226r;
import p040K1.C0448c;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1054a implements InterfaceC0150a {

    /* JADX INFO: renamed from: x */
    public static final C0132c[] f2965x = new C0132c[0];

    /* JADX INFO: renamed from: a */
    public volatile String f2966a;

    /* JADX INFO: renamed from: b */
    public C0234z f2967b;

    /* JADX INFO: renamed from: c */
    public final Context f2968c;

    /* JADX INFO: renamed from: d */
    public final C0233y f2969d;

    /* JADX INFO: renamed from: e */
    public final HandlerC0224p f2970e;

    /* JADX INFO: renamed from: f */
    public final Object f2971f;

    /* JADX INFO: renamed from: g */
    public final Object f2972g;

    /* JADX INFO: renamed from: h */
    public C0222n f2973h;

    /* JADX INFO: renamed from: i */
    public C0178m f2974i;

    /* JADX INFO: renamed from: j */
    public IInterface f2975j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f2976k;

    /* JADX INFO: renamed from: l */
    public ServiceConnectionC0226r f2977l;

    /* JADX INFO: renamed from: m */
    public int f2978m;

    /* JADX INFO: renamed from: n */
    public final C0087k f2979n;

    /* JADX INFO: renamed from: o */
    public final C0448c f2980o;

    /* JADX INFO: renamed from: p */
    public final int f2981p;

    /* JADX INFO: renamed from: q */
    public final String f2982q;

    /* JADX INFO: renamed from: r */
    public volatile String f2983r;

    /* JADX INFO: renamed from: s */
    public C0130a f2984s;

    /* JADX INFO: renamed from: t */
    public boolean f2985t;

    /* JADX INFO: renamed from: u */
    public volatile C0229u f2986u;

    /* JADX INFO: renamed from: v */
    public final AtomicInteger f2987v;

    /* JADX INFO: renamed from: w */
    public final Set f2988w;

    public AbstractC1054a(Context context, Looper looper, int i3, C0098d c0098d, InterfaceC0152c interfaceC0152c, InterfaceC0153d interfaceC0153d) {
        synchronized (C0233y.f455g) {
            try {
                if (C0233y.f456h == null) {
                    C0233y.f456h = new C0233y(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C0233y c0233y = C0233y.f456h;
        Object obj = C0133d.f205b;
        AbstractC0223o.m636f(interfaceC0152c);
        AbstractC0223o.m636f(interfaceC0153d);
        C0087k c0087k = new C0087k(2, interfaceC0152c);
        C0448c c0448c = new C0448c(4, interfaceC0153d);
        String str = (String) c0098d.f124g;
        this.f2966a = null;
        this.f2971f = new Object();
        this.f2972g = new Object();
        this.f2976k = new ArrayList();
        this.f2978m = 1;
        this.f2984s = null;
        this.f2985t = false;
        this.f2986u = null;
        this.f2987v = new AtomicInteger(0);
        AbstractC0223o.m637g(context, "Context must not be null");
        this.f2968c = context;
        AbstractC0223o.m637g(looper, "Looper must not be null");
        AbstractC0223o.m637g(c0233y, "Supervisor must not be null");
        this.f2969d = c0233y;
        this.f2970e = new HandlerC0224p(this, looper);
        this.f2981p = i3;
        this.f2979n = c0087k;
        this.f2980o = c0448c;
        this.f2982q = str;
        Set set = (Set) c0098d.f125h;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f2988w = set;
    }

    /* JADX INFO: renamed from: u */
    public static /* bridge */ /* synthetic */ boolean m2272u(AbstractC1054a abstractC1054a, int i3, int i4, IInterface iInterface) {
        synchronized (abstractC1054a.f2971f) {
            try {
                if (abstractC1054a.f2978m != i3) {
                    return false;
                }
                abstractC1054a.m2273v(i4, iInterface);
                return true;
            } finally {
            }
        }
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: a */
    public final boolean mo502a() {
        boolean z3;
        synchronized (this.f2971f) {
            int i3 = this.f2978m;
            z3 = true;
            if (i3 != 2 && i3 != 3) {
                z3 = false;
            }
        }
        return z3;
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: b */
    public final C0132c[] mo503b() {
        C0229u c0229u = this.f2986u;
        if (c0229u == null) {
            return null;
        }
        return c0229u.f441b;
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: c */
    public final boolean mo504c() {
        boolean z3;
        synchronized (this.f2971f) {
            z3 = this.f2978m == 4;
        }
        return z3;
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: d */
    public final void mo505d() {
        if (!mo504c() || this.f2967b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: e */
    public final void mo506e(InterfaceC0212d interfaceC0212d, Set set) {
        Bundle bundleMo678q = mo678q();
        String str = this.f2983r;
        int i3 = AbstractC0134e.f207a;
        Scope[] scopeArr = C0211c.f380o;
        Bundle bundle = new Bundle();
        int i4 = this.f2981p;
        C0132c[] c0132cArr = C0211c.f381p;
        C0211c c0211c = new C0211c(6, i4, i3, null, null, scopeArr, bundle, null, c0132cArr, c0132cArr, true, 0, false, str);
        c0211c.f385d = this.f2968c.getPackageName();
        c0211c.f388g = bundleMo678q;
        if (set != null) {
            c0211c.f387f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (mo513l()) {
            c0211c.f389h = new Account("<<default account>>", "com.google");
            if (interfaceC0212d != null) {
                c0211c.f386e = ((C0208A) interfaceC0212d).f372a;
            }
        }
        c0211c.f390i = f2965x;
        c0211c.f391j = mo677p();
        try {
            synchronized (this.f2972g) {
                try {
                    C0222n c0222n = this.f2973h;
                    if (c0222n != null) {
                        c0222n.m630a(new BinderC0225q(this, this.f2987v.get()), c0211c);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i5 = this.f2987v.get();
            HandlerC0224p handlerC0224p = this.f2970e;
            handlerC0224p.sendMessage(handlerC0224p.obtainMessage(6, i5, 3));
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i6 = this.f2987v.get();
            C0227s c0227s = new C0227s(this, 8, null, null);
            HandlerC0224p handlerC0224p2 = this.f2970e;
            handlerC0224p2.sendMessage(handlerC0224p2.obtainMessage(1, i6, -1, c0227s));
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i62 = this.f2987v.get();
            C0227s c0227s2 = new C0227s(this, 8, null, null);
            HandlerC0224p handlerC0224p22 = this.f2970e;
            handlerC0224p22.sendMessage(handlerC0224p22.obtainMessage(1, i62, -1, c0227s2));
        }
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: f */
    public final String mo507f() {
        return this.f2966a;
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: g */
    public final Set mo508g() {
        return mo513l() ? this.f2988w : Collections.emptySet();
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: h */
    public final void mo509h(C0087k c0087k) {
        ((C0176k) c0087k.f107g).f313k.f298m.post(new RunnableC0097c(2, c0087k));
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: i */
    public final void mo510i(C0178m c0178m) {
        this.f2974i = c0178m;
        m2273v(2, null);
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: j */
    public final void mo511j() {
        this.f2987v.incrementAndGet();
        synchronized (this.f2976k) {
            try {
                int size = this.f2976k.size();
                for (int i3 = 0; i3 < size; i3++) {
                    AbstractC0220l abstractC0220l = (AbstractC0220l) this.f2976k.get(i3);
                    synchronized (abstractC0220l) {
                        abstractC0220l.f422a = null;
                    }
                }
                this.f2976k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f2972g) {
            this.f2973h = null;
        }
        m2273v(1, null);
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: k */
    public final void mo512k(String str) {
        this.f2966a = str;
        mo511j();
    }

    @Override // p017E0.InterfaceC0150a
    /* JADX INFO: renamed from: l */
    public boolean mo513l() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public abstract IInterface mo676o(IBinder iBinder);

    /* JADX INFO: renamed from: p */
    public abstract C0132c[] mo677p();

    /* JADX INFO: renamed from: q */
    public abstract Bundle mo678q();

    /* JADX INFO: renamed from: r */
    public abstract String mo679r();

    /* JADX INFO: renamed from: s */
    public abstract String mo680s();

    /* JADX INFO: renamed from: t */
    public abstract boolean mo681t();

    /* JADX INFO: renamed from: v */
    public final void m2273v(int i3, IInterface iInterface) {
        C0234z c0234z;
        if ((i3 == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f2971f) {
            try {
                this.f2978m = i3;
                this.f2975j = iInterface;
                if (i3 == 1) {
                    ServiceConnectionC0226r serviceConnectionC0226r = this.f2977l;
                    if (serviceConnectionC0226r != null) {
                        C0233y c0233y = this.f2969d;
                        String str = (String) this.f2967b.f465b;
                        AbstractC0223o.m636f(str);
                        this.f2967b.getClass();
                        if (this.f2982q == null) {
                            this.f2968c.getClass();
                        }
                        c0233y.m652a(str, serviceConnectionC0226r, this.f2967b.f464a);
                        this.f2977l = null;
                    }
                } else if (i3 == 2 || i3 == 3) {
                    ServiceConnectionC0226r serviceConnectionC0226r2 = this.f2977l;
                    if (serviceConnectionC0226r2 != null && (c0234z = this.f2967b) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + ((String) c0234z.f465b) + " on com.google.android.gms");
                        C0233y c0233y2 = this.f2969d;
                        String str2 = (String) this.f2967b.f465b;
                        AbstractC0223o.m636f(str2);
                        this.f2967b.getClass();
                        if (this.f2982q == null) {
                            this.f2968c.getClass();
                        }
                        c0233y2.m652a(str2, serviceConnectionC0226r2, this.f2967b.f464a);
                        this.f2987v.incrementAndGet();
                    }
                    ServiceConnectionC0226r serviceConnectionC0226r3 = new ServiceConnectionC0226r(this, this.f2987v.get());
                    this.f2977l = serviceConnectionC0226r3;
                    String strMo680s = mo680s();
                    boolean zMo681t = mo681t();
                    C0234z c0234z2 = new C0234z();
                    c0234z2.f465b = strMo680s;
                    c0234z2.f464a = zMo681t;
                    this.f2967b = c0234z2;
                    if (zMo681t && mo514n() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.f2967b.f465b)));
                    }
                    C0233y c0233y3 = this.f2969d;
                    String str3 = (String) this.f2967b.f465b;
                    AbstractC0223o.m636f(str3);
                    this.f2967b.getClass();
                    String name = this.f2982q;
                    if (name == null) {
                        name = this.f2968c.getClass().getName();
                    }
                    if (!c0233y3.m653b(new C0230v(str3, this.f2967b.f464a), serviceConnectionC0226r3, name)) {
                        Log.w("GmsClient", "unable to connect to service: " + ((String) this.f2967b.f465b) + " on com.google.android.gms");
                        int i4 = this.f2987v.get();
                        C0228t c0228t = new C0228t(this, 16);
                        HandlerC0224p handlerC0224p = this.f2970e;
                        handlerC0224p.sendMessage(handlerC0224p.obtainMessage(7, i4, -1, c0228t));
                    }
                } else if (i3 == 4) {
                    AbstractC0223o.m636f(iInterface);
                    System.currentTimeMillis();
                }
            } finally {
            }
        }
    }
}
