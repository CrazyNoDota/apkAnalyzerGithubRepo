package p004B;

import android.view.VelocityTracker;

/* JADX INFO: renamed from: B.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0061n {
    /* JADX INFO: renamed from: a */
    public static float m220a(VelocityTracker velocityTracker, int i3) {
        return velocityTracker.getAxisVelocity(i3);
    }

    /* JADX INFO: renamed from: b */
    public static float m221b(VelocityTracker velocityTracker, int i3, int i4) {
        return velocityTracker.getAxisVelocity(i3, i4);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m222c(VelocityTracker velocityTracker, int i3) {
        return velocityTracker.isAxisSupported(i3);
    }
}
