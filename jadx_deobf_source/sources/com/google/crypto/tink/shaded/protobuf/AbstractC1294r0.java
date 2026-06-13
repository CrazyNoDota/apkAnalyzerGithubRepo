package com.google.crypto.tink.shaded.protobuf;

import p046M0.AbstractC0511a;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1294r0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC0511a f3394a;

    static {
        f3394a = (AbstractC1288o0.f3383e && AbstractC1288o0.f3382d && !AbstractC1263c.m2747a()) ? new C1290p0(1) : new C1290p0(0);
    }

    /* JADX INFO: renamed from: a */
    public static int m2909a(byte[] bArr, int i3, int i4) {
        byte b3 = bArr[i3 - 1];
        int i5 = i4 - i3;
        if (i5 == 0) {
            if (b3 > -12) {
                b3 = -1;
            }
            return b3;
        }
        if (i5 == 1) {
            return m2911c(b3, bArr[i3]);
        }
        if (i5 == 2) {
            return m2912d(b3, bArr[i3], bArr[i3 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: b */
    public static int m2910b(String str) {
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        while (i4 < length && str.charAt(i4) < 128) {
            i4++;
        }
        int i5 = length;
        while (true) {
            if (i4 >= length) {
                break;
            }
            char cCharAt = str.charAt(i4);
            if (cCharAt < 2048) {
                i5 += (127 - cCharAt) >>> 31;
                i4++;
            } else {
                int length2 = str.length();
                while (i4 < length2) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 < 2048) {
                        i3 += (127 - cCharAt2) >>> 31;
                    } else {
                        i3 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i4) < 65536) {
                                throw new C1292q0(i4, length2);
                            }
                            i4++;
                        }
                    }
                    i4++;
                }
                i5 += i3;
            }
        }
        if (i5 >= length) {
            return i5;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i5) + 4294967296L));
    }

    /* JADX INFO: renamed from: c */
    public static int m2911c(int i3, int i4) {
        if (i3 > -12 || i4 > -65) {
            return -1;
        }
        return i3 ^ (i4 << 8);
    }

    /* JADX INFO: renamed from: d */
    public static int m2912d(int i3, int i4, int i5) {
        if (i3 > -12 || i4 > -65 || i5 > -65) {
            return -1;
        }
        return (i3 ^ (i4 << 8)) ^ (i5 << 16);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2913e(byte[] bArr, int i3, int i4) {
        return f3394a.mo1048y(bArr, i3, i4) == 0;
    }
}
