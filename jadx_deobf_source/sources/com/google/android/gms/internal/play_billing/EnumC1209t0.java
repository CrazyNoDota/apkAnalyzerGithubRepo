package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1209t0 implements Executor {

    /* JADX INFO: renamed from: f */
    public static final EnumC1209t0 f3218f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ EnumC1209t0[] f3219g;

    static {
        EnumC1209t0 enumC1209t0 = new EnumC1209t0("INSTANCE", 0);
        f3218f = enumC1209t0;
        f3219g = new EnumC1209t0[]{enumC1209t0};
    }

    public static EnumC1209t0[] values() {
        return (EnumC1209t0[]) f3219g.clone();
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
