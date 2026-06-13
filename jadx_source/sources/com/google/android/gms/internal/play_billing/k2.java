package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class k2 extends AbstractC0221i1 {
    private static final k2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private c2 zzg;
    private d2 zzh;

    static {
        k2 k2Var = new k2();
        zzb = k2Var;
        AbstractC0221i1.k(k2.class, k2Var);
    }

    public static /* synthetic */ void n(k2 k2Var, S1 s1) {
        k2Var.zzf = s1;
        k2Var.zze = 2;
    }

    public static /* synthetic */ void o(k2 k2Var, U1 u12) {
        k2Var.zzf = u12;
        k2Var.zze = 3;
    }

    public static /* synthetic */ void p(k2 k2Var, Y1 y12) {
        y12.getClass();
        k2Var.zzf = y12;
        k2Var.zze = 7;
    }

    public static /* synthetic */ void q(k2 k2Var, c2 c2Var) {
        c2Var.getClass();
        k2Var.zzg = c2Var;
        k2Var.zzd |= 1;
    }

    public static /* synthetic */ void r(k2 k2Var, n2 n2Var) {
        k2Var.zzf = n2Var;
        k2Var.zze = 8;
    }

    public static /* synthetic */ void s(k2 k2Var, o2 o2Var) {
        k2Var.zzf = o2Var;
        k2Var.zze = 4;
    }

    public static j2 t() {
        return (j2) zzb.f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", S1.class, U1.class, o2.class, a2.class, "zzh", Y1.class, n2.class});
        }
        if (i4 == 3) {
            return new k2();
        }
        if (i4 == 4) {
            return new j2(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
