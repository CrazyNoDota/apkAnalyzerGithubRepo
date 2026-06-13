package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class q2 extends AbstractC0221i1 {
    private static final q2 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;

    static {
        q2 q2Var = new q2();
        zzb = q2Var;
        AbstractC0221i1.k(q2.class, q2Var);
    }

    public static /* synthetic */ void n(q2 q2Var) {
        q2Var.zzd |= 2;
        q2Var.zzf = true;
    }

    public static p2 o() {
        return (p2) zzb.f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i4 == 3) {
            return new q2();
        }
        if (i4 == 4) {
            return new p2(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
