package io.flutter.view;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f4071b;

    public q(r rVar, long j3) {
        this.f4071b = rVar;
        this.f4070a = j3;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j3) {
        long jNanoTime = System.nanoTime() - j3;
        long j4 = jNanoTime < 0 ? 0L : jNanoTime;
        r rVar = this.f4071b;
        rVar.f4074b.onVsync(j4, rVar.f4073a, this.f4070a);
        rVar.f4075c = this;
    }
}
