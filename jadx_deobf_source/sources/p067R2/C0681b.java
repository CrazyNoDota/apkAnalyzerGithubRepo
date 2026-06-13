package p067R2;

import java.io.Serializable;
import java.util.Arrays;
import p003A2.AbstractC0011i;
import p030H2.AbstractC0250a;
import p030H2.AbstractC0261l;
import p070S2.AbstractC0713a;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: R2.b */
/* JADX INFO: loaded from: classes.dex */
public class C0681b implements Serializable, Comparable {

    /* JADX INFO: renamed from: i */
    public static final C0681b f1636i = new C0681b(new byte[0]);

    /* JADX INFO: renamed from: f */
    public final byte[] f1637f;

    /* JADX INFO: renamed from: g */
    public transient int f1638g;

    /* JADX INFO: renamed from: h */
    public transient String f1639h;

    public C0681b(byte[] bArr) {
        AbstractC0011i.m26e(bArr, "data");
        this.f1637f = bArr;
    }

    /* JADX INFO: renamed from: e */
    public static int m1275e(C0681b c0681b, C0681b c0681b2) {
        c0681b.getClass();
        AbstractC0011i.m26e(c0681b2, "other");
        return c0681b.mo1281d(c0681b2.f1637f, 0);
    }

    /* JADX INFO: renamed from: i */
    public static int m1276i(C0681b c0681b, C0681b c0681b2) {
        c0681b.getClass();
        AbstractC0011i.m26e(c0681b2, "other");
        return c0681b.mo1284h(c0681b2.f1637f, -1234567890);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ C0681b m1277m(C0681b c0681b, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = -1234567890;
        }
        return c0681b.mo1287l(i3, i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r0 < r1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r7 < r8) goto L9;
     */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(p067R2.C0681b r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            p003A2.AbstractC0011i.m26e(r10, r0)
            int r0 = r9.mo1279b()
            int r1 = r10.mo1279b()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2e
            byte r7 = r9.mo1283g(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.mo1283g(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L28
            int r4 = r4 + 1
            goto L13
        L28:
            if (r7 >= r8) goto L2c
        L2a:
            r3 = r5
            goto L34
        L2c:
            r3 = r6
            goto L34
        L2e:
            if (r0 != r1) goto L31
            goto L34
        L31:
            if (r0 >= r1) goto L2c
            goto L2a
        L34:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p067R2.C0681b.compareTo(R2.b):int");
    }

    /* JADX INFO: renamed from: b */
    public int mo1279b() {
        return this.f1637f.length;
    }

    /* JADX INFO: renamed from: c */
    public String mo1280c() {
        byte[] bArr = this.f1637f;
        char[] cArr = new char[bArr.length * 2];
        int i3 = 0;
        for (byte b3 : bArr) {
            int i4 = i3 + 1;
            char[] cArr2 = AbstractC0713a.f1735a;
            cArr[i3] = cArr2[(b3 >> 4) & 15];
            i3 += 2;
            cArr[i4] = cArr2[b3 & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: d */
    public int mo1281d(byte[] bArr, int i3) {
        AbstractC0011i.m26e(bArr, "other");
        byte[] bArr2 = this.f1637f;
        int length = bArr2.length - bArr.length;
        int iMax = Math.max(i3, 0);
        if (iMax <= length) {
            while (!AbstractC0872a.m1642a(iMax, 0, bArr.length, bArr2, bArr)) {
                if (iMax != length) {
                    iMax++;
                }
            }
            return iMax;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0681b) {
            C0681b c0681b = (C0681b) obj;
            int iMo1279b = c0681b.mo1279b();
            byte[] bArr = this.f1637f;
            if (iMo1279b == bArr.length && c0681b.mo1286k(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public byte[] mo1282f() {
        return this.f1637f;
    }

    /* JADX INFO: renamed from: g */
    public byte mo1283g(int i3) {
        return this.f1637f[i3];
    }

    /* JADX INFO: renamed from: h */
    public int mo1284h(byte[] bArr, int i3) {
        AbstractC0011i.m26e(bArr, "other");
        if (i3 == -1234567890) {
            i3 = mo1279b();
        }
        byte[] bArr2 = this.f1637f;
        for (int iMin = Math.min(i3, bArr2.length - bArr.length); -1 < iMin; iMin--) {
            if (AbstractC0872a.m1642a(iMin, 0, bArr.length, bArr2, bArr)) {
                return iMin;
            }
        }
        return -1;
    }

    public int hashCode() {
        int i3 = this.f1638g;
        if (i3 != 0) {
            return i3;
        }
        int iHashCode = Arrays.hashCode(this.f1637f);
        this.f1638g = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo1285j(int i3, C0681b c0681b, int i4) {
        AbstractC0011i.m26e(c0681b, "other");
        return c0681b.mo1286k(0, this.f1637f, i3, i4);
    }

    /* JADX INFO: renamed from: k */
    public boolean mo1286k(int i3, byte[] bArr, int i4, int i5) {
        AbstractC0011i.m26e(bArr, "other");
        if (i3 >= 0) {
            byte[] bArr2 = this.f1637f;
            if (i3 <= bArr2.length - i5 && i4 >= 0 && i4 <= bArr.length - i5 && AbstractC0872a.m1642a(i3, i4, i5, bArr2, bArr)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public C0681b mo1287l(int i3, int i4) {
        if (i4 == -1234567890) {
            i4 = mo1279b();
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f1637f;
        if (i4 > bArr.length) {
            throw new IllegalArgumentException(("endIndex > length(" + bArr.length + ')').toString());
        }
        if (i4 - i3 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i3 == 0 && i4 == bArr.length) {
            return this;
        }
        AbstractC0872a.m1658k(i4, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, i4);
        AbstractC0011i.m25d(bArrCopyOfRange, "copyOfRange(...)");
        return new C0681b(bArrCopyOfRange);
    }

    /* JADX INFO: renamed from: n */
    public final String m1288n() {
        String str = this.f1639h;
        if (str != null) {
            return str;
        }
        byte[] bArrMo1282f = mo1282f();
        AbstractC0011i.m26e(bArrMo1282f, "<this>");
        String str2 = new String(bArrMo1282f, AbstractC0250a.f494a);
        this.f1639h = str2;
        return str2;
    }

    /* JADX INFO: renamed from: o */
    public void mo1289o(C0680a c0680a, int i3) {
        AbstractC0011i.m26e(c0680a, "buffer");
        c0680a.m1272n(this.f1637f, 0, i3);
    }

    public String toString() {
        C0681b c0681b;
        byte b3;
        int i3;
        byte[] bArr = this.f1637f;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        loop0: while (true) {
            if (i4 >= length) {
                break;
            }
            byte b4 = bArr[i4];
            if (b4 >= 0) {
                int i7 = i6 + 1;
                if (i6 == 64) {
                    break;
                }
                if ((b4 != 10 && b4 != 13 && ((b4 >= 0 && b4 < 32) || (127 <= b4 && b4 < 160))) || b4 == 65533) {
                    break;
                }
                i5 += b4 < 65536 ? 1 : 2;
                i4++;
                while (true) {
                    i6 = i7;
                    if (i4 < length && (b3 = bArr[i4]) >= 0) {
                        i4++;
                        i7 = i6 + 1;
                        if (i6 == 64) {
                            break loop0;
                        }
                        if ((b3 != 10 && b3 != 13 && ((b3 >= 0 && b3 < 32) || (127 <= b3 && b3 < 160))) || b3 == 65533) {
                            break loop0;
                        }
                        i5 += b3 < 65536 ? 1 : 2;
                    } else {
                        break;
                    }
                }
            } else if ((b4 >> 5) == -2) {
                int i8 = i4 + 1;
                if (length > i8) {
                    byte b5 = bArr[i8];
                    if ((b5 & 192) == 128) {
                        int i9 = (b5 ^ 3968) ^ (b4 << 6);
                        if (i9 >= 128) {
                            i3 = i6 + 1;
                            if (i6 == 64) {
                                break;
                            }
                            if ((i9 != 10 && i9 != 13 && ((i9 >= 0 && i9 < 32) || (127 <= i9 && i9 < 160))) || i9 == 65533) {
                                break;
                            }
                            i5 += i9 < 65536 ? 1 : 2;
                            i4 += 2;
                            i6 = i3;
                        } else if (i6 != 64) {
                            break;
                        }
                    } else if (i6 != 64) {
                        break;
                    }
                } else if (i6 != 64) {
                    break;
                }
            } else if ((b4 >> 4) == -2) {
                int i10 = i4 + 2;
                if (length > i10) {
                    byte b6 = bArr[i4 + 1];
                    if ((b6 & 192) == 128) {
                        byte b7 = bArr[i10];
                        if ((b7 & 192) == 128) {
                            int i11 = ((b7 ^ (-123008)) ^ (b6 << 6)) ^ (b4 << 12);
                            if (i11 < 2048) {
                                if (i6 != 64) {
                                    break;
                                }
                            } else if (55296 > i11 || i11 >= 57344) {
                                i3 = i6 + 1;
                                if (i6 == 64) {
                                    break;
                                }
                                if ((i11 != 10 && i11 != 13 && ((i11 >= 0 && i11 < 32) || (127 <= i11 && i11 < 160))) || i11 == 65533) {
                                    break;
                                }
                                i5 += i11 < 65536 ? 1 : 2;
                                i4 += 3;
                                i6 = i3;
                            } else if (i6 != 64) {
                                break;
                            }
                        } else if (i6 != 64) {
                            break;
                        }
                    } else if (i6 != 64) {
                        break;
                    }
                } else if (i6 != 64) {
                    break;
                }
            } else if ((b4 >> 3) == -2) {
                int i12 = i4 + 3;
                if (length > i12) {
                    byte b8 = bArr[i4 + 1];
                    if ((b8 & 192) == 128) {
                        byte b9 = bArr[i4 + 2];
                        if ((b9 & 192) == 128) {
                            byte b10 = bArr[i12];
                            if ((b10 & 192) == 128) {
                                int i13 = (((b10 ^ 3678080) ^ (b9 << 6)) ^ (b8 << 12)) ^ (b4 << 18);
                                if (i13 > 1114111) {
                                    if (i6 != 64) {
                                        break;
                                    }
                                } else if (55296 > i13 || i13 >= 57344) {
                                    if (i13 >= 65536) {
                                        i3 = i6 + 1;
                                        if (i6 == 64) {
                                            break;
                                        }
                                        if ((i13 != 10 && i13 != 13 && ((i13 >= 0 && i13 < 32) || (127 <= i13 && i13 < 160))) || i13 == 65533) {
                                            break;
                                        }
                                        i5 += i13 < 65536 ? 1 : 2;
                                        i4 += 4;
                                        i6 = i3;
                                    } else if (i6 != 64) {
                                        break;
                                    }
                                } else if (i6 != 64) {
                                    break;
                                }
                            } else if (i6 != 64) {
                                break;
                            }
                        } else if (i6 != 64) {
                            break;
                        }
                    } else if (i6 != 64) {
                        break;
                    }
                } else if (i6 != 64) {
                    break;
                }
            } else if (i6 != 64) {
                break;
            }
        }
        i5 = -1;
        if (i5 != -1) {
            String strM1288n = m1288n();
            String strSubstring = strM1288n.substring(0, i5);
            AbstractC0011i.m25d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strM672k0 = AbstractC0261l.m672k0(AbstractC0261l.m672k0(AbstractC0261l.m672k0(strSubstring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i5 >= strM1288n.length()) {
                return "[text=" + strM672k0 + ']';
            }
            return "[size=" + bArr.length + " text=" + strM672k0 + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + mo1280c() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(bArr.length);
        sb.append(" hex=");
        if (64 > bArr.length) {
            throw new IllegalArgumentException(("endIndex > length(" + bArr.length + ')').toString());
        }
        if (64 == bArr.length) {
            c0681b = this;
        } else {
            AbstractC0872a.m1658k(64, bArr.length);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 64);
            AbstractC0011i.m25d(bArrCopyOfRange, "copyOfRange(...)");
            c0681b = new C0681b(bArrCopyOfRange);
        }
        sb.append(c0681b.mo1280c());
        sb.append("…]");
        return sb.toString();
    }
}
