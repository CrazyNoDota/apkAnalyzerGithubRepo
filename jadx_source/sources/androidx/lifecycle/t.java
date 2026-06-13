package androidx.lifecycle;

import I1.D;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class t implements k {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final t f2578n = new t();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2580g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Handler f2583j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2581h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2582i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m f2584k = new m(this);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final D f2585l = new D(4, this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C.k f2586m = new C.k(28, this);

    public final void a() {
        int i3 = this.f2580g + 1;
        this.f2580g = i3;
        if (i3 == 1) {
            if (this.f2581h) {
                this.f2584k.e(e.ON_RESUME);
                this.f2581h = false;
            } else {
                Handler handler = this.f2583j;
                A2.i.b(handler);
                handler.removeCallbacks(this.f2585l);
            }
        }
    }

    @Override // androidx.lifecycle.k
    public final m e() {
        return this.f2584k;
    }
}
