package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Y1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1128Y1 extends AbstractC1166i1 {
    private static final C1128Y1 zzb;

    static {
        C1128Y1 c1128y1 = new C1128Y1();
        zzb = c1128y1;
        AbstractC1166i1.m2518k(C1128Y1.class, c1128y1);
    }

    /* JADX INFO: renamed from: n */
    public static C1128Y1 m2409n() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1166i1
    /* JADX INFO: renamed from: d */
    public final Object mo2354d(int i3) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        if (i4 == 2) {
            return new C1069E1(zzb, "\u0004\u0000", null);
        }
        if (i4 == 3) {
            return new C1128Y1();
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
