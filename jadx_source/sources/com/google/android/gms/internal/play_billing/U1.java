package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class U1 extends AbstractC0221i1 {
    private static final U1 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;

    static {
        U1 u12 = new U1();
        zzb = u12;
        AbstractC0221i1.k(U1.class, u12);
    }

    public static /* synthetic */ void n(U1 u12, g2 g2Var) {
        u12.zzf = g2Var;
        u12.zze = 2;
    }

    public static /* synthetic */ void o(U1 u12, q2 q2Var) {
        u12.zzf = q2Var;
        u12.zze = 3;
    }

    public static /* synthetic */ void p(U1 u12, int i3) {
        u12.zzg = i3 - 1;
        u12.zzd |= 1;
    }

    public static T1 q() {
        return (T1) zzb.f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", T0.f2930c, g2.class, q2.class, i2.class});
        }
        if (i4 == 3) {
            return new U1();
        }
        if (i4 == 4) {
            return new T1(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
