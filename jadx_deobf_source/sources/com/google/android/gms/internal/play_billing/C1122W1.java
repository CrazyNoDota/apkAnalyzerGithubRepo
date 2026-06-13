package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.W1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1122W1 extends AbstractC1166i1 {
    private static final C1122W1 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private String zzf = "";
    private String zzh = "";

    static {
        C1122W1 c1122w1 = new C1122W1();
        zzb = c1122w1;
        AbstractC1166i1.m2518k(C1122W1.class, c1122w1);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m2403n(C1122W1 c1122w1, String str) {
        c1122w1.zzd |= 8;
        c1122w1.zzh = str;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m2404o(C1122W1 c1122w1, String str) {
        str.getClass();
        c1122w1.zzd |= 2;
        c1122w1.zzf = str;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m2405p(C1122W1 c1122w1, int i3) {
        c1122w1.zzd |= 1;
        c1122w1.zze = i3;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m2406q(C1122W1 c1122w1, int i3) {
        c1122w1.zzg = i3 - 1;
        c1122w1.zzd |= 4;
    }

    /* JADX INFO: renamed from: r */
    public static C1119V1 m2407r() {
        return (C1119V1) zzb.m2522f();
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", C1112T0.f3071d, "zzh"});
        }
        if (i4 == 3) {
            return new C1122W1();
        }
        if (i4 == 4) {
            return new C1119V1(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
