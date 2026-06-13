package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0142f extends C0143g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2467k;

    public C0142f(byte[] bArr, int i3, int i4) {
        super(bArr);
        C0143g.h(i3, i3 + i4, bArr.length);
        this.f2466j = i3;
        this.f2467k = i4;
    }

    @Override // androidx.datastore.preferences.protobuf.C0143g
    public final byte g(int i3) {
        int i4 = this.f2467k;
        if (((i4 - (i3 + 1)) | i3) >= 0) {
            return this.f2472g[this.f2466j + i3];
        }
        if (i3 < 0) {
            throw new ArrayIndexOutOfBoundsException(A2.h.j("Index < 0: ", i3));
        }
        throw new ArrayIndexOutOfBoundsException(A2.h.k("Index > length: ", i3, ", ", i4));
    }

    @Override // androidx.datastore.preferences.protobuf.C0143g
    public final void j(byte[] bArr, int i3) {
        System.arraycopy(this.f2472g, this.f2466j, bArr, 0, i3);
    }

    @Override // androidx.datastore.preferences.protobuf.C0143g
    public final int k() {
        return this.f2466j;
    }

    @Override // androidx.datastore.preferences.protobuf.C0143g
    public final byte l(int i3) {
        return this.f2472g[this.f2466j + i3];
    }

    @Override // androidx.datastore.preferences.protobuf.C0143g
    public final int size() {
        return this.f2467k;
    }
}
