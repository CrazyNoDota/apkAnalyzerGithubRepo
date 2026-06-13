package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class h2 extends AbstractC0221i1 {
    private static final h2 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        h2 h2Var = new h2();
        zzb = h2Var;
        AbstractC0221i1.k(h2.class, h2Var);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", T0.f2934h, "zzf"});
        }
        if (i4 == 3) {
            return new h2();
        }
        if (i4 == 4) {
            return new X1(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
