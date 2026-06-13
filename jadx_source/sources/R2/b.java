package R2;

import a.AbstractC0119a;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class b implements Serializable, Comparable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f1569i = new b(new byte[0]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f1570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient int f1571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient String f1572h;

    public b(byte[] bArr) {
        A2.i.e(bArr, "data");
        this.f1570f = bArr;
    }

    public static int e(b bVar, b bVar2) {
        bVar.getClass();
        A2.i.e(bVar2, "other");
        return bVar.d(bVar2.f1570f, 0);
    }

    public static int i(b bVar, b bVar2) {
        bVar.getClass();
        A2.i.e(bVar2, "other");
        return bVar.h(bVar2.f1570f, -1234567890);
    }

    public static /* synthetic */ b m(b bVar, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = -1234567890;
        }
        return bVar.l(i3, i4);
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
    public final int compareTo(R2.b r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            A2.i.e(r10, r0)
            int r0 = r9.b()
            int r1 = r10.b()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2e
            byte r7 = r9.g(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.g(r4)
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
        throw new UnsupportedOperationException("Method not decompiled: R2.b.compareTo(R2.b):int");
    }

    public int b() {
        return this.f1570f.length;
    }

    public String c() {
        byte[] bArr = this.f1570f;
        char[] cArr = new char[bArr.length * 2];
        int i3 = 0;
        for (byte b3 : bArr) {
            int i4 = i3 + 1;
            char[] cArr2 = S2.a.f1661a;
            cArr[i3] = cArr2[(b3 >> 4) & 15];
            i3 += 2;
            cArr[i4] = cArr2[b3 & 15];
        }
        return new String(cArr);
    }

    public int d(byte[] bArr, int i3) {
        A2.i.e(bArr, "other");
        byte[] bArr2 = this.f1570f;
        int length = bArr2.length - bArr.length;
        int iMax = Math.max(i3, 0);
        if (iMax <= length) {
            while (!AbstractC0119a.a(iMax, 0, bArr.length, bArr2, bArr)) {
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
        if (obj instanceof b) {
            b bVar = (b) obj;
            int iB = bVar.b();
            byte[] bArr = this.f1570f;
            if (iB == bArr.length && bVar.k(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public byte[] f() {
        return this.f1570f;
    }

    public byte g(int i3) {
        return this.f1570f[i3];
    }

    public int h(byte[] bArr, int i3) {
        A2.i.e(bArr, "other");
        if (i3 == -1234567890) {
            i3 = b();
        }
        byte[] bArr2 = this.f1570f;
        for (int iMin = Math.min(i3, bArr2.length - bArr.length); -1 < iMin; iMin--) {
            if (AbstractC0119a.a(iMin, 0, bArr.length, bArr2, bArr)) {
                return iMin;
            }
        }
        return -1;
    }

    public int hashCode() {
        int i3 = this.f1571g;
        if (i3 != 0) {
            return i3;
        }
        int iHashCode = Arrays.hashCode(this.f1570f);
        this.f1571g = iHashCode;
        return iHashCode;
    }

    public boolean j(int i3, b bVar, int i4) {
        A2.i.e(bVar, "other");
        return bVar.k(0, this.f1570f, i3, i4);
    }

    public boolean k(int i3, byte[] bArr, int i4, int i5) {
        A2.i.e(bArr, "other");
        if (i3 >= 0) {
            byte[] bArr2 = this.f1570f;
            if (i3 <= bArr2.length - i5 && i4 >= 0 && i4 <= bArr.length - i5 && AbstractC0119a.a(i3, i4, i5, bArr2, bArr)) {
                return true;
            }
        }
        return false;
    }

    public b l(int i3, int i4) {
        if (i4 == -1234567890) {
            i4 = b();
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f1570f;
        if (i4 > bArr.length) {
            throw new IllegalArgumentException(("endIndex > length(" + bArr.length + ')').toString());
        }
        if (i4 - i3 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i3 == 0 && i4 == bArr.length) {
            return this;
        }
        AbstractC0119a.k(i4, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, i4);
        A2.i.d(bArrCopyOfRange, "copyOfRange(...)");
        return new b(bArrCopyOfRange);
    }

    public final String n() {
        String str = this.f1572h;
        if (str != null) {
            return str;
        }
        byte[] bArrF = f();
        A2.i.e(bArrF, "<this>");
        String str2 = new String(bArrF, H2.a.f462a);
        this.f1572h = str2;
        return str2;
    }

    public void o(a aVar, int i3) {
        A2.i.e(aVar, "buffer");
        aVar.n(this.f1570f, 0, i3);
    }

    public String toString() {
        b bVar;
        byte b3;
        int i3;
        byte[] bArr = this.f1570f;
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
            String strN = n();
            String strSubstring = strN.substring(0, i5);
            A2.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strK0 = H2.l.k0(H2.l.k0(H2.l.k0(strSubstring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i5 >= strN.length()) {
                return "[text=" + strK0 + ']';
            }
            return "[size=" + bArr.length + " text=" + strK0 + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + c() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(bArr.length);
        sb.append(" hex=");
        if (64 > bArr.length) {
            throw new IllegalArgumentException(("endIndex > length(" + bArr.length + ')').toString());
        }
        if (64 == bArr.length) {
            bVar = this;
        } else {
            AbstractC0119a.k(64, bArr.length);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 64);
            A2.i.d(bArrCopyOfRange, "copyOfRange(...)");
            bVar = new b(bArrCopyOfRange);
        }
        sb.append(bVar.c());
        sb.append("…]");
        return sb.toString();
    }
}
