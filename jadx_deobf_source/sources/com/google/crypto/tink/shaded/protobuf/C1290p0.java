package com.google.crypto.tink.shaded.protobuf;

import p046M0.AbstractC0511a;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1290p0 extends AbstractC0511a {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f3386f;

    public /* synthetic */ C1290p0(int i3) {
        this.f3386f = i3;
    }

    /* JADX INFO: renamed from: N */
    public static int m2907N(byte[] bArr, int i3, long j3, int i4) {
        if (i4 == 0) {
            AbstractC0511a abstractC0511a = AbstractC1294r0.f3394a;
            if (i3 > -12) {
                return -1;
            }
            return i3;
        }
        if (i4 == 1) {
            return AbstractC1294r0.m2911c(i3, AbstractC1288o0.m2891g(bArr, j3));
        }
        if (i4 == 2) {
            return AbstractC1294r0.m2912d(i3, AbstractC1288o0.m2891g(bArr, j3), AbstractC1288o0.m2891g(bArr, j3 + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String mo1045j(byte[] r11, int r12, int r13) throws com.google.crypto.tink.shaded.protobuf.C1236C {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C1290p0.mo1045j(byte[], int, int):java.lang.String");
    }

    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: m */
    public final int mo1046m(String str, byte[] bArr, int i3, int i4) {
        int i5;
        int i6;
        char cCharAt;
        long j3;
        String str2;
        String str3;
        int i7;
        char cCharAt2;
        switch (this.f3386f) {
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
                                    throw new C1292q0(i9, length);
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
                            throw new C1292q0(i9 - 1, length);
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
                        AbstractC1288o0.m2899o(bArr, j4, (byte) cCharAt2);
                        i15++;
                        j4 = 1 + j4;
                    }
                }
                if (i15 != length2) {
                    while (i15 < length2) {
                        char cCharAt5 = str.charAt(i15);
                        if (cCharAt5 < 128 && j4 < j5) {
                            AbstractC1288o0.m2899o(bArr, j4, (byte) cCharAt5);
                            str3 = str5;
                            j4 += j3;
                            str2 = str4;
                        } else if (cCharAt5 >= 2048 || j4 > j5 - 2) {
                            str2 = str4;
                            str3 = str5;
                            if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j4 > j5 - 3) {
                                if (j4 > j5 - 4) {
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i7 = i15 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i7)))) {
                                        throw new C1292q0(i15, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException(str3 + cCharAt5 + str2 + j4);
                                }
                                int i16 = i15 + 1;
                                if (i16 != length2) {
                                    char cCharAt6 = str.charAt(i16);
                                    if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                        int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                        AbstractC1288o0.m2899o(bArr, j4, (byte) ((codePoint2 >>> 18) | 240));
                                        AbstractC1288o0.m2899o(bArr, j4 + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j6 = 3 + j4;
                                        AbstractC1288o0.m2899o(bArr, j4 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j4 += 4;
                                        AbstractC1288o0.m2899o(bArr, j6, (byte) ((codePoint2 & 63) | 128));
                                        i15 = i16;
                                    } else {
                                        i15 = i16;
                                    }
                                }
                                throw new C1292q0(i15 - 1, length2);
                            }
                            AbstractC1288o0.m2899o(bArr, j4, (byte) ((cCharAt5 >>> '\f') | 480));
                            long j7 = j4 + 2;
                            AbstractC1288o0.m2899o(bArr, j4 + 1, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                            j4 += 3;
                            AbstractC1288o0.m2899o(bArr, j7, (byte) ((cCharAt5 & '?') | 128));
                        } else {
                            str2 = str4;
                            str3 = str5;
                            long j8 = j4 + j3;
                            AbstractC1288o0.m2899o(bArr, j4, (byte) ((cCharAt5 >>> 6) | 960));
                            j4 += 2;
                            AbstractC1288o0.m2899o(bArr, j8, (byte) ((cCharAt5 & '?') | 128));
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

    @Override // p046M0.AbstractC0511a
    /* JADX INFO: renamed from: y */
    public final int mo1048y(byte[] bArr, int i3, int i4) {
        int i5;
        int i6 = i3;
        switch (this.f3386f) {
            case 0:
                break;
            default:
                if ((i6 | i4 | (bArr.length - i4)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
                }
                long j3 = i6;
                int i7 = (int) (((long) i4) - j3);
                long j4 = 1;
                if (i7 < 16) {
                    i5 = 0;
                } else {
                    int i8 = 8 - (((int) j3) & 7);
                    long j5 = j3;
                    i5 = 0;
                    while (true) {
                        if (i5 < i8) {
                            long j6 = j5 + 1;
                            if (AbstractC1288o0.m2891g(bArr, j5) >= 0) {
                                i5++;
                                j5 = j6;
                            }
                        } else {
                            while (true) {
                                int i9 = i5 + 8;
                                if (i9 <= i7) {
                                    if ((AbstractC1288o0.f3381c.m2878h(AbstractC1288o0.f3384f + j5, bArr) & (-9187201950435737472L)) == 0) {
                                        j5 += 8;
                                        i5 = i9;
                                    }
                                }
                            }
                            while (true) {
                                if (i5 < i7) {
                                    long j7 = j5 + 1;
                                    if (AbstractC1288o0.m2891g(bArr, j5) >= 0) {
                                        i5++;
                                        j5 = j7;
                                    }
                                } else {
                                    i5 = i7;
                                }
                            }
                        }
                    }
                }
                int i10 = i7 - i5;
                long j8 = j3 + ((long) i5);
                while (true) {
                    byte bM2891g = 0;
                    while (true) {
                        if (i10 > 0) {
                            long j9 = j8 + j4;
                            bM2891g = AbstractC1288o0.m2891g(bArr, j8);
                            if (bM2891g >= 0) {
                                i10--;
                                j8 = j9;
                            } else {
                                j8 = j9;
                            }
                        }
                    }
                    if (i10 == 0) {
                        return 0;
                    }
                    int i11 = i10 - 1;
                    if (bM2891g < -32) {
                        if (i11 == 0) {
                            return bM2891g;
                        }
                        i10 -= 2;
                        if (bM2891g >= -62) {
                            long j10 = j8 + j4;
                            if (AbstractC1288o0.m2891g(bArr, j8) <= -65) {
                                j8 = j10;
                                j4 = 1;
                            }
                        }
                    } else if (bM2891g < -16) {
                        if (i11 < 2) {
                            return m2907N(bArr, bM2891g, j8, i11);
                        }
                        i10 -= 3;
                        long j11 = j8 + j4;
                        byte bM2891g2 = AbstractC1288o0.m2891g(bArr, j8);
                        if (bM2891g2 <= -65 && ((bM2891g != -32 || bM2891g2 >= -96) && (bM2891g != -19 || bM2891g2 < -96))) {
                            j8 += 2;
                            if (AbstractC1288o0.m2891g(bArr, j11) <= -65) {
                                j4 = 1;
                            }
                        }
                    } else {
                        if (i11 < 3) {
                            return m2907N(bArr, bM2891g, j8, i11);
                        }
                        i10 -= 4;
                        long j12 = j8 + j4;
                        byte bM2891g3 = AbstractC1288o0.m2891g(bArr, j8);
                        if (bM2891g3 <= -65) {
                            if ((((bM2891g3 + 112) + (bM2891g << 28)) >> 30) == 0) {
                                long j13 = j8 + 2;
                                if (AbstractC1288o0.m2891g(bArr, j12) <= -65) {
                                    j8 += 3;
                                    if (AbstractC1288o0.m2891g(bArr, j13) <= -65) {
                                        j4 = 1;
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
        }
        while (i6 < i4 && bArr[i6] >= 0) {
            i6++;
        }
        if (i6 >= i4) {
            return 0;
        }
        while (i6 < i4) {
            int i12 = i6 + 1;
            byte b3 = bArr[i6];
            if (b3 < 0) {
                if (b3 < -32) {
                    if (i12 >= i4) {
                        return b3;
                    }
                    if (b3 >= -62) {
                        i6 += 2;
                        if (bArr[i12] > -65) {
                        }
                    }
                    return -1;
                }
                if (b3 < -16) {
                    if (i12 >= i4 - 1) {
                        return AbstractC1294r0.m2909a(bArr, i12, i4);
                    }
                    int i13 = i6 + 2;
                    byte b4 = bArr[i12];
                    if (b4 <= -65 && ((b3 != -32 || b4 >= -96) && (b3 != -19 || b4 < -96))) {
                        i6 += 3;
                        if (bArr[i13] > -65) {
                        }
                    }
                    return -1;
                }
                if (i12 >= i4 - 2) {
                    return AbstractC1294r0.m2909a(bArr, i12, i4);
                }
                int i14 = i6 + 2;
                byte b5 = bArr[i12];
                if (b5 <= -65) {
                    if ((((b5 + 112) + (b3 << 28)) >> 30) == 0) {
                        int i15 = i6 + 3;
                        if (bArr[i14] <= -65) {
                            i6 += 4;
                            if (bArr[i15] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i6 = i12;
        }
        return 0;
    }
}
