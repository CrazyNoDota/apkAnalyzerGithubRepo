package com.google.android.gms.internal.play_billing;

import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1130Z0 extends C1134a1 {

    /* JADX INFO: renamed from: i */
    public final int f3110i;

    public C1130Z0(byte[] bArr, int i3) {
        super(bArr);
        C1134a1.m2416j(0, i3, bArr.length);
        this.f3110i = i3;
    }

    @Override // com.google.android.gms.internal.play_billing.C1134a1
    /* JADX INFO: renamed from: g */
    public final byte mo2410g(int i3) {
        int i4 = this.f3110i;
        if (((i4 - (i3 + 1)) | i3) >= 0) {
            return this.f3122g[i3];
        }
        if (i3 < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC0010h.m15j("Index < 0: ", i3));
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC0010h.m16k("Index > length: ", i3, ", ", i4));
    }

    @Override // com.google.android.gms.internal.play_billing.C1134a1
    /* JADX INFO: renamed from: h */
    public final byte mo2411h(int i3) {
        return this.f3122g[i3];
    }

    @Override // com.google.android.gms.internal.play_billing.C1134a1
    /* JADX INFO: renamed from: i */
    public final int mo2412i() {
        return this.f3110i;
    }
}
