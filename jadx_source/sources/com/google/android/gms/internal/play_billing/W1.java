package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class W1 extends AbstractC0221i1 {
    private static final W1 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private String zzf = "";
    private String zzh = "";

    static {
        W1 w12 = new W1();
        zzb = w12;
        AbstractC0221i1.k(W1.class, w12);
    }

    public static /* synthetic */ void n(W1 w12, String str) {
        w12.zzd |= 8;
        w12.zzh = str;
    }

    public static /* synthetic */ void o(W1 w12, String str) {
        str.getClass();
        w12.zzd |= 2;
        w12.zzf = str;
    }

    public static /* synthetic */ void p(W1 w12, int i3) {
        w12.zzd |= 1;
        w12.zze = i3;
    }

    public static /* synthetic */ void q(W1 w12, int i3) {
        w12.zzg = i3 - 1;
        w12.zzd |= 4;
    }

    public static V1 r() {
        return (V1) zzb.f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", T0.f2931d, "zzh"});
        }
        if (i4 == 3) {
            return new W1();
        }
        if (i4 == 4) {
            return new V1(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
