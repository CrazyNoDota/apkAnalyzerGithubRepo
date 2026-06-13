package com.google.crypto.tink.shaded.protobuf;

import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1271g extends C1273h {

    /* JADX INFO: renamed from: j */
    public final int f3344j;

    /* JADX INFO: renamed from: k */
    public final int f3345k;

    public C1271g(byte[] bArr, int i3, int i4) {
        super(bArr);
        AbstractC1275i.m2808h(i3, i3 + i4, bArr.length);
        this.f3344j = i3;
        this.f3345k = i4;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C1273h, com.google.crypto.tink.shaded.protobuf.AbstractC1275i
    /* JADX INFO: renamed from: g */
    public final byte mo2801g(int i3) {
        int i4 = this.f3345k;
        if (((i4 - (i3 + 1)) | i3) >= 0) {
            return this.f3346i[this.f3344j + i3];
        }
        if (i3 < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC0010h.m15j("Index < 0: ", i3));
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC0010h.m16k("Index > length: ", i3, ", ", i4));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C1273h, com.google.crypto.tink.shaded.protobuf.AbstractC1275i
    /* JADX INFO: renamed from: j */
    public final void mo2802j(byte[] bArr, int i3) {
        System.arraycopy(this.f3346i, this.f3344j, bArr, 0, i3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C1273h
    /* JADX INFO: renamed from: l */
    public final int mo2803l() {
        return this.f3344j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C1273h
    /* JADX INFO: renamed from: m */
    public final byte mo2804m(int i3) {
        return this.f3346i[this.f3344j + i3];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C1273h, com.google.crypto.tink.shaded.protobuf.AbstractC1275i
    public final int size() {
        return this.f3345k;
    }
}
