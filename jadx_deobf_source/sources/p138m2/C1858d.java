package p138m2;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.WeakHashMap;
import p003A2.AbstractC0011i;
import p033I1.RunnableC0272D;
import p096b0.C1021n;

/* JADX INFO: renamed from: m2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1858d {

    /* JADX INFO: renamed from: a */
    public final C1021n f5193a;

    /* JADX INFO: renamed from: b */
    public final WeakHashMap f5194b = new WeakHashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f5195c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashMap f5196d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final ReferenceQueue f5197e = new ReferenceQueue();

    /* JADX INFO: renamed from: f */
    public final HashMap f5198f = new HashMap();

    /* JADX INFO: renamed from: g */
    public final Handler f5199g;

    /* JADX INFO: renamed from: h */
    public final RunnableC0272D f5200h;

    /* JADX INFO: renamed from: i */
    public long f5201i;

    /* JADX INFO: renamed from: j */
    public boolean f5202j;

    /* JADX INFO: renamed from: k */
    public final long f5203k;

    public C1858d(C1021n c1021n) {
        this.f5193a = c1021n;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f5199g = handler;
        RunnableC0272D runnableC0272D = new RunnableC0272D(8, this);
        this.f5200h = runnableC0272D;
        this.f5201i = 65536L;
        this.f5203k = 3000L;
        handler.postDelayed(runnableC0272D, 3000L);
    }

    /* JADX INFO: renamed from: a */
    public final void m3751a(long j3, Object obj) {
        AbstractC0011i.m26e(obj, "instance");
        m3756f();
        m3753c(j3, obj);
    }

    /* JADX INFO: renamed from: b */
    public final long m3752b(Object obj) {
        AbstractC0011i.m26e(obj, "instance");
        m3756f();
        if (!m3754d(obj)) {
            long j3 = this.f5201i;
            this.f5201i = 1 + j3;
            m3753c(j3, obj);
            return j3;
        }
        throw new IllegalArgumentException(("Instance of " + obj.getClass() + " has already been added.").toString());
    }

    /* JADX INFO: renamed from: c */
    public final void m3753c(long j3, Object obj) {
        if (j3 < 0) {
            throw new IllegalArgumentException(("Identifier must be >= 0: " + j3).toString());
        }
        HashMap map = this.f5195c;
        if (map.containsKey(Long.valueOf(j3))) {
            throw new IllegalArgumentException(("Identifier has already been added: " + j3).toString());
        }
        C1856c c1856c = new C1856c(obj, this.f5197e);
        this.f5194b.put(c1856c, Long.valueOf(j3));
        map.put(Long.valueOf(j3), c1856c);
        this.f5198f.put(c1856c, Long.valueOf(j3));
        this.f5196d.put(Long.valueOf(j3), obj);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3754d(Object obj) {
        m3756f();
        return obj != null && this.f5194b.containsKey(new C1856c(obj));
    }

    /* JADX INFO: renamed from: e */
    public final Object m3755e(long j3) {
        m3756f();
        C1856c c1856c = (C1856c) this.f5195c.get(Long.valueOf(j3));
        if (c1856c != null) {
            return c1856c.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m3756f() {
        if (this.f5202j) {
            Log.w("PigeonInstanceManager", "The manager was used after calls to the PigeonFinalizationListener has been stopped.");
        }
    }
}
