package com.google.crypto.tink.shaded.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
import p003A2.AbstractC0010h;
import p074T2.AbstractC0776a;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1275i implements Iterable, Serializable {

    /* JADX INFO: renamed from: g */
    public static final C1273h f3348g = new C1273h(AbstractC1234A.f3271b);

    /* JADX INFO: renamed from: h */
    public static final C1269f f3349h;

    /* JADX INFO: renamed from: f */
    public int f3350f;

    static {
        f3349h = AbstractC1263c.m2747a() ? new C1269f(1) : new C1269f(0);
    }

    /* JADX INFO: renamed from: h */
    public static int m2808h(int i3, int i4, int i5) {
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
    public static C1273h m2809i(byte[] bArr, int i3, int i4) {
        byte[] bArrCopyOfRange;
        m2808h(i3, i3 + i4, bArr.length);
        switch (f3349h.f3337a) {
            case 0:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, i4 + i3);
                break;
            default:
                bArrCopyOfRange = new byte[i4];
                System.arraycopy(bArr, i3, bArrCopyOfRange, 0, i4);
                break;
        }
        return new C1273h(bArrCopyOfRange);
    }

    /* JADX INFO: renamed from: g */
    public abstract byte mo2801g(int i3);

    public final int hashCode() {
        int i3 = this.f3350f;
        if (i3 == 0) {
            int size = size();
            C1273h c1273h = (C1273h) this;
            int iMo2803l = c1273h.mo2803l();
            int i4 = size;
            for (int i5 = iMo2803l; i5 < iMo2803l + size; i5++) {
                i4 = (i4 * 31) + c1273h.f3346i[i5];
            }
            i3 = i4 == 0 ? 1 : i4;
            this.f3350f = i3;
        }
        return i3;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo2802j(byte[] bArr, int i3);

    /* JADX INFO: renamed from: k */
    public final byte[] m2810k() {
        int size = size();
        if (size == 0) {
            return AbstractC1234A.f3271b;
        }
        byte[] bArr = new byte[size];
        mo2802j(bArr, size);
        return bArr;
    }

    public abstract int size();

    public final String toString() {
        C1273h c1271g;
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = AbstractC0776a.m1452s(this);
        } else {
            StringBuilder sb = new StringBuilder();
            C1273h c1273h = (C1273h) this;
            int iM2808h = m2808h(0, 47, c1273h.size());
            if (iM2808h == 0) {
                c1271g = f3348g;
            } else {
                c1271g = new C1271g(c1273h.f3346i, c1273h.mo2803l(), iM2808h);
            }
            sb.append(AbstractC0776a.m1452s(c1271g));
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
