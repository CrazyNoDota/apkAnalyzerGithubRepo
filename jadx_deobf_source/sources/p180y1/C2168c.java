package p180y1;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.Executor;
import p006B1.InterfaceC0075a;
import p046M0.AbstractC0511a;
import p081W0.C0813q;
import p137m1.C1821c;
import p175x.AbstractC2132e;

/* JADX INFO: renamed from: y1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2168c implements InterfaceC2170e, InterfaceC2171f {

    /* JADX INFO: renamed from: a */
    public final C1821c f5848a;

    /* JADX INFO: renamed from: b */
    public final Context f5849b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0075a f5850c;

    /* JADX INFO: renamed from: d */
    public final Set f5851d;

    /* JADX INFO: renamed from: e */
    public final Executor f5852e;

    public C2168c(Context context, String str, Set set, InterfaceC0075a interfaceC0075a, Executor executor) {
        this.f5848a = new C1821c(context, str);
        this.f5851d = set;
        this.f5852e = executor;
        this.f5850c = interfaceC0075a;
        this.f5849b = context;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m3998a() {
        boolean zM4012g;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2173h c2173h = (C2173h) this.f5848a.get();
        synchronized (c2173h) {
            zM4012g = c2173h.m4012g(jCurrentTimeMillis);
        }
        if (!zM4012g) {
            return 1;
        }
        synchronized (c2173h) {
            String strM4009d = c2173h.m4009d(System.currentTimeMillis());
            c2173h.f5855a.edit().putString("last-used-date", strM4009d).commit();
            c2173h.m4011f(strM4009d);
        }
        return 3;
    }

    /* JADX INFO: renamed from: b */
    public final C0813q m3999b() {
        if (!AbstractC2132e.m3983a(this.f5849b)) {
            return AbstractC0511a.m1033r("");
        }
        return AbstractC0511a.m1026d(this.f5852e, new CallableC2167b(this, 0));
    }

    /* JADX INFO: renamed from: c */
    public final void m4000c() {
        if (this.f5851d.size() <= 0) {
            AbstractC0511a.m1033r(null);
        } else if (!AbstractC2132e.m3983a(this.f5849b)) {
            AbstractC0511a.m1033r(null);
        } else {
            AbstractC0511a.m1026d(this.f5852e, new CallableC2167b(this, 1));
        }
    }
}
