package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class l2 extends AbstractC0221i1 {
    private static final l2 zzb;
    private int zzd;
    private int zzf;
    private InterfaceC0233m1 zze = D1.f2865j;
    private String zzg = "";

    static {
        l2 l2Var = new l2();
        zzb = l2Var;
        AbstractC0221i1.k(l2.class, l2Var);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i4 == 3) {
            return new l2();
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
