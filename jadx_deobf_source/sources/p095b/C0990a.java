package p095b;

import android.window.BackEvent;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: b.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0990a {

    /* JADX INFO: renamed from: a */
    public static final C0990a f2829a = new C0990a();

    /* JADX INFO: renamed from: a */
    public final BackEvent m2177a(float f2, float f3, float f4, int i3) {
        return new BackEvent(f2, f3, f4, i3);
    }

    /* JADX INFO: renamed from: b */
    public final float m2178b(BackEvent backEvent) {
        AbstractC0011i.m26e(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    /* JADX INFO: renamed from: c */
    public final int m2179c(BackEvent backEvent) {
        AbstractC0011i.m26e(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    /* JADX INFO: renamed from: d */
    public final float m2180d(BackEvent backEvent) {
        AbstractC0011i.m26e(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    /* JADX INFO: renamed from: e */
    public final float m2181e(BackEvent backEvent) {
        AbstractC0011i.m26e(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
