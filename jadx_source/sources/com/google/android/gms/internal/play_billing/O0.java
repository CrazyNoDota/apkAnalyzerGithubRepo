package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class O0 extends AbstractC0221i1 {
    private static final O0 zzb;
    private int zzd;
    private S0 zze;
    private S0 zzf;
    private int zzg;

    static {
        O0 o02 = new O0();
        zzb = o02;
        AbstractC0221i1.k(O0.class, o02);
    }

    public static N0 n() {
        return (N0) zzb.f();
    }

    public static /* synthetic */ void o(O0 o02, S0 s02) {
        o02.zze = s02;
        o02.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", T0.f2929b});
        }
        if (i4 == 3) {
            return new O0();
        }
        if (i4 == 4) {
            return new N0(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
