package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.S0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1109S0 extends AbstractC1166i1 {
    private static final C1109S0 zzb;
    private int zzd;
    private String zze = "";

    static {
        C1109S0 c1109s0 = new C1109S0();
        zzb = c1109s0;
        AbstractC1166i1.m2518k(C1109S0.class, c1109s0);
    }

    /* JADX INFO: renamed from: n */
    public static C1106R0 m2384n() {
        return (C1106R0) zzb.m2522f();
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m2385o(C1109S0 c1109s0, String str) {
        c1109s0.zzd |= 1;
        c1109s0.zze = str;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i4 == 3) {
            return new C1109S0();
        }
        if (i4 == 4) {
            return new C1106R0(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
