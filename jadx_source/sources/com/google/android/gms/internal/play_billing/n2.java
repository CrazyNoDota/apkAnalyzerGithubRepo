package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class n2 extends AbstractC0221i1 {
    private static final n2 zzb;
    private int zzd;
    private W1 zze;

    static {
        n2 n2Var = new n2();
        zzb = n2Var;
        AbstractC0221i1.k(n2.class, n2Var);
    }

    public static /* synthetic */ void n(n2 n2Var, W1 w12) {
        n2Var.zze = w12;
        n2Var.zzd |= 1;
    }

    public static m2 o() {
        return (m2) zzb.f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i4 == 3) {
            return new n2();
        }
        if (i4 == 4) {
            return new m2(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
