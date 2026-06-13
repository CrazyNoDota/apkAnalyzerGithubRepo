package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0924d;
import java.util.Iterator;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h */
/* JADX INFO: loaded from: classes.dex */
public class C1273h extends AbstractC1275i {

    /* JADX INFO: renamed from: i */
    public final byte[] f3346i;

    public C1273h(byte[] bArr) {
        this.f3350f = 0;
        bArr.getClass();
        this.f3346i = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1275i) || size() != ((AbstractC1275i) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C1273h)) {
            return obj.equals(this);
        }
        C1273h c1273h = (C1273h) obj;
        int i3 = this.f3350f;
        int i4 = c1273h.f3350f;
        if (i3 != 0 && i4 != 0 && i3 != i4) {
            return false;
        }
        int size = size();
        if (size > c1273h.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c1273h.size()) {
            StringBuilder sbM3554d = AbstractC1664d0.m3554d(size, "Ran off end of other: 0, ", ", ");
            sbM3554d.append(c1273h.size());
            throw new IllegalArgumentException(sbM3554d.toString());
        }
        int iMo2803l = mo2803l() + size;
        int iMo2803l2 = mo2803l();
        int iMo2803l3 = c1273h.mo2803l();
        while (iMo2803l2 < iMo2803l) {
            if (this.f3346i[iMo2803l2] != c1273h.f3346i[iMo2803l3]) {
                return false;
            }
            iMo2803l2++;
            iMo2803l3++;
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1275i
    /* JADX INFO: renamed from: g */
    public byte mo2801g(int i3) {
        return this.f3346i[i3];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0924d(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1275i
    /* JADX INFO: renamed from: j */
    public void mo2802j(byte[] bArr, int i3) {
        System.arraycopy(this.f3346i, 0, bArr, 0, i3);
    }

    /* JADX INFO: renamed from: l */
    public int mo2803l() {
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public byte mo2804m(int i3) {
        return this.f3346i[i3];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1275i
    public int size() {
        return this.f3346i.length;
    }
}
