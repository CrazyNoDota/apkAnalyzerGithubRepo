package p095b;

import android.window.BackEvent;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: b.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0991b {

    /* JADX INFO: renamed from: a */
    public final float f2830a;

    /* JADX INFO: renamed from: b */
    public final float f2831b;

    /* JADX INFO: renamed from: c */
    public final float f2832c;

    /* JADX INFO: renamed from: d */
    public final int f2833d;

    public C0991b(BackEvent backEvent) {
        AbstractC0011i.m26e(backEvent, "backEvent");
        C0990a c0990a = C0990a.f2829a;
        float fM2180d = c0990a.m2180d(backEvent);
        float fM2181e = c0990a.m2181e(backEvent);
        float fM2178b = c0990a.m2178b(backEvent);
        int iM2179c = c0990a.m2179c(backEvent);
        this.f2830a = fM2180d;
        this.f2831b = fM2181e;
        this.f2832c = fM2178b;
        this.f2833d = iM2179c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f2830a + ", touchY=" + this.f2831b + ", progress=" + this.f2832c + ", swipeEdge=" + this.f2833d + '}';
    }
}
