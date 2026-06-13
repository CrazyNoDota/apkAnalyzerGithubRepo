package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0278g extends C0279h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3201k;

    public C0278g(byte[] bArr, int i3, int i4) {
        super(bArr);
        AbstractC0280i.h(i3, i3 + i4, bArr.length);
        this.f3200j = i3;
        this.f3201k = i4;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0279h, com.google.crypto.tink.shaded.protobuf.AbstractC0280i
    public final byte g(int i3) {
        int i4 = this.f3201k;
        if (((i4 - (i3 + 1)) | i3) >= 0) {
            return this.f3202i[this.f3200j + i3];
        }
        if (i3 < 0) {
            throw new ArrayIndexOutOfBoundsException(A2.h.j("Index < 0: ", i3));
        }
        throw new ArrayIndexOutOfBoundsException(A2.h.k("Index > length: ", i3, ", ", i4));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0279h, com.google.crypto.tink.shaded.protobuf.AbstractC0280i
    public final void j(byte[] bArr, int i3) {
        System.arraycopy(this.f3202i, this.f3200j, bArr, 0, i3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0279h
    public final int l() {
        return this.f3200j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0279h
    public final byte m(int i3) {
        return this.f3202i[this.f3200j + i3];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C0279h, com.google.crypto.tink.shaded.protobuf.AbstractC0280i
    public final int size() {
        return this.f3201k;
    }
}
