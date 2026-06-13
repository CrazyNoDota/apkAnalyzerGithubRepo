package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1143c2 extends AbstractC1166i1 {
    private static final C1143c2 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private int zzg;
    private long zzh;

    static {
        C1143c2 c1143c2 = new C1143c2();
        zzb = c1143c2;
        AbstractC1166i1.m2518k(C1143c2.class, c1143c2);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m2450n(C1143c2 c1143c2, int i3) {
        c1143c2.zzd |= 4;
        c1143c2.zzg = i3;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m2451o(C1143c2 c1143c2, long j3) {
        c1143c2.zzd |= 8;
        c1143c2.zzh = j3;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m2452p(C1143c2 c1143c2, String str) {
        str.getClass();
        c1143c2.zzd |= 2;
        c1143c2.zzf = str;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m2453q(C1143c2 c1143c2, String str) {
        str.getClass();
        c1143c2.zzd |= 1;
        c1143c2.zze = str;
    }

    /* JADX INFO: renamed from: r */
    public static C1139b2 m2454r() {
        return (C1139b2) zzb.m2522f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004ဂ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i4 == 3) {
            return new C1143c2();
        }
        if (i4 == 4) {
            return new C1139b2(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
