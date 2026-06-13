package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class o2 extends AbstractC0221i1 {
    private static final o2 zzb;
    private int zzd;
    private int zze;

    static {
        o2 o2Var = new o2();
        zzb = o2Var;
        AbstractC0221i1.k(o2.class, o2Var);
    }

    public static o2 n() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", T0.f2935i});
        }
        if (i4 == 3) {
            return new o2();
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
