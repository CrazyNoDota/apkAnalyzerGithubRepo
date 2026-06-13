package androidx.lifecycle;

import android.os.Looper;
import java.util.Map;
import k.d0;
import l.C0519a;
import l.C0522d;
import m.C0534c;
import m.C0535d;
import m.C0537f;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f2566k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static p f2567l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static p f2568m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2569a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0537f f2570b = new C0537f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2571c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2572d;
    public volatile Object e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f2573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0.c f2577j;

    public p() {
        Object obj = f2566k;
        this.f2573f = obj;
        this.f2577j = new C0.c(10, this);
        this.e = obj;
        this.f2574g = -1;
    }

    public static void a(String str) {
        C0519a.K0().f4668a.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(d0.b("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(o oVar) {
        if (this.f2575h) {
            this.f2576i = true;
            return;
        }
        this.f2575h = true;
        do {
            this.f2576i = false;
            if (oVar != null) {
                if (oVar.f2563b) {
                    int i3 = oVar.f2564c;
                    int i4 = this.f2574g;
                    if (i3 < i4) {
                        oVar.f2564c = i4;
                        oVar.f2562a.t(this.e);
                    }
                }
                oVar = null;
            } else {
                C0537f c0537f = this.f2570b;
                c0537f.getClass();
                C0535d c0535d = new C0535d(c0537f);
                c0537f.f4697h.put(c0535d, Boolean.FALSE);
                while (c0535d.hasNext()) {
                    o oVar2 = (o) ((Map.Entry) c0535d.next()).getValue();
                    if (oVar2.f2563b) {
                        int i5 = oVar2.f2564c;
                        int i6 = this.f2574g;
                        if (i5 < i6) {
                            oVar2.f2564c = i6;
                            oVar2.f2562a.t(this.e);
                        }
                    }
                    if (this.f2576i) {
                        break;
                    }
                }
            }
        } while (this.f2576i);
        this.f2575h = false;
    }

    public final void c(q qVar) {
        Object obj;
        a("observeForever");
        o oVar = new o(this, qVar);
        C0537f c0537f = this.f2570b;
        C0534c c0534cG = c0537f.g(qVar);
        if (c0534cG != null) {
            obj = c0534cG.f4689g;
        } else {
            C0534c c0534c = new C0534c(qVar, oVar);
            c0537f.f4698i++;
            C0534c c0534c2 = c0537f.f4696g;
            if (c0534c2 == null) {
                c0537f.f4695f = c0534c;
                c0537f.f4696g = c0534c;
            } else {
                c0534c2.f4690h = c0534c;
                c0534c.f4691i = c0534c2;
                c0537f.f4696g = c0534c;
            }
            obj = null;
        }
        if (((o) obj) != null) {
            return;
        }
        oVar.a(true);
    }

    public final void d(Object obj) {
        boolean z3;
        synchronized (this.f2569a) {
            z3 = this.f2573f == f2566k;
            this.f2573f = obj;
        }
        if (z3) {
            C0519a c0519aK0 = C0519a.K0();
            C0.c cVar = this.f2577j;
            C0522d c0522d = c0519aK0.f4668a;
            if (c0522d.f4671b == null) {
                synchronized (c0522d.f4670a) {
                    try {
                        if (c0522d.f4671b == null) {
                            c0522d.f4671b = C0522d.K0(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            c0522d.f4671b.post(cVar);
        }
    }

    public final void e(q qVar) {
        a("removeObserver");
        o oVar = (o) this.f2570b.h(qVar);
        if (oVar == null) {
            return;
        }
        oVar.a(false);
    }
}
