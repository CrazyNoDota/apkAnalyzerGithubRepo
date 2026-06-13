package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class S0 extends AbstractC0221i1 {
    private static final S0 zzb;
    private int zzd;
    private String zze = "";

    static {
        S0 s02 = new S0();
        zzb = s02;
        AbstractC0221i1.k(S0.class, s02);
    }

    public static R0 n() {
        return (R0) zzb.f();
    }

    public static /* synthetic */ void o(S0 s02, String str) {
        s02.zzd |= 1;
        s02.zze = str;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i4 == 3) {
            return new S0();
        }
        if (i4 == 4) {
            return new R0(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
