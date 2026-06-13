package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes.dex */
public final class Z0 extends C0197a1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2969i;

    public Z0(byte[] bArr, int i3) {
        super(bArr);
        C0197a1.j(0, i3, bArr.length);
        this.f2969i = i3;
    }

    @Override // com.google.android.gms.internal.play_billing.C0197a1
    public final byte g(int i3) {
        int i4 = this.f2969i;
        if (((i4 - (i3 + 1)) | i3) >= 0) {
            return this.f2981g[i3];
        }
        if (i3 < 0) {
            throw new ArrayIndexOutOfBoundsException(A2.h.j("Index < 0: ", i3));
        }
        throw new ArrayIndexOutOfBoundsException(A2.h.k("Index > length: ", i3, ", ", i4));
    }

    @Override // com.google.android.gms.internal.play_billing.C0197a1
    public final byte h(int i3) {
        return this.f2981g[i3];
    }

    @Override // com.google.android.gms.internal.play_billing.C0197a1
    public final int i() {
        return this.f2969i;
    }
}
