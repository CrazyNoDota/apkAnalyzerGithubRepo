package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import p003A2.AbstractC0010h;
import p046M0.AbstractC0511a;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g */
/* JADX INFO: loaded from: classes.dex */
public class C0930g implements Iterable, Serializable {

    /* JADX INFO: renamed from: h */
    public static final C0930g f2589h = new C0930g(AbstractC0959x.f2664b);

    /* JADX INFO: renamed from: i */
    public static final C0926e f2590i;

    /* JADX INFO: renamed from: f */
    public int f2591f = 0;

    /* JADX INFO: renamed from: g */
    public final byte[] f2592g;

    static {
        f2590i = AbstractC0922c.m1932a() ? new C0926e(1) : new C0926e(0);
    }

    public C0930g(byte[] bArr) {
        bArr.getClass();
        this.f2592g = bArr;
    }

    /* JADX INFO: renamed from: h */
    public static int m1953h(int i3, int i4, int i5) {
        int i6 = i4 - i3;
        if ((i3 | i4 | i6 | (i5 - i4)) >= 0) {
            return i6;
        }
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m14i(i3, "Beginning index: ", " < 0"));
        }
        if (i4 < i3) {
            throw new IndexOutOfBoundsException(AbstractC0010h.m16k("Beginning index larger than ending index: ", i3, ", ", i4));
        }
        throw new IndexOutOfBoundsException(AbstractC0010h.m16k("End index: ", i4, " >= ", i5));
    }

    /* JADX INFO: renamed from: i */
    public static C0930g m1954i(byte[] bArr, int i3, int i4) {
        byte[] bArrCopyOfRange;
        m1953h(i3, i3 + i4, bArr.length);
        switch (f2590i.f2585a) {
            case 0:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, i4 + i3);
                break;
            default:
                bArrCopyOfRange = new byte[i4];
                System.arraycopy(bArr, i3, bArrCopyOfRange, 0, i4);
                break;
        }
        return new C0930g(bArrCopyOfRange);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0930g) || size() != ((C0930g) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0930g)) {
            return obj.equals(this);
        }
        C0930g c0930g = (C0930g) obj;
        int i3 = this.f2591f;
        int i4 = c0930g.f2591f;
        if (i3 != 0 && i4 != 0 && i3 != i4) {
            return false;
        }
        int size = size();
        if (size > c0930g.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0930g.size()) {
            StringBuilder sbM3554d = AbstractC1664d0.m3554d(size, "Ran off end of other: 0, ", ", ");
            sbM3554d.append(c0930g.size());
            throw new IllegalArgumentException(sbM3554d.toString());
        }
        int iMo1943k = mo1943k() + size;
        int iMo1943k2 = mo1943k();
        int iMo1943k3 = c0930g.mo1943k();
        while (iMo1943k2 < iMo1943k) {
            if (this.f2592g[iMo1943k2] != c0930g.f2592g[iMo1943k3]) {
                return false;
            }
            iMo1943k2++;
            iMo1943k3++;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public byte mo1941g(int i3) {
        return this.f2592g[i3];
    }

    public final int hashCode() {
        int i3 = this.f2591f;
        if (i3 == 0) {
            int size = size();
            int iMo1943k = mo1943k();
            int i4 = size;
            for (int i5 = iMo1943k; i5 < iMo1943k + size; i5++) {
                i4 = (i4 * 31) + this.f2592g[i5];
            }
            i3 = i4 == 0 ? 1 : i4;
            this.f2591f = i3;
        }
        return i3;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0924d(this);
    }

    /* JADX INFO: renamed from: j */
    public void mo1942j(byte[] bArr, int i3) {
        System.arraycopy(this.f2592g, 0, bArr, 0, i3);
    }

    /* JADX INFO: renamed from: k */
    public int mo1943k() {
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public byte mo1944l(int i3) {
        return this.f2592g[i3];
    }

    public int size() {
        return this.f2592g.length;
    }

    public final String toString() {
        C0930g c0928f;
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = AbstractC0511a.m1031o(this);
        } else {
            StringBuilder sb = new StringBuilder();
            int iM1953h = m1953h(0, 47, size());
            if (iM1953h == 0) {
                c0928f = f2589h;
            } else {
                c0928f = new C0928f(this.f2592g, mo1943k(), iM1953h);
            }
            sb.append(AbstractC0511a.m1031o(c0928f));
            sb.append("...");
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(size);
        sb2.append(" contents=\"");
        return AbstractC1664d0.m3553c(sb2, string, "\">");
    }
}
