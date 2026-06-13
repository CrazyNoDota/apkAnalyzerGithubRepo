package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class g2 extends AbstractC0221i1 {
    private static final g2 zzb;
    private int zzd;
    private int zze;

    static {
        g2 g2Var = new g2();
        zzb = g2Var;
        AbstractC0221i1.k(g2.class, g2Var);
    }

    public static /* synthetic */ void n(g2 g2Var, int i3) {
        g2Var.zze = i3 - 1;
        g2Var.zzd |= 1;
    }

    public static e2 o() {
        return (e2) zzb.f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", T0.f2933g});
        }
        if (i4 == 3) {
            return new g2();
        }
        if (i4 == 4) {
            return new e2(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
