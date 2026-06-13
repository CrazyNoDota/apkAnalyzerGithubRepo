package androidx.datastore.preferences.protobuf;

import p091a.AbstractC0872a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0937j0 extends AbstractC0872a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2621a;

    public /* synthetic */ C0937j0(int i3) {
        this.f2621a = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String mo1689S(byte[] r11, int r12, int r13) throws androidx.datastore.preferences.protobuf.C0961z {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0937j0.mo1689S(byte[], int, int):java.lang.String");
    }

    @Override // p091a.AbstractC0872a
    /* JADX INFO: renamed from: a0 */
    public final int mo1690a0(String str, byte[] bArr, int i3, int i4) {
        int i5;
        int i6;
        char cCharAt;
        long j3;
        String str2;
        String str3;
        int i7;
        char cCharAt2;
        switch (this.f2621a) {
            case 0:
                int length = str.length();
                int i8 = i4 + i3;
                int i9 = 0;
                while (i9 < length && (i6 = i9 + i3) < i8 && (cCharAt = str.charAt(i9)) < 128) {
                    bArr[i6] = (byte) cCharAt;
                    i9++;
                }
                if (i9 == length) {
                    return i3 + length;
                }
                int i10 = i3 + i9;
                while (i9 < length) {
                    char cCharAt3 = str.charAt(i9);
                    if (cCharAt3 < 128 && i10 < i8) {
                        bArr[i10] = (byte) cCharAt3;
                        i10++;
                    } else if (cCharAt3 < 2048 && i10 <= i8 - 2) {
                        int i11 = i10 + 1;
                        bArr[i10] = (byte) ((cCharAt3 >>> 6) | 960);
                        i10 += 2;
                        bArr[i11] = (byte) ((cCharAt3 & '?') | 128);
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i10 > i8 - 3) {
                            if (i10 > i8 - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i5 = i9 + 1) == str.length() || !Character.isSurrogatePair(cCharAt3, str.charAt(i5)))) {
                                    throw new C0939k0(i9, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i10);
                            }
                            int i12 = i9 + 1;
                            if (i12 != str.length()) {
                                char cCharAt4 = str.charAt(i12);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    bArr[i10] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i10 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i13 = i10 + 3;
                                    bArr[i10 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i10 += 4;
                                    bArr[i13] = (byte) ((codePoint & 63) | 128);
                                    i9 = i12;
                                } else {
                                    i9 = i12;
                                }
                            }
                            throw new C0939k0(i9 - 1, length);
                        }
                        bArr[i10] = (byte) ((cCharAt3 >>> '\f') | 480);
                        int i14 = i10 + 2;
                        bArr[i10 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                        i10 += 3;
                        bArr[i14] = (byte) ((cCharAt3 & '?') | 128);
                    }
                    i9++;
                }
                return i10;
            default:
                long j4 = i3;
                long j5 = ((long) i4) + j4;
                int length2 = str.length();
                String str4 = " at index ";
                String str5 = "Failed writing ";
                if (length2 > i4 || bArr.length - i4 < i3) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i3 + i4));
                }
                int i15 = 0;
                while (true) {
                    j3 = 1;
                    if (i15 < length2 && (cCharAt2 = str.charAt(i15)) < 128) {
                        AbstractC0935i0.m1993j(bArr, j4, (byte) cCharAt2);
                        i15++;
                        j4 = 1 + j4;
                    }
                }
                if (i15 != length2) {
                    while (i15 < length2) {
                        char cCharAt5 = str.charAt(i15);
                        if (cCharAt5 < 128 && j4 < j5) {
                            AbstractC0935i0.m1993j(bArr, j4, (byte) cCharAt5);
                            str3 = str5;
                            j4 += j3;
                            str2 = str4;
                        } else if (cCharAt5 >= 2048 || j4 > j5 - 2) {
                            str2 = str4;
                            str3 = str5;
                            if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j4 > j5 - 3) {
                                if (j4 > j5 - 4) {
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i7 = i15 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i7)))) {
                                        throw new C0939k0(i15, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException(str3 + cCharAt5 + str2 + j4);
                                }
                                int i16 = i15 + 1;
                                if (i16 != length2) {
                                    char cCharAt6 = str.charAt(i16);
                                    if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                        AbstractC0935i0.m1993j(bArr, j4, (byte) ((codePoint2 >>> 18) | 240));
                                        AbstractC0935i0.m1993j(bArr, j4 + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j6 = 3 + j4;
                                        AbstractC0935i0.m1993j(bArr, j4 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j4 += 4;
                                        AbstractC0935i0.m1993j(bArr, j6, (byte) ((codePoint2 & 63) | 128));
                                        i15 = i16;
                                    } else {
                                        i15 = i16;
                                    }
                                }
                                throw new C0939k0(i15 - 1, length2);
                            }
                            AbstractC0935i0.m1993j(bArr, j4, (byte) ((cCharAt5 >>> '\f') | 480));
                            long j7 = j4 + 2;
                            AbstractC0935i0.m1993j(bArr, j4 + 1, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                            j4 += 3;
                            AbstractC0935i0.m1993j(bArr, j7, (byte) ((cCharAt5 & '?') | 128));
                        } else {
                            str2 = str4;
                            str3 = str5;
                            long j8 = j4 + j3;
                            AbstractC0935i0.m1993j(bArr, j4, (byte) ((cCharAt5 >>> 6) | 960));
                            j4 += 2;
                            AbstractC0935i0.m1993j(bArr, j8, (byte) ((cCharAt5 & '?') | 128));
                        }
                        i15++;
                        str4 = str2;
                        str5 = str3;
                        j3 = 1;
                    }
                }
                return (int) j4;
        }
    }
}
