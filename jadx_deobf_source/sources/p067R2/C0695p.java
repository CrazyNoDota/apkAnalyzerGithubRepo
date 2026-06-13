package p067R2;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import p003A2.AbstractC0011i;
import p030H2.AbstractC0250a;

/* JADX INFO: renamed from: R2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0695p implements InterfaceC0699t, ReadableByteChannel {

    /* JADX INFO: renamed from: f */
    public final InterfaceC0699t f1668f;

    /* JADX INFO: renamed from: g */
    public final C0680a f1669g;

    /* JADX INFO: renamed from: h */
    public boolean f1670h;

    public C0695p(InterfaceC0699t interfaceC0699t) {
        AbstractC0011i.m26e(interfaceC0699t, "source");
        this.f1668f = interfaceC0699t;
        this.f1669g = new C0680a();
    }

    /* JADX INFO: renamed from: a */
    public final int m1310a() throws EOFException {
        m1314e(4L);
        int iM1266h = this.f1669g.m1266h();
        return ((iM1266h & 255) << 24) | (((-16777216) & iM1266h) >>> 24) | ((16711680 & iM1266h) >>> 8) | ((65280 & iM1266h) << 8);
    }

    /* JADX INFO: renamed from: b */
    public final long m1311b() throws EOFException {
        long jM1266h;
        m1314e(8L);
        C0680a c0680a = this.f1669g;
        if (c0680a.f1635g < 8) {
            throw new EOFException();
        }
        C0696q c0696q = c0680a.f1634f;
        AbstractC0011i.m23b(c0696q);
        int i3 = c0696q.f1672b;
        int i4 = c0696q.f1673c;
        if (i4 - i3 < 8) {
            jM1266h = ((((long) c0680a.m1266h()) & 4294967295L) << 32) | (4294967295L & ((long) c0680a.m1266h()));
        } else {
            byte[] bArr = c0696q.f1671a;
            int i5 = i3 + 7;
            long j3 = ((((long) bArr[i3]) & 255) << 56) | ((((long) bArr[i3 + 1]) & 255) << 48) | ((((long) bArr[i3 + 2]) & 255) << 40) | ((((long) bArr[i3 + 3]) & 255) << 32) | ((((long) bArr[i3 + 4]) & 255) << 24) | ((((long) bArr[i3 + 5]) & 255) << 16) | ((((long) bArr[i3 + 6]) & 255) << 8);
            int i6 = i3 + 8;
            long j4 = j3 | (((long) bArr[i5]) & 255);
            c0680a.f1635g -= 8;
            if (i6 == i4) {
                c0680a.f1634f = c0696q.m1316a();
                AbstractC0697r.m1320a(c0696q);
            } else {
                c0696q.f1672b = i6;
            }
            jM1266h = j4;
        }
        return ((jM1266h & 255) << 56) | (((-72057594037927936L) & jM1266h) >>> 56) | ((71776119061217280L & jM1266h) >>> 40) | ((280375465082880L & jM1266h) >>> 24) | ((1095216660480L & jM1266h) >>> 8) | ((4278190080L & jM1266h) << 8) | ((16711680 & jM1266h) << 24) | ((65280 & jM1266h) << 40);
    }

    /* JADX INFO: renamed from: c */
    public final short m1312c() throws EOFException {
        short sM1262d;
        m1314e(2L);
        C0680a c0680a = this.f1669g;
        if (c0680a.f1635g < 2) {
            throw new EOFException();
        }
        C0696q c0696q = c0680a.f1634f;
        AbstractC0011i.m23b(c0696q);
        int i3 = c0696q.f1672b;
        int i4 = c0696q.f1673c;
        if (i4 - i3 < 2) {
            sM1262d = (short) ((c0680a.m1262d() & 255) | ((c0680a.m1262d() & 255) << 8));
        } else {
            int i5 = i3 + 1;
            byte[] bArr = c0696q.f1671a;
            int i6 = (bArr[i3] & 255) << 8;
            int i7 = i3 + 2;
            int i8 = (bArr[i5] & 255) | i6;
            c0680a.f1635g -= 2;
            if (i7 == i4) {
                c0680a.f1634f = c0696q.m1316a();
                AbstractC0697r.m1320a(c0696q);
            } else {
                c0696q.f1672b = i7;
            }
            sM1262d = (short) i8;
        }
        return (short) (((sM1262d & 255) << 8) | ((65280 & sM1262d) >>> 8));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.f1670h) {
            return;
        }
        this.f1670h = true;
        this.f1668f.close();
        C0680a c0680a = this.f1669g;
        c0680a.m1267i(c0680a.f1635g);
    }

    /* JADX INFO: renamed from: d */
    public final String m1313d(long j3) throws EOFException {
        m1314e(j3);
        C0680a c0680a = this.f1669g;
        c0680a.getClass();
        Charset charset = AbstractC0250a.f494a;
        AbstractC0011i.m26e(charset, "charset");
        if (j3 < 0 || j3 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j3).toString());
        }
        if (c0680a.f1635g < j3) {
            throw new EOFException();
        }
        if (j3 == 0) {
            return "";
        }
        C0696q c0696q = c0680a.f1634f;
        AbstractC0011i.m23b(c0696q);
        int i3 = c0696q.f1672b;
        if (((long) i3) + j3 > c0696q.f1673c) {
            return new String(c0680a.m1263e(j3), charset);
        }
        int i4 = (int) j3;
        String str = new String(c0696q.f1671a, i3, i4, charset);
        int i5 = c0696q.f1672b + i4;
        c0696q.f1672b = i5;
        c0680a.f1635g -= j3;
        if (i5 == c0696q.f1673c) {
            c0680a.f1634f = c0696q.m1316a();
            AbstractC0697r.m1320a(c0696q);
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    public final void m1314e(long j3) throws EOFException {
        C0680a c0680a;
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        if (this.f1670h) {
            throw new IllegalStateException("closed");
        }
        do {
            c0680a = this.f1669g;
            if (c0680a.f1635g >= j3) {
                return;
            }
        } while (this.f1668f.mo1264f(c0680a, 8192L) != -1);
        throw new EOFException();
    }

    @Override // p067R2.InterfaceC0699t
    /* JADX INFO: renamed from: f */
    public final long mo1264f(C0680a c0680a, long j3) {
        AbstractC0011i.m26e(c0680a, "sink");
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        if (this.f1670h) {
            throw new IllegalStateException("closed");
        }
        C0680a c0680a2 = this.f1669g;
        if (c0680a2.f1635g == 0 && this.f1668f.mo1264f(c0680a2, 8192L) == -1) {
            return -1L;
        }
        return c0680a2.mo1264f(c0680a, Math.min(j3, c0680a2.f1635g));
    }

    /* JADX INFO: renamed from: g */
    public final void m1315g(long j3) throws EOFException {
        if (this.f1670h) {
            throw new IllegalStateException("closed");
        }
        while (j3 > 0) {
            C0680a c0680a = this.f1669g;
            if (c0680a.f1635g == 0 && this.f1668f.mo1264f(c0680a, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j3, c0680a.f1635g);
            c0680a.m1267i(jMin);
            j3 -= jMin;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f1670h;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        AbstractC0011i.m26e(byteBuffer, "sink");
        C0680a c0680a = this.f1669g;
        if (c0680a.f1635g == 0 && this.f1668f.mo1264f(c0680a, 8192L) == -1) {
            return -1;
        }
        return c0680a.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.f1668f + ')';
    }
}
