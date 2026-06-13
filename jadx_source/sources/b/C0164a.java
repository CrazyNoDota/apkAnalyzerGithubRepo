package b;

import android.window.BackEvent;

/* JADX INFO: renamed from: b.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0164a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0164a f2697a = new C0164a();

    public final BackEvent a(float f2, float f3, float f4, int i3) {
        return new BackEvent(f2, f3, f4, i3);
    }

    public final float b(BackEvent backEvent) {
        A2.i.e(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public final int c(BackEvent backEvent) {
        A2.i.e(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public final float d(BackEvent backEvent) {
        A2.i.e(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public final float e(BackEvent backEvent) {
        A2.i.e(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
