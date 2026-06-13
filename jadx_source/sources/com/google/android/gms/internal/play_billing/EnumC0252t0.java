package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0252t0 implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC0252t0 f3077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC0252t0[] f3078g;

    static {
        EnumC0252t0 enumC0252t0 = new EnumC0252t0("INSTANCE", 0);
        f3077f = enumC0252t0;
        f3078g = new EnumC0252t0[]{enumC0252t0};
    }

    public static EnumC0252t0[] values() {
        return (EnumC0252t0[]) f3078g.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
