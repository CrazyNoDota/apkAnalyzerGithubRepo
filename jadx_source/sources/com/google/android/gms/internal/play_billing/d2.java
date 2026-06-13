package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class d2 extends AbstractC0221i1 {
    private static final d2 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        d2 d2Var = new d2();
        zzb = d2Var;
        AbstractC0221i1.k(d2.class, d2Var);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i4 == 3) {
            return new d2();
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
