package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class i2 extends AbstractC0221i1 {
    private static final i2 zzb;
    private InterfaceC0233m1 zzd = D1.f2865j;

    static {
        i2 i2Var = new i2();
        zzb = i2Var;
        AbstractC0221i1.k(i2.class, i2Var);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", h2.class});
        }
        if (i4 == 3) {
            return new i2();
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
