package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class J0 extends AbstractC0255u0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public A0 f2892m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ScheduledFuture f2893n;

    @Override // com.google.android.gms.internal.play_billing.AbstractC0241p0
    public final String b() {
        A0 a02 = this.f2892m;
        ScheduledFuture scheduledFuture = this.f2893n;
        if (a02 == null) {
            return null;
        }
        String strB = k.d0.b("inputFuture=[", a02.toString(), "]");
        if (scheduledFuture == null) {
            return strB;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return strB;
        }
        return strB + ", remaining delay=[" + delay + " ms]";
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0241p0
    public final void c() {
        A0 a02 = this.f2892m;
        if ((a02 != null) & (this.f3054f instanceof C0208e0)) {
            Object obj = this.f3054f;
            a02.cancel((obj instanceof C0208e0) && ((C0208e0) obj).f2996a);
        }
        ScheduledFuture scheduledFuture = this.f2893n;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f2892m = null;
        this.f2893n = null;
    }
}
