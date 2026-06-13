package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0978o {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0980q f2688a;

    /* JADX INFO: renamed from: b */
    public boolean f2689b;

    /* JADX INFO: renamed from: c */
    public int f2690c = -1;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0979p f2691d;

    public C0978o(C0979p c0979p, InterfaceC0980q interfaceC0980q) {
        this.f2691d = c0979p;
        this.f2688a = interfaceC0980q;
    }

    /* JADX INFO: renamed from: a */
    public final void m2125a(boolean z3) {
        if (z3 == this.f2689b) {
            return;
        }
        this.f2689b = z3;
        int i3 = z3 ? 1 : -1;
        C0979p c0979p = this.f2691d;
        int i4 = c0979p.f2697c;
        c0979p.f2697c = i3 + i4;
        if (!c0979p.f2698d) {
            c0979p.f2698d = true;
            while (true) {
                try {
                    int i5 = c0979p.f2697c;
                    if (i4 == i5) {
                        break;
                    } else {
                        i4 = i5;
                    }
                } finally {
                    c0979p.f2698d = false;
                }
            }
        }
        if (this.f2689b) {
            c0979p.m2127b(this);
        }
    }
}
