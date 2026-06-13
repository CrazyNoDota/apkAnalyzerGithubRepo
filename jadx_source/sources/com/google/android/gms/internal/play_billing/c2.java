package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class c2 extends AbstractC0221i1 {
    private static final c2 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private int zzg;
    private long zzh;

    static {
        c2 c2Var = new c2();
        zzb = c2Var;
        AbstractC0221i1.k(c2.class, c2Var);
    }

    public static /* synthetic */ void n(c2 c2Var, int i3) {
        c2Var.zzd |= 4;
        c2Var.zzg = i3;
    }

    public static /* synthetic */ void o(c2 c2Var, long j3) {
        c2Var.zzd |= 8;
        c2Var.zzh = j3;
    }

    public static /* synthetic */ void p(c2 c2Var, String str) {
        str.getClass();
        c2Var.zzd |= 2;
        c2Var.zzf = str;
    }

    public static /* synthetic */ void q(c2 c2Var, String str) {
        str.getClass();
        c2Var.zzd |= 1;
        c2Var.zze = str;
    }

    public static b2 r() {
        return (b2) zzb.f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC0221i1
    public final Object d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new E1(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004ဂ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i4 == 3) {
            return new c2();
        }
        if (i4 == 4) {
            return new b2(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
