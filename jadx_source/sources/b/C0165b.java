package b;

import android.window.BackEvent;

/* JADX INFO: renamed from: b.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0165b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2701d;

    public C0165b(BackEvent backEvent) {
        A2.i.e(backEvent, "backEvent");
        C0164a c0164a = C0164a.f2697a;
        float fD = c0164a.d(backEvent);
        float fE = c0164a.e(backEvent);
        float fB = c0164a.b(backEvent);
        int iC = c0164a.c(backEvent);
        this.f2698a = fD;
        this.f2699b = fE;
        this.f2700c = fB;
        this.f2701d = iC;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f2698a + ", touchY=" + this.f2699b + ", progress=" + this.f2700c + ", swipeEdge=" + this.f2701d + '}';
    }
}
