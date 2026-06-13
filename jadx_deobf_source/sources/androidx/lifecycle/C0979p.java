package androidx.lifecycle;

import android.os.Looper;
import java.util.Map;
import p009C0.RunnableC0097c;
import p128k.AbstractC1664d0;
import p132l.C1763a;
import p132l.C1766d;
import p135m.C1779c;
import p135m.C1780d;
import p135m.C1782f;

/* JADX INFO: renamed from: androidx.lifecycle.p */
/* JADX INFO: loaded from: classes.dex */
public class C0979p {

    /* JADX INFO: renamed from: k */
    public static final Object f2692k = new Object();

    /* JADX INFO: renamed from: l */
    public static C0979p f2693l;

    /* JADX INFO: renamed from: m */
    public static C0979p f2694m;

    /* JADX INFO: renamed from: a */
    public final Object f2695a = new Object();

    /* JADX INFO: renamed from: b */
    public final C1782f f2696b = new C1782f();

    /* JADX INFO: renamed from: c */
    public int f2697c = 0;

    /* JADX INFO: renamed from: d */
    public boolean f2698d;

    /* JADX INFO: renamed from: e */
    public volatile Object f2699e;

    /* JADX INFO: renamed from: f */
    public volatile Object f2700f;

    /* JADX INFO: renamed from: g */
    public int f2701g;

    /* JADX INFO: renamed from: h */
    public boolean f2702h;

    /* JADX INFO: renamed from: i */
    public boolean f2703i;

    /* JADX INFO: renamed from: j */
    public final RunnableC0097c f2704j;

    public C0979p() {
        Object obj = f2692k;
        this.f2700f = obj;
        this.f2704j = new RunnableC0097c(10, this);
        this.f2699e = obj;
        this.f2701g = -1;
    }

    /* JADX INFO: renamed from: a */
    public static void m2126a(String str) {
        C1763a.m3665K0().f4885a.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(AbstractC1664d0.m3552b("Cannot invoke ", str, " on a background thread"));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2127b(C0978o c0978o) {
        if (this.f2702h) {
            this.f2703i = true;
            return;
        }
        this.f2702h = true;
        do {
            this.f2703i = false;
            if (c0978o != null) {
                if (c0978o.f2689b) {
                    int i3 = c0978o.f2690c;
                    int i4 = this.f2701g;
                    if (i3 < i4) {
                        c0978o.f2690c = i4;
                        c0978o.f2688a.mo924t(this.f2699e);
                    }
                }
                c0978o = null;
            } else {
                C1782f c1782f = this.f2696b;
                c1782f.getClass();
                C1780d c1780d = new C1780d(c1782f);
                c1782f.f4914h.put(c1780d, Boolean.FALSE);
                while (c1780d.hasNext()) {
                    C0978o c0978o2 = (C0978o) ((Map.Entry) c1780d.next()).getValue();
                    if (c0978o2.f2689b) {
                        int i5 = c0978o2.f2690c;
                        int i6 = this.f2701g;
                        if (i5 < i6) {
                            c0978o2.f2690c = i6;
                            c0978o2.f2688a.mo924t(this.f2699e);
                        }
                    }
                    if (this.f2703i) {
                        break;
                    }
                }
            }
        } while (this.f2703i);
        this.f2702h = false;
    }

    /* JADX INFO: renamed from: c */
    public final void m2128c(InterfaceC0980q interfaceC0980q) {
        Object obj;
        m2126a("observeForever");
        C0978o c0978o = new C0978o(this, interfaceC0980q);
        C1782f c1782f = this.f2696b;
        C1779c c1779cMo3669g = c1782f.mo3669g(interfaceC0980q);
        if (c1779cMo3669g != null) {
            obj = c1779cMo3669g.f4906g;
        } else {
            C1779c c1779c = new C1779c(interfaceC0980q, c0978o);
            c1782f.f4915i++;
            C1779c c1779c2 = c1782f.f4913g;
            if (c1779c2 == null) {
                c1782f.f4912f = c1779c;
                c1782f.f4913g = c1779c;
            } else {
                c1779c2.f4907h = c1779c;
                c1779c.f4908i = c1779c2;
                c1782f.f4913g = c1779c;
            }
            obj = null;
        }
        if (((C0978o) obj) != null) {
            return;
        }
        c0978o.m2125a(true);
    }

    /* JADX INFO: renamed from: d */
    public final void m2129d(Object obj) {
        boolean z3;
        synchronized (this.f2695a) {
            z3 = this.f2700f == f2692k;
            this.f2700f = obj;
        }
        if (z3) {
            C1763a c1763aM3665K0 = C1763a.m3665K0();
            RunnableC0097c runnableC0097c = this.f2704j;
            C1766d c1766d = c1763aM3665K0.f4885a;
            if (c1766d.f4888b == null) {
                synchronized (c1766d.f4887a) {
                    try {
                        if (c1766d.f4888b == null) {
                            c1766d.f4888b = C1766d.m3667K0(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            c1766d.f4888b.post(runnableC0097c);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2130e(InterfaceC0980q interfaceC0980q) {
        m2126a("removeObserver");
        C0978o c0978o = (C0978o) this.f2696b.mo3670h(interfaceC0980q);
        if (c0978o == null) {
            return;
        }
        c0978o.m2125a(false);
    }
}
