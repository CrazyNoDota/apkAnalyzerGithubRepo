package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0140d;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0279h extends AbstractC0280i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f3202i;

    public C0279h(byte[] bArr) {
        this.f3206f = 0;
        bArr.getClass();
        this.f3202i = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0280i) || size() != ((AbstractC0280i) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0279h)) {
            return obj.equals(this);
        }
        C0279h c0279h = (C0279h) obj;
        int i3 = this.f3206f;
        int i4 = c0279h.f3206f;
        if (i3 != 0 && i4 != 0 && i3 != i4) {
            return false;
        }
        int size = size();
        if (size > c0279h.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0279h.size()) {
            StringBuilder sbD = k.d0.d(size, "Ran off end of other: 0, ", ", ");
            sbD.append(c0279h.size());
            throw new IllegalArgumentException(sbD.toString());
        }
        int iL = l() + size;
        int iL2 = l();
        int iL3 = c0279h.l();
        while (iL2 < iL) {
            if (this.f3202i[iL2] != c0279h.f3202i[iL3]) {
                return false;
            }
            iL2++;
            iL3++;
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0280i
    public byte g(int i3) {
        return this.f3202i[i3];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0140d(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0280i
    public void j(byte[] bArr, int i3) {
        System.arraycopy(this.f3202i, 0, bArr, 0, i3);
    }

    public int l() {
        return 0;
    }

    public byte m(int i3) {
        return this.f3202i[i3];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC0280i
    public int size() {
        return this.f3202i.length;
    }
}
