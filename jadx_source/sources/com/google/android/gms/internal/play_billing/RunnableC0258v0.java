package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0258v0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A0 f3100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0.p f3101g;

    public RunnableC0258v0(A0 a02, C0.p pVar) {
        this.f3100f = a02;
        this.f3101g = pVar;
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
            com.google.android.gms.internal.play_billing.A0 r0 = r5.f3100f
            boolean r1 = r0 instanceof com.google.android.gms.internal.play_billing.M0
            C0.p r2 = r5.f3101g
            if (r1 == 0) goto L24
            r1 = r0
            com.google.android.gms.internal.play_billing.M0 r1 = (com.google.android.gms.internal.play_billing.M0) r1
            com.google.android.gms.internal.play_billing.p0 r1 = (com.google.android.gms.internal.play_billing.AbstractC0241p0) r1
            boolean r3 = r1 instanceof com.google.android.gms.internal.play_billing.InterfaceC0229l0
            if (r3 == 0) goto L1c
            java.lang.Object r1 = r1.f3054f
            boolean r3 = r1 instanceof com.google.android.gms.internal.play_billing.C0214g0
            if (r3 == 0) goto L1c
            com.google.android.gms.internal.play_billing.g0 r1 = (com.google.android.gms.internal.play_billing.C0214g0) r1
            java.lang.Throwable r1 = r1.f3012a
            goto L1d
        L1c:
            r1 = 0
        L1d:
            if (r1 != 0) goto L20
            goto L24
        L20:
            r2.b(r1)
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
            java.lang.Object r1 = r2.f145i
            m0.C r1 = (m0.C) r1
            int r3 = r2.f142f
            r1.getClass()
            java.lang.String r4 = "Billing override value was set by a license tester."
            m0.h r0 = m0.H.a(r4, r0)
            r4 = 105(0x69, float:1.47E-43)
            r1.Q(r4, r3, r0)
            java.lang.Object r1 = r2.f143g
            java.util.function.Consumer r1 = (java.util.function.Consumer) r1
            r1.accept(r0)
            goto L6e
        L67:
            java.lang.Object r0 = r2.f144h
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
            java.lang.String r0 = com.google.android.gms.internal.play_billing.AbstractC0212f1.f(r3, r0)     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
            throw r1     // Catch: java.lang.Throwable -> L3b java.util.concurrent.ExecutionException -> L3d
        L8b:
            r2.b(r0)
            return
        L8f:
            java.lang.Throwable r0 = r0.getCause()
            r2.b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.RunnableC0258v0.run():void");
    }

    public final String toString() {
        C0.d dVar = new C0.d(RunnableC0258v0.class.getSimpleName());
        C0222j c0222j = new C0222j();
        ((C0222j) dVar.f117i).f3028b = c0222j;
        dVar.f117i = c0222j;
        c0222j.f3027a = this.f3101g;
        return dVar.toString();
    }
}
