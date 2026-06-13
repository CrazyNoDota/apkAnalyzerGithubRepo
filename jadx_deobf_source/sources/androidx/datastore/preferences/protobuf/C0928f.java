package androidx.datastore.preferences.protobuf;

import p003A2.AbstractC0010h;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0928f extends C0930g {

    /* JADX INFO: renamed from: j */
    public final int f2586j;

    /* JADX INFO: renamed from: k */
    public final int f2587k;

    public C0928f(byte[] bArr, int i3, int i4) {
        super(bArr);
        C0930g.m1953h(i3, i3 + i4, bArr.length);
        this.f2586j = i3;
        this.f2587k = i4;
    }

    @Override // androidx.datastore.preferences.protobuf.C0930g
    /* JADX INFO: renamed from: g */
    public final byte mo1941g(int i3) {
        int i4 = this.f2587k;
        if (((i4 - (i3 + 1)) | i3) >= 0) {
            return this.f2592g[this.f2586j + i3];
        }
        if (i3 < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC0010h.m15j("Index < 0: ", i3));
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC0010h.m16k("Index > length: ", i3, ", ", i4));
    }

    @Override // androidx.datastore.preferences.protobuf.C0930g
    /* JADX INFO: renamed from: j */
    public final void mo1942j(byte[] bArr, int i3) {
        System.arraycopy(this.f2592g, this.f2586j, bArr, 0, i3);
    }

    @Override // androidx.datastore.preferences.protobuf.C0930g
    /* JADX INFO: renamed from: k */
    public final int mo1943k() {
        return this.f2586j;
    }

    @Override // androidx.datastore.preferences.protobuf.C0930g
    /* JADX INFO: renamed from: l */
    public final byte mo1944l(int i3) {
        return this.f2592g[this.f2586j + i3];
    }

    @Override // androidx.datastore.preferences.protobuf.C0930g
    public final int size() {
        return this.f2587k;
    }
}
