package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0143g implements Iterable, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0143g f2469h = new C0143g(AbstractC0159x.f2539b);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0141e f2470i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2471f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f2472g;

    static {
        f2470i = AbstractC0139c.a() ? new C0141e(1) : new C0141e(0);
    }

    public C0143g(byte[] bArr) {
        bArr.getClass();
        this.f2472g = bArr;
    }

    public static int h(int i3, int i4, int i5) {
        int i6 = i4 - i3;
        if ((i3 | i4 | i6 | (i5 - i4)) >= 0) {
            return i6;
        }
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(A2.h.i(i3, "Beginning index: ", " < 0"));
        }
        if (i4 < i3) {
            throw new IndexOutOfBoundsException(A2.h.k("Beginning index larger than ending index: ", i3, ", ", i4));
        }
        throw new IndexOutOfBoundsException(A2.h.k("End index: ", i4, " >= ", i5));
    }

    public static C0143g i(byte[] bArr, int i3, int i4) {
        byte[] bArrCopyOfRange;
        h(i3, i3 + i4, bArr.length);
        switch (f2470i.f2465a) {
            case 0:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, i4 + i3);
                break;
            default:
                bArrCopyOfRange = new byte[i4];
                System.arraycopy(bArr, i3, bArrCopyOfRange, 0, i4);
                break;
        }
        return new C0143g(bArrCopyOfRange);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0143g) || size() != ((C0143g) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C0143g)) {
            return obj.equals(this);
        }
        C0143g c0143g = (C0143g) obj;
        int i3 = this.f2471f;
        int i4 = c0143g.f2471f;
        if (i3 != 0 && i4 != 0 && i3 != i4) {
            return false;
        }
        int size = size();
        if (size > c0143g.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c0143g.size()) {
            StringBuilder sbD = k.d0.d(size, "Ran off end of other: 0, ", ", ");
            sbD.append(c0143g.size());
            throw new IllegalArgumentException(sbD.toString());
        }
        int iK = k() + size;
        int iK2 = k();
        int iK3 = c0143g.k();
        while (iK2 < iK) {
            if (this.f2472g[iK2] != c0143g.f2472g[iK3]) {
                return false;
            }
            iK2++;
            iK3++;
        }
        return true;
    }

    public byte g(int i3) {
        return this.f2472g[i3];
    }

    public final int hashCode() {
        int i3 = this.f2471f;
        if (i3 == 0) {
            int size = size();
            int iK = k();
            int i4 = size;
            for (int i5 = iK; i5 < iK + size; i5++) {
                i4 = (i4 * 31) + this.f2472g[i5];
            }
            i3 = i4 == 0 ? 1 : i4;
            this.f2471f = i3;
        }
        return i3;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0140d(this);
    }

    public void j(byte[] bArr, int i3) {
        System.arraycopy(this.f2472g, 0, bArr, 0, i3);
    }

    public int k() {
        return 0;
    }

    public byte l(int i3) {
        return this.f2472g[i3];
    }

    public int size() {
        return this.f2472g.length;
    }

    public final String toString() {
        C0143g c0142f;
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = M0.a.o(this);
        } else {
            StringBuilder sb = new StringBuilder();
            int iH = h(0, 47, size());
            if (iH == 0) {
                c0142f = f2469h;
            } else {
                c0142f = new C0142f(this.f2472g, k(), iH);
            }
            sb.append(M0.a.o(c0142f));
            sb.append("...");
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(size);
        sb2.append(" contents=\"");
        return k.d0.c(sb2, string, "\">");
    }
}
