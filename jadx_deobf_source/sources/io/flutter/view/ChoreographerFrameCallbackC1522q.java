package io.flutter.view;

import android.view.Choreographer;

/* JADX INFO: renamed from: io.flutter.view.q */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC1522q implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a */
    public long f4258a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1523r f4259b;

    public ChoreographerFrameCallbackC1522q(C1523r c1523r, long j3) {
        this.f4259b = c1523r;
        this.f4258a = j3;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j3) {
        long jNanoTime = System.nanoTime() - j3;
        long j4 = jNanoTime < 0 ? 0L : jNanoTime;
        C1523r c1523r = this.f4259b;
        c1523r.f4263b.onVsync(j4, c1523r.f4262a, this.f4258a);
        c1523r.f4264c = this;
    }
}
