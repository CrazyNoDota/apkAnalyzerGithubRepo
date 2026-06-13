package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class w2 implements A0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakReference f3105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v2 f3106g = new v2(this);

    public w2(u2 u2Var) {
        this.f3105f = new WeakReference(u2Var);
    }

    @Override // com.google.android.gms.internal.play_billing.A0
    public final void a(Runnable runnable, Executor executor) {
        this.f3106g.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        u2 u2Var = (u2) this.f3105f.get();
        boolean zCancel = this.f3106g.cancel(z3);
        if (!zCancel || u2Var == null) {
            return zCancel;
        }
        u2Var.f3093a = null;
        u2Var.f3094b = null;
        u2Var.f3095c.h(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f3106g.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3106g.f3085f instanceof Y0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f3106g.isDone();
    }

    public final String toString() {
        return this.f3106g.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j3, TimeUnit timeUnit) {
        return this.f3106g.get(j3, timeUnit);
    }
}
