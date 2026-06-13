package com.google.crypto.tink.shaded.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0280i implements Iterable, Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0279h f3204g = new C0279h(A.f3129b);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0277f f3205h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3206f;

    static {
        f3205h = AbstractC0274c.a() ? new C0277f(1) : new C0277f(0);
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

    public static C0279h i(byte[] bArr, int i3, int i4) {
        byte[] bArrCopyOfRange;
        h(i3, i3 + i4, bArr.length);
        switch (f3205h.f3194a) {
            case 0:
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, i4 + i3);
                break;
            default:
                bArrCopyOfRange = new byte[i4];
                System.arraycopy(bArr, i3, bArrCopyOfRange, 0, i4);
                break;
        }
        return new C0279h(bArrCopyOfRange);
    }

    public abstract byte g(int i3);

    public final int hashCode() {
        int i3 = this.f3206f;
        if (i3 == 0) {
            int size = size();
            C0279h c0279h = (C0279h) this;
            int iL = c0279h.l();
            int i4 = size;
            for (int i5 = iL; i5 < iL + size; i5++) {
                i4 = (i4 * 31) + c0279h.f3202i[i5];
            }
            i3 = i4 == 0 ? 1 : i4;
            this.f3206f = i3;
        }
        return i3;
    }

    public abstract void j(byte[] bArr, int i3);

    public final byte[] k() {
        int size = size();
        if (size == 0) {
            return A.f3129b;
        }
        byte[] bArr = new byte[size];
        j(bArr, size);
        return bArr;
    }

    public abstract int size();

    public final String toString() {
        C0279h c0278g;
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = T2.a.s(this);
        } else {
            StringBuilder sb = new StringBuilder();
            C0279h c0279h = (C0279h) this;
            int iH = h(0, 47, c0279h.size());
            if (iH == 0) {
                c0278g = f3204g;
            } else {
                c0278g = new C0278g(c0279h.f3202i, c0279h.l(), iH);
            }
            sb.append(T2.a.s(c0278g));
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
