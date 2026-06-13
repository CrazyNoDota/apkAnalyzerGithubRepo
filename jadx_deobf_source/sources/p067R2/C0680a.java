package p067R2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p091a.AbstractC0872a;
import p128k.AbstractC1664d0;
import p154q2.AbstractC1987c;

/* JADX INFO: renamed from: R2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0680a implements InterfaceC0699t, ReadableByteChannel, Closeable, Flushable, WritableByteChannel, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: f */
    public C0696q f1634f;

    /* JADX INFO: renamed from: g */
    public long f1635g;

    /* JADX INFO: renamed from: a */
    public final byte m1259a(long j3) {
        AbstractC0872a.m1648f(this.f1635g, j3, 1L);
        C0696q c0696q = this.f1634f;
        if (c0696q == null) {
            AbstractC0011i.m23b(null);
            throw null;
        }
        long j4 = this.f1635g;
        if (j4 - j3 < j3) {
            while (j4 > j3) {
                c0696q = c0696q.f1677g;
                AbstractC0011i.m23b(c0696q);
                j4 -= (long) (c0696q.f1673c - c0696q.f1672b);
            }
            return c0696q.f1671a[(int) ((((long) c0696q.f1672b) + j3) - j4)];
        }
        long j5 = 0;
        while (true) {
            int i3 = c0696q.f1673c;
            int i4 = c0696q.f1672b;
            long j6 = ((long) (i3 - i4)) + j5;
            if (j6 > j3) {
                return c0696q.f1671a[(int) ((((long) i4) + j3) - j5)];
            }
            c0696q = c0696q.f1676f;
            AbstractC0011i.m23b(c0696q);
            j5 = j6;
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m1260b(C0681b c0681b) {
        int i3;
        int i4;
        AbstractC0011i.m26e(c0681b, "targetBytes");
        C0696q c0696q = this.f1634f;
        if (c0696q == null) {
            return -1L;
        }
        long j3 = this.f1635g;
        long j4 = 0;
        byte[] bArr = c0681b.f1637f;
        if (j3 < 0) {
            while (j3 > 0) {
                c0696q = c0696q.f1677g;
                AbstractC0011i.m23b(c0696q);
                j3 -= (long) (c0696q.f1673c - c0696q.f1672b);
            }
            if (bArr.length == 2) {
                byte b3 = bArr[0];
                byte b4 = bArr[1];
                while (j3 < this.f1635g) {
                    i3 = (int) ((((long) c0696q.f1672b) + j4) - j3);
                    int i5 = c0696q.f1673c;
                    while (i3 < i5) {
                        byte b5 = c0696q.f1671a[i3];
                        if (b5 == b3 || b5 == b4) {
                            i4 = c0696q.f1672b;
                        } else {
                            i3++;
                        }
                    }
                    j4 = ((long) (c0696q.f1673c - c0696q.f1672b)) + j3;
                    c0696q = c0696q.f1676f;
                    AbstractC0011i.m23b(c0696q);
                    j3 = j4;
                }
                return -1L;
            }
            while (j3 < this.f1635g) {
                i3 = (int) ((((long) c0696q.f1672b) + j4) - j3);
                int i6 = c0696q.f1673c;
                while (i3 < i6) {
                    byte b6 = c0696q.f1671a[i3];
                    for (byte b7 : bArr) {
                        if (b6 == b7) {
                            i4 = c0696q.f1672b;
                        }
                    }
                    i3++;
                }
                j4 = ((long) (c0696q.f1673c - c0696q.f1672b)) + j3;
                c0696q = c0696q.f1676f;
                AbstractC0011i.m23b(c0696q);
                j3 = j4;
            }
            return -1L;
        }
        j3 = 0;
        while (true) {
            long j5 = ((long) (c0696q.f1673c - c0696q.f1672b)) + j3;
            if (j5 > 0) {
                break;
            }
            c0696q = c0696q.f1676f;
            AbstractC0011i.m23b(c0696q);
            j3 = j5;
        }
        if (bArr.length == 2) {
            byte b8 = bArr[0];
            byte b9 = bArr[1];
            while (j3 < this.f1635g) {
                i3 = (int) ((((long) c0696q.f1672b) + j4) - j3);
                int i7 = c0696q.f1673c;
                while (i3 < i7) {
                    byte b10 = c0696q.f1671a[i3];
                    if (b10 == b8 || b10 == b9) {
                        i4 = c0696q.f1672b;
                    } else {
                        i3++;
                    }
                }
                j4 = ((long) (c0696q.f1673c - c0696q.f1672b)) + j3;
                c0696q = c0696q.f1676f;
                AbstractC0011i.m23b(c0696q);
                j3 = j4;
            }
            return -1L;
        }
        while (j3 < this.f1635g) {
            i3 = (int) ((((long) c0696q.f1672b) + j4) - j3);
            int i8 = c0696q.f1673c;
            while (i3 < i8) {
                byte b11 = c0696q.f1671a[i3];
                for (byte b12 : bArr) {
                    if (b11 == b12) {
                        i4 = c0696q.f1672b;
                    }
                }
                i3++;
            }
            j4 = ((long) (c0696q.f1673c - c0696q.f1672b)) + j3;
            c0696q = c0696q.f1676f;
            AbstractC0011i.m23b(c0696q);
            j3 = j4;
        }
        return -1L;
        return ((long) (i3 - i4)) + j3;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1261c(C0681b c0681b) {
        AbstractC0011i.m26e(c0681b, "bytes");
        byte[] bArr = c0681b.f1637f;
        int length = bArr.length;
        if (length < 0 || this.f1635g < length || bArr.length < length) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            if (m1259a(i3) != bArr[i3]) {
                return false;
            }
        }
        return true;
    }

    public final Object clone() {
        C0680a c0680a = new C0680a();
        if (this.f1635g != 0) {
            C0696q c0696q = this.f1634f;
            AbstractC0011i.m23b(c0696q);
            C0696q c0696qM1318c = c0696q.m1318c();
            c0680a.f1634f = c0696qM1318c;
            c0696qM1318c.f1677g = c0696qM1318c;
            c0696qM1318c.f1676f = c0696qM1318c;
            for (C0696q c0696q2 = c0696q.f1676f; c0696q2 != c0696q; c0696q2 = c0696q2.f1676f) {
                C0696q c0696q3 = c0696qM1318c.f1677g;
                AbstractC0011i.m23b(c0696q3);
                AbstractC0011i.m23b(c0696q2);
                c0696q3.m1317b(c0696q2.m1318c());
            }
            c0680a.f1635g = this.f1635g;
        }
        return c0680a;
    }

    /* JADX INFO: renamed from: d */
    public final byte m1262d() throws EOFException {
        if (this.f1635g == 0) {
            throw new EOFException();
        }
        C0696q c0696q = this.f1634f;
        AbstractC0011i.m23b(c0696q);
        int i3 = c0696q.f1672b;
        int i4 = c0696q.f1673c;
        int i5 = i3 + 1;
        byte b3 = c0696q.f1671a[i3];
        this.f1635g--;
        if (i5 == i4) {
            this.f1634f = c0696q.m1316a();
            AbstractC0697r.m1320a(c0696q);
        } else {
            c0696q.f1672b = i5;
        }
        return b3;
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m1263e(long j3) throws EOFException {
        if (j3 < 0 || j3 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j3).toString());
        }
        if (this.f1635g < j3) {
            throw new EOFException();
        }
        int i3 = (int) j3;
        byte[] bArr = new byte[i3];
        int i4 = 0;
        while (i4 < i3) {
            int i5 = read(bArr, i4, i3 - i4);
            if (i5 == -1) {
                throw new EOFException();
            }
            i4 += i5;
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0680a) {
                long j3 = this.f1635g;
                C0680a c0680a = (C0680a) obj;
                if (j3 == c0680a.f1635g) {
                    if (j3 != 0) {
                        C0696q c0696q = this.f1634f;
                        AbstractC0011i.m23b(c0696q);
                        C0696q c0696q2 = c0680a.f1634f;
                        AbstractC0011i.m23b(c0696q2);
                        int i3 = c0696q.f1672b;
                        int i4 = c0696q2.f1672b;
                        long j4 = 0;
                        while (j4 < this.f1635g) {
                            long jMin = Math.min(c0696q.f1673c - i3, c0696q2.f1673c - i4);
                            long j5 = 0;
                            while (j5 < jMin) {
                                int i5 = i3 + 1;
                                byte b3 = c0696q.f1671a[i3];
                                int i6 = i4 + 1;
                                if (b3 == c0696q2.f1671a[i4]) {
                                    j5++;
                                    i4 = i6;
                                    i3 = i5;
                                }
                            }
                            if (i3 == c0696q.f1673c) {
                                C0696q c0696q3 = c0696q.f1676f;
                                AbstractC0011i.m23b(c0696q3);
                                i3 = c0696q3.f1672b;
                                c0696q = c0696q3;
                            }
                            if (i4 == c0696q2.f1673c) {
                                c0696q2 = c0696q2.f1676f;
                                AbstractC0011i.m23b(c0696q2);
                                i4 = c0696q2.f1672b;
                            }
                            j4 += jMin;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p067R2.InterfaceC0699t
    /* JADX INFO: renamed from: f */
    public final long mo1264f(C0680a c0680a, long j3) {
        AbstractC0011i.m26e(c0680a, "sink");
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        long j4 = this.f1635g;
        if (j4 == 0) {
            return -1L;
        }
        if (j3 > j4) {
            j3 = j4;
        }
        c0680a.m1270l(this, j3);
        return j3;
    }

    /* JADX INFO: renamed from: g */
    public final C0681b m1265g(long j3) throws EOFException {
        if (j3 < 0 || j3 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j3).toString());
        }
        if (this.f1635g < j3) {
            throw new EOFException();
        }
        if (j3 < 4096) {
            return new C0681b(m1263e(j3));
        }
        C0681b c0681bM1268j = m1268j((int) j3);
        m1267i(j3);
        return c0681bM1268j;
    }

    /* JADX INFO: renamed from: h */
    public final int m1266h() throws EOFException {
        if (this.f1635g < 4) {
            throw new EOFException();
        }
        C0696q c0696q = this.f1634f;
        AbstractC0011i.m23b(c0696q);
        int i3 = c0696q.f1672b;
        int i4 = c0696q.f1673c;
        if (i4 - i3 < 4) {
            return ((m1262d() & 255) << 24) | ((m1262d() & 255) << 16) | ((m1262d() & 255) << 8) | (m1262d() & 255);
        }
        byte[] bArr = c0696q.f1671a;
        int i5 = i3 + 3;
        int i6 = ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 2] & 255) << 8);
        int i7 = i3 + 4;
        int i8 = i6 | (bArr[i5] & 255);
        this.f1635g -= 4;
        if (i7 == i4) {
            this.f1634f = c0696q.m1316a();
            AbstractC0697r.m1320a(c0696q);
        } else {
            c0696q.f1672b = i7;
        }
        return i8;
    }

    public final int hashCode() {
        C0696q c0696q = this.f1634f;
        if (c0696q == null) {
            return 0;
        }
        int i3 = 1;
        do {
            int i4 = c0696q.f1673c;
            for (int i5 = c0696q.f1672b; i5 < i4; i5++) {
                i3 = (i3 * 31) + c0696q.f1671a[i5];
            }
            c0696q = c0696q.f1676f;
            AbstractC0011i.m23b(c0696q);
        } while (c0696q != this.f1634f);
        return i3;
    }

    /* JADX INFO: renamed from: i */
    public final void m1267i(long j3) throws EOFException {
        while (j3 > 0) {
            C0696q c0696q = this.f1634f;
            if (c0696q == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j3, c0696q.f1673c - c0696q.f1672b);
            long j4 = iMin;
            this.f1635g -= j4;
            j3 -= j4;
            int i3 = c0696q.f1672b + iMin;
            c0696q.f1672b = i3;
            if (i3 == c0696q.f1673c) {
                this.f1634f = c0696q.m1316a();
                AbstractC0697r.m1320a(c0696q);
            }
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final C0681b m1268j(int i3) {
        if (i3 == 0) {
            return C0681b.f1636i;
        }
        AbstractC0872a.m1648f(this.f1635g, 0L, i3);
        C0696q c0696q = this.f1634f;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i3) {
            AbstractC0011i.m23b(c0696q);
            int i7 = c0696q.f1673c;
            int i8 = c0696q.f1672b;
            if (i7 == i8) {
                throw new AssertionError("s.limit == s.pos");
            }
            i5 += i7 - i8;
            i6++;
            c0696q = c0696q.f1676f;
        }
        byte[][] bArr = new byte[i6][];
        int[] iArr = new int[i6 * 2];
        C0696q c0696q2 = this.f1634f;
        int i9 = 0;
        while (i4 < i3) {
            AbstractC0011i.m23b(c0696q2);
            bArr[i9] = c0696q2.f1671a;
            i4 += c0696q2.f1673c - c0696q2.f1672b;
            iArr[i9] = Math.min(i4, i3);
            iArr[i9 + i6] = c0696q2.f1672b;
            c0696q2.f1674d = true;
            i9++;
            c0696q2 = c0696q2.f1676f;
        }
        return new C0698s(bArr, iArr);
    }

    /* JADX INFO: renamed from: k */
    public final C0696q m1269k(int i3) {
        if (i3 < 1 || i3 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C0696q c0696q = this.f1634f;
        if (c0696q == null) {
            C0696q c0696qM1321b = AbstractC0697r.m1321b();
            this.f1634f = c0696qM1321b;
            c0696qM1321b.f1677g = c0696qM1321b;
            c0696qM1321b.f1676f = c0696qM1321b;
            return c0696qM1321b;
        }
        C0696q c0696q2 = c0696q.f1677g;
        AbstractC0011i.m23b(c0696q2);
        if (c0696q2.f1673c + i3 <= 8192 && c0696q2.f1675e) {
            return c0696q2;
        }
        C0696q c0696qM1321b2 = AbstractC0697r.m1321b();
        c0696q2.m1317b(c0696qM1321b2);
        return c0696qM1321b2;
    }

    /* JADX INFO: renamed from: l */
    public final void m1270l(C0680a c0680a, long j3) {
        C0696q c0696qM1321b;
        AbstractC0011i.m26e(c0680a, "source");
        if (c0680a == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC0872a.m1648f(c0680a.f1635g, 0L, j3);
        while (j3 > 0) {
            C0696q c0696q = c0680a.f1634f;
            AbstractC0011i.m23b(c0696q);
            int i3 = c0696q.f1673c;
            C0696q c0696q2 = c0680a.f1634f;
            AbstractC0011i.m23b(c0696q2);
            long j4 = i3 - c0696q2.f1672b;
            int i4 = 0;
            if (j3 < j4) {
                C0696q c0696q3 = this.f1634f;
                C0696q c0696q4 = c0696q3 != null ? c0696q3.f1677g : null;
                if (c0696q4 != null && c0696q4.f1675e) {
                    if ((((long) c0696q4.f1673c) + j3) - ((long) (c0696q4.f1674d ? 0 : c0696q4.f1672b)) <= 8192) {
                        C0696q c0696q5 = c0680a.f1634f;
                        AbstractC0011i.m23b(c0696q5);
                        c0696q5.m1319d(c0696q4, (int) j3);
                        c0680a.f1635g -= j3;
                        this.f1635g += j3;
                        return;
                    }
                }
                C0696q c0696q6 = c0680a.f1634f;
                AbstractC0011i.m23b(c0696q6);
                int i5 = (int) j3;
                if (i5 <= 0 || i5 > c0696q6.f1673c - c0696q6.f1672b) {
                    throw new IllegalArgumentException("byteCount out of range");
                }
                if (i5 >= 1024) {
                    c0696qM1321b = c0696q6.m1318c();
                } else {
                    c0696qM1321b = AbstractC0697r.m1321b();
                    int i6 = c0696q6.f1672b;
                    AbstractC1987c.m3815K0(0, i6, i6 + i5, c0696q6.f1671a, c0696qM1321b.f1671a);
                }
                c0696qM1321b.f1673c = c0696qM1321b.f1672b + i5;
                c0696q6.f1672b += i5;
                C0696q c0696q7 = c0696q6.f1677g;
                AbstractC0011i.m23b(c0696q7);
                c0696q7.m1317b(c0696qM1321b);
                c0680a.f1634f = c0696qM1321b;
            }
            C0696q c0696q8 = c0680a.f1634f;
            AbstractC0011i.m23b(c0696q8);
            long j5 = c0696q8.f1673c - c0696q8.f1672b;
            c0680a.f1634f = c0696q8.m1316a();
            C0696q c0696q9 = this.f1634f;
            if (c0696q9 == null) {
                this.f1634f = c0696q8;
                c0696q8.f1677g = c0696q8;
                c0696q8.f1676f = c0696q8;
            } else {
                C0696q c0696q10 = c0696q9.f1677g;
                AbstractC0011i.m23b(c0696q10);
                c0696q10.m1317b(c0696q8);
                C0696q c0696q11 = c0696q8.f1677g;
                if (c0696q11 == c0696q8) {
                    throw new IllegalStateException("cannot compact");
                }
                AbstractC0011i.m23b(c0696q11);
                if (c0696q11.f1675e) {
                    int i7 = c0696q8.f1673c - c0696q8.f1672b;
                    C0696q c0696q12 = c0696q8.f1677g;
                    AbstractC0011i.m23b(c0696q12);
                    int i8 = 8192 - c0696q12.f1673c;
                    C0696q c0696q13 = c0696q8.f1677g;
                    AbstractC0011i.m23b(c0696q13);
                    if (!c0696q13.f1674d) {
                        C0696q c0696q14 = c0696q8.f1677g;
                        AbstractC0011i.m23b(c0696q14);
                        i4 = c0696q14.f1672b;
                    }
                    if (i7 <= i8 + i4) {
                        C0696q c0696q15 = c0696q8.f1677g;
                        AbstractC0011i.m23b(c0696q15);
                        c0696q8.m1319d(c0696q15, i7);
                        c0696q8.m1316a();
                        AbstractC0697r.m1320a(c0696q8);
                    }
                }
            }
            c0680a.f1635g -= j5;
            this.f1635g += j5;
            j3 -= j5;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m1271m(C0681b c0681b) {
        AbstractC0011i.m26e(c0681b, "byteString");
        c0681b.mo1289o(this, c0681b.mo1279b());
    }

    /* JADX INFO: renamed from: n */
    public final void m1272n(byte[] bArr, int i3, int i4) {
        AbstractC0011i.m26e(bArr, "source");
        long j3 = i4;
        AbstractC0872a.m1648f(bArr.length, i3, j3);
        int i5 = i4 + i3;
        while (i3 < i5) {
            C0696q c0696qM1269k = m1269k(1);
            int iMin = Math.min(i5 - i3, 8192 - c0696qM1269k.f1673c);
            int i6 = i3 + iMin;
            AbstractC1987c.m3815K0(c0696qM1269k.f1673c, i3, i6, bArr, c0696qM1269k.f1671a);
            c0696qM1269k.f1673c += iMin;
            i3 = i6;
        }
        this.f1635g += j3;
    }

    /* JADX INFO: renamed from: o */
    public final void m1273o(int i3) {
        C0696q c0696qM1269k = m1269k(1);
        int i4 = c0696qM1269k.f1673c;
        c0696qM1269k.f1673c = i4 + 1;
        c0696qM1269k.f1671a[i4] = (byte) i3;
        this.f1635g++;
    }

    /* JADX INFO: renamed from: p */
    public final void m1274p(String str) {
        char cCharAt;
        AbstractC0011i.m26e(str, "string");
        int length = str.length();
        if (length < 0) {
            throw new IllegalArgumentException(AbstractC0010h.m14i(length, "endIndex < beginIndex: ", " < 0").toString());
        }
        if (length > str.length()) {
            StringBuilder sbM3554d = AbstractC1664d0.m3554d(length, "endIndex > string.length: ", " > ");
            sbM3554d.append(str.length());
            throw new IllegalArgumentException(sbM3554d.toString().toString());
        }
        int i3 = 0;
        while (i3 < length) {
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 128) {
                C0696q c0696qM1269k = m1269k(1);
                int i4 = c0696qM1269k.f1673c - i3;
                int iMin = Math.min(length, 8192 - i4);
                int i5 = i3 + 1;
                byte[] bArr = c0696qM1269k.f1671a;
                bArr[i3 + i4] = (byte) cCharAt2;
                while (true) {
                    i3 = i5;
                    if (i3 >= iMin || (cCharAt = str.charAt(i3)) >= 128) {
                        break;
                    }
                    i5 = i3 + 1;
                    bArr[i3 + i4] = (byte) cCharAt;
                }
                int i6 = c0696qM1269k.f1673c;
                int i7 = (i4 + i3) - i6;
                c0696qM1269k.f1673c = i6 + i7;
                this.f1635g += (long) i7;
            } else {
                if (cCharAt2 < 2048) {
                    C0696q c0696qM1269k2 = m1269k(2);
                    int i8 = c0696qM1269k2.f1673c;
                    byte[] bArr2 = c0696qM1269k2.f1671a;
                    bArr2[i8] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i8 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c0696qM1269k2.f1673c = i8 + 2;
                    this.f1635g += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    C0696q c0696qM1269k3 = m1269k(3);
                    int i9 = c0696qM1269k3.f1673c;
                    byte[] bArr3 = c0696qM1269k3.f1671a;
                    bArr3[i9] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i9 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i9 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c0696qM1269k3.f1673c = i9 + 3;
                    this.f1635g += 3;
                } else {
                    int i10 = i3 + 1;
                    char cCharAt3 = i10 < length ? str.charAt(i10) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        m1273o(63);
                        i3 = i10;
                    } else {
                        int i11 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        C0696q c0696qM1269k4 = m1269k(4);
                        int i12 = c0696qM1269k4.f1673c;
                        byte[] bArr4 = c0696qM1269k4.f1671a;
                        bArr4[i12] = (byte) ((i11 >> 18) | 240);
                        bArr4[i12 + 1] = (byte) (((i11 >> 12) & 63) | 128);
                        bArr4[i12 + 2] = (byte) (((i11 >> 6) & 63) | 128);
                        bArr4[i12 + 3] = (byte) ((i11 & 63) | 128);
                        c0696qM1269k4.f1673c = i12 + 4;
                        this.f1635g += 4;
                        i3 += 2;
                    }
                }
                i3++;
            }
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        AbstractC0011i.m26e(byteBuffer, "sink");
        C0696q c0696q = this.f1634f;
        if (c0696q == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c0696q.f1673c - c0696q.f1672b);
        byteBuffer.put(c0696q.f1671a, c0696q.f1672b, iMin);
        int i3 = c0696q.f1672b + iMin;
        c0696q.f1672b = i3;
        this.f1635g -= (long) iMin;
        if (i3 == c0696q.f1673c) {
            this.f1634f = c0696q.m1316a();
            AbstractC0697r.m1320a(c0696q);
        }
        return iMin;
    }

    public final String toString() {
        long j3 = this.f1635g;
        if (j3 <= 2147483647L) {
            return m1268j((int) j3).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f1635g).toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        AbstractC0011i.m26e(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i3 = iRemaining;
        while (i3 > 0) {
            C0696q c0696qM1269k = m1269k(1);
            int iMin = Math.min(i3, 8192 - c0696qM1269k.f1673c);
            byteBuffer.get(c0696qM1269k.f1671a, c0696qM1269k.f1673c, iMin);
            i3 -= iMin;
            c0696qM1269k.f1673c += iMin;
        }
        this.f1635g += (long) iRemaining;
        return iRemaining;
    }

    public final int read(byte[] bArr, int i3, int i4) {
        AbstractC0011i.m26e(bArr, "sink");
        AbstractC0872a.m1648f(bArr.length, i3, i4);
        C0696q c0696q = this.f1634f;
        if (c0696q == null) {
            return -1;
        }
        int iMin = Math.min(i4, c0696q.f1673c - c0696q.f1672b);
        int i5 = c0696q.f1672b;
        AbstractC1987c.m3815K0(i3, i5, i5 + iMin, c0696q.f1671a, bArr);
        int i6 = c0696q.f1672b + iMin;
        c0696q.f1672b = i6;
        this.f1635g -= (long) iMin;
        if (i6 == c0696q.f1673c) {
            this.f1634f = c0696q.m1316a();
            AbstractC0697r.m1320a(c0696q);
        }
        return iMin;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
    }

    @Override // java.io.Flushable
    public final void flush() {
    }
}
