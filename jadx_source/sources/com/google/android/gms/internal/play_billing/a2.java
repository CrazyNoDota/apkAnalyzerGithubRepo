package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends AbstractC0221i1 {
    private static final a2 zzb;
    private int zzd;
    private int zzf;
    private W1 zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private InterfaceC0230l1 zzg = C0224j1.f3032j;
    private InterfaceC0233m1 zzh = D1.f2865j;

    static {
        a2 a2Var = new a2();
        zzb = a2Var;
        AbstractC0221i1.k(a2.class, a2Var);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", T0.f2932f, "zzg", T0.e, "zzh", l2.class, "zzi", "zzj", "zzk"});
        }
        if (i4 == 3) {
            return new a2();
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
