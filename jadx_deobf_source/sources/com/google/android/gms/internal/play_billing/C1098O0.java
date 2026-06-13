package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.O0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1098O0 extends AbstractC1166i1 {
    private static final C1098O0 zzb;
    private int zzd;
    private C1109S0 zze;
    private C1109S0 zzf;
    private int zzg;

    static {
        C1098O0 c1098o0 = new C1098O0();
        zzb = c1098o0;
        AbstractC1166i1.m2518k(C1098O0.class, c1098o0);
    }

    /* JADX INFO: renamed from: n */
    public static C1095N0 m2352n() {
        return (C1095N0) zzb.m2522f();
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m2353o(C1098O0 c1098o0, C1109S0 c1109s0) {
        c1098o0.zze = c1109s0;
        c1098o0.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", C1112T0.f3069b});
        }
        if (i4 == 3) {
            return new C1098O0();
        }
        if (i4 == 4) {
            return new C1095N0(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
