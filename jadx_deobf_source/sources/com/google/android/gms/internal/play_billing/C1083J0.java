package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.J0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1083J0 extends AbstractC1213u0 {

    /* JADX INFO: renamed from: m */
    public InterfaceFutureC1056A0 f3030m;

    /* JADX INFO: renamed from: n */
    public ScheduledFuture f3031n;

    @Override // com.google.android.gms.internal.play_billing.AbstractC1193p0
    /* JADX INFO: renamed from: b */
    public final String mo2295b() {
        InterfaceFutureC1056A0 interfaceFutureC1056A0 = this.f3030m;
        ScheduledFuture scheduledFuture = this.f3031n;
        if (interfaceFutureC1056A0 == null) {
            return null;
        }
        String strM3552b = AbstractC1664d0.m3552b("inputFuture=[", interfaceFutureC1056A0.toString(), "]");
        if (scheduledFuture == null) {
            return strM3552b;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return strM3552b;
        }
        return strM3552b + ", remaining delay=[" + delay + " ms]";
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1193p0
    /* JADX INFO: renamed from: c */
    public final void mo2338c() {
        InterfaceFutureC1056A0 interfaceFutureC1056A0 = this.f3030m;
        if ((interfaceFutureC1056A0 != null) & (this.f3195f instanceof C1149e0)) {
            Object obj = this.f3195f;
            interfaceFutureC1056A0.cancel((obj instanceof C1149e0) && ((C1149e0) obj).f3137a);
        }
        ScheduledFuture scheduledFuture = this.f3031n;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f3030m = null;
        this.f3031n = null;
    }
}
