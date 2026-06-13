package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1179l2 extends AbstractC1166i1 {
    private static final C1179l2 zzb;
    private int zzd;
    private int zzf;
    private InterfaceC1182m1 zze = C1066D1.f3003j;
    private String zzg = "";

    static {
        C1179l2 c1179l2 = new C1179l2();
        zzb = c1179l2;
        AbstractC1166i1.m2518k(C1179l2.class, c1179l2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i4 == 3) {
            return new C1179l2();
        }
        if (i4 == 4) {
            return new C1125X1(zzb);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
