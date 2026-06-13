package m2;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: m2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0577d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0.n f4961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f4962b = new WeakHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f4963c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f4964d = new HashMap();
    public final ReferenceQueue e = new ReferenceQueue();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f4965f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f4966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I1.D f4967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4969j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f4970k;

    public C0577d(b0.n nVar) {
        this.f4961a = nVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f4966g = handler;
        I1.D d3 = new I1.D(8, this);
        this.f4967h = d3;
        this.f4968i = 65536L;
        this.f4970k = 3000L;
        handler.postDelayed(d3, 3000L);
    }

    public final void a(long j3, Object obj) {
        A2.i.e(obj, "instance");
        f();
        c(j3, obj);
    }

    public final long b(Object obj) {
        A2.i.e(obj, "instance");
        f();
        if (!d(obj)) {
            long j3 = this.f4968i;
            this.f4968i = 1 + j3;
            c(j3, obj);
            return j3;
        }
        throw new IllegalArgumentException(("Instance of " + obj.getClass() + " has already been added.").toString());
    }

    public final void c(long j3, Object obj) {
        if (j3 < 0) {
            throw new IllegalArgumentException(("Identifier must be >= 0: " + j3).toString());
        }
        HashMap map = this.f4963c;
        if (map.containsKey(Long.valueOf(j3))) {
            throw new IllegalArgumentException(("Identifier has already been added: " + j3).toString());
        }
        C0576c c0576c = new C0576c(obj, this.e);
        this.f4962b.put(c0576c, Long.valueOf(j3));
        map.put(Long.valueOf(j3), c0576c);
        this.f4965f.put(c0576c, Long.valueOf(j3));
        this.f4964d.put(Long.valueOf(j3), obj);
    }

    public final boolean d(Object obj) {
        f();
        return obj != null && this.f4962b.containsKey(new C0576c(obj));
    }

    public final Object e(long j3) {
        f();
        C0576c c0576c = (C0576c) this.f4963c.get(Long.valueOf(j3));
        if (c0576c != null) {
            return c0576c.get();
        }
        return null;
    }

    public final void f() {
        if (this.f4969j) {
            Log.w("PigeonInstanceManager", "The manager was used after calls to the PigeonFinalizationListener has been stopped.");
        }
    }
}
