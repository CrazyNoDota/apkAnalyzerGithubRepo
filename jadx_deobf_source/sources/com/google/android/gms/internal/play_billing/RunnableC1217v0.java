package com.google.android.gms.internal.play_billing;

import p009C0.C0098d;
import p009C0.C0110p;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1217v0 implements Runnable {

    /* JADX INFO: renamed from: f */
    public final InterfaceFutureC1056A0 f3241f;

    /* JADX INFO: renamed from: g */
    public final C0110p f3242g;

    public RunnableC1217v0(InterfaceFutureC1056A0 interfaceFutureC1056A0, C0110p c0110p) {
        this.f3241f = interfaceFutureC1056A0;
        this.f3242g = c0110p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r5 = this;
            com.google.android.gms.internal.play_billing.A0 r0 = r5.f3241f
            boolean r1 = r0 instanceof com.google.android.gms.internal.play_billing.AbstractC1092M0
            C0.p r2 = r5.f3242g
            if (r1 == 0) goto L24
            r1 = r0
            com.google.android.gms.internal.play_billing.M0 r1 = (com.google.android.gms.internal.play_billing.AbstractC1092M0) r1
            com.google.android.gms.internal.play_billing.p0 r1 = (com.google.android.gms.internal.play_billing.AbstractC1193p0) r1
            boolean r3 = r1 instanceof com.google.android.gms.internal.play_billing.InterfaceC1177l0
            if (r3 == 0) goto L1c
            java.lang.Object r1 = r1.f3195f
            boolean r3 = r1 instanceof com.google.android.gms.internal.play_billing.C1157g0
            if (r3 == 0) goto L1c
            com.google.android.gms.internal.play_billing.g0 r1 = (com.google.android.gms.internal.play_billing.C1157g0) r1
            java.lang.Throwable r1 = r1.f3153a
            goto L1d
        L1c:
            r1 = 0
        L1d:
            if (r1 != 0) goto L20
            goto L24
        L20:
            r2.m459b(r1)
            return
        L24:
            boolean r1 = r0.isDone()     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
            java.lang.String r3 = "Future was expected to be done: %s"
            if (r1 == 0) goto L7d
            r1 = 0
        L2d:
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L6f java.lang.InterruptedException -> L7b
            if (r1 == 0) goto L3f
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
            r1.interrupt()     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
            goto L3f
        L3b:
            r0 = move-exception
            goto L8b
        L3d:
            r0 = move-exception
            goto L8f
        L3f:
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
            if (r1 <= 0) goto L67
            int r0 = r0.intValue()
            java.lang.Object r1 = r2.f156i
            m0.C r1 = (p136m0.C1785C) r1
            int r3 = r2.f153f
            r1.getClass()
            java.lang.String r4 = "Billing override value was set by a license tester."
            m0.h r0 = p136m0.AbstractC1790H.m3690a(r4, r0)
            r4 = 105(0x69, float:1.47E-43)
            r1.m3678Q(r4, r3, r0)
            java.lang.Object r1 = r2.f154g
            java.util.function.Consumer r1 = (java.util.function.Consumer) r1
            r1.accept(r0)
            goto L6e
        L67:
            java.lang.Object r0 = r2.f155h
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
        L6e:
            return
        L6f:
            r0 = move-exception
            if (r1 != 0) goto L73
            goto L7a
        L73:
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
            r1.interrupt()     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
        L7a:
            throw r0     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
        L7b:
            r1 = 1
            goto L2d
        L7d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
            java.lang.String r0 = com.google.android.gms.internal.play_billing.AbstractC1154f1.m2478f(r3, r0)     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
            throw r1     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
        L8b:
            r2.m459b(r0)
            return
        L8f:
            java.lang.Throwable r0 = r0.getCause()
            r2.m459b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.RunnableC1217v0.run():void");
    }

    public final String toString() {
        C0098d c0098d = new C0098d(RunnableC1217v0.class.getSimpleName());
        C1168j c1168j = new C1168j();
        ((C1168j) c0098d.f126i).f3169b = c1168j;
        c0098d.f126i = c1168j;
        c1168j.f3168a = this.f3242g;
        return c0098d.toString();
    }
}
