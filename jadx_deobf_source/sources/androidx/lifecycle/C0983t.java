package androidx.lifecycle;

import android.os.Handler;
import p003A2.AbstractC0011i;
import p008C.C0087k;
import p033I1.RunnableC0272D;

/* JADX INFO: renamed from: androidx.lifecycle.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0983t implements InterfaceC0974k {

    /* JADX INFO: renamed from: n */
    public static final C0983t f2705n = new C0983t();

    /* JADX INFO: renamed from: f */
    public int f2706f;

    /* JADX INFO: renamed from: g */
    public int f2707g;

    /* JADX INFO: renamed from: j */
    public Handler f2710j;

    /* JADX INFO: renamed from: h */
    public boolean f2708h = true;

    /* JADX INFO: renamed from: i */
    public boolean f2709i = true;

    /* JADX INFO: renamed from: k */
    public final C0976m f2711k = new C0976m(this);

    /* JADX INFO: renamed from: l */
    public final RunnableC0272D f2712l = new RunnableC0272D(4, this);

    /* JADX INFO: renamed from: m */
    public final C0087k f2713m = new C0087k(28, this);

    /* JADX INFO: renamed from: a */
    public final void m2132a() {
        int i3 = this.f2707g + 1;
        this.f2707g = i3;
        if (i3 == 1) {
            if (this.f2708h) {
                this.f2711k.m2122e(EnumC0968e.ON_RESUME);
                this.f2708h = false;
            } else {
                Handler handler = this.f2710j;
                AbstractC0011i.m23b(handler);
                handler.removeCallbacks(this.f2712l);
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC0974k
    /* JADX INFO: renamed from: e */
    public final C0976m mo1122e() {
        return this.f2711k;
    }
}
