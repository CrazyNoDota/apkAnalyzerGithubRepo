package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1223w2 implements InterfaceFutureC1056A0 {

    /* JADX INFO: renamed from: f */
    public final WeakReference f3246f;

    /* JADX INFO: renamed from: g */
    public final C1219v2 f3247g = new C1219v2(this);

    public C1223w2(C1215u2 c1215u2) {
        this.f3246f = new WeakReference(c1215u2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC1056A0
    /* JADX INFO: renamed from: a */
    public final void mo2275a(Runnable runnable, Executor executor) {
        this.f3247g.mo2275a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        C1215u2 c1215u2 = (C1215u2) this.f3246f.get();
        boolean zCancel = this.f3247g.cancel(z3);
        if (!zCancel || c1215u2 == null) {
            return zCancel;
        }
        c1215u2.f3234a = null;
        c1215u2.f3235b = null;
        c1215u2.f3236c.m2606h(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f3247g.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3247g.f3226f instanceof C1127Y0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f3247g.isDone();
    }

    public final String toString() {
        return this.f3247g.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j3, TimeUnit timeUnit) {
        return this.f3247g.get(j3, timeUnit);
    }
}
