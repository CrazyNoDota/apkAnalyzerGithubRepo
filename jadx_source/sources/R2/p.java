package R2;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class p implements t, ReadableByteChannel {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f1600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f1601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1602h;

    public p(t tVar) {
        A2.i.e(tVar, "source");
        this.f1600f = tVar;
        this.f1601g = new a();
    }

    public final int a() throws EOFException {
        e(4L);
        int iH = this.f1601g.h();
        return ((iH & 255) << 24) | (((-16777216) & iH) >>> 24) | ((16711680 & iH) >>> 8) | ((65280 & iH) << 8);
    }

    public final long b() throws EOFException {
        long jH;
        e(8L);
        a aVar = this.f1601g;
        if (aVar.f1568g < 8) {
            throw new EOFException();
        }
        q qVar = aVar.f1567f;
        A2.i.b(qVar);
        int i3 = qVar.f1604b;
        int i4 = qVar.f1605c;
        if (i4 - i3 < 8) {
            jH = ((((long) aVar.h()) & 4294967295L) << 32) | (4294967295L & ((long) aVar.h()));
        } else {
            byte[] bArr = qVar.f1603a;
            int i5 = i3 + 7;
            long j3 = ((((long) bArr[i3]) & 255) << 56) | ((((long) bArr[i3 + 1]) & 255) << 48) | ((((long) bArr[i3 + 2]) & 255) << 40) | ((((long) bArr[i3 + 3]) & 255) << 32) | ((((long) bArr[i3 + 4]) & 255) << 24) | ((((long) bArr[i3 + 5]) & 255) << 16) | ((((long) bArr[i3 + 6]) & 255) << 8);
            int i6 = i3 + 8;
            long j4 = j3 | (((long) bArr[i5]) & 255);
            aVar.f1568g -= 8;
            if (i6 == i4) {
                aVar.f1567f = qVar.a();
                r.a(qVar);
            } else {
                qVar.f1604b = i6;
            }
            jH = j4;
        }
        return ((jH & 255) << 56) | (((-72057594037927936L) & jH) >>> 56) | ((71776119061217280L & jH) >>> 40) | ((280375465082880L & jH) >>> 24) | ((1095216660480L & jH) >>> 8) | ((4278190080L & jH) << 8) | ((16711680 & jH) << 24) | ((65280 & jH) << 40);
    }

    public final short c() throws EOFException {
        short sD;
        e(2L);
        a aVar = this.f1601g;
        if (aVar.f1568g < 2) {
            throw new EOFException();
        }
        q qVar = aVar.f1567f;
        A2.i.b(qVar);
        int i3 = qVar.f1604b;
        int i4 = qVar.f1605c;
        if (i4 - i3 < 2) {
            sD = (short) ((aVar.d() & 255) | ((aVar.d() & 255) << 8));
        } else {
            int i5 = i3 + 1;
            byte[] bArr = qVar.f1603a;
            int i6 = (bArr[i3] & 255) << 8;
            int i7 = i3 + 2;
            int i8 = (bArr[i5] & 255) | i6;
            aVar.f1568g -= 2;
            if (i7 == i4) {
                aVar.f1567f = qVar.a();
                r.a(qVar);
            } else {
                qVar.f1604b = i7;
            }
            sD = (short) i8;
        }
        return (short) (((sD & 255) << 8) | ((65280 & sD) >>> 8));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.f1602h) {
            return;
        }
        this.f1602h = true;
        this.f1600f.close();
        a aVar = this.f1601g;
        aVar.i(aVar.f1568g);
    }

    public final String d(long j3) throws EOFException {
        e(j3);
        a aVar = this.f1601g;
        aVar.getClass();
        Charset charset = H2.a.f462a;
        A2.i.e(charset, "charset");
        if (j3 < 0 || j3 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j3).toString());
        }
        if (aVar.f1568g < j3) {
            throw new EOFException();
        }
        if (j3 == 0) {
            return "";
        }
        q qVar = aVar.f1567f;
        A2.i.b(qVar);
        int i3 = qVar.f1604b;
        if (((long) i3) + j3 > qVar.f1605c) {
            return new String(aVar.e(j3), charset);
        }
        int i4 = (int) j3;
        String str = new String(qVar.f1603a, i3, i4, charset);
        int i5 = qVar.f1604b + i4;
        qVar.f1604b = i5;
        aVar.f1568g -= j3;
        if (i5 == qVar.f1605c) {
            aVar.f1567f = qVar.a();
            r.a(qVar);
        }
        return str;
    }

    public final void e(long j3) throws EOFException {
        a aVar;
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        if (this.f1602h) {
            throw new IllegalStateException("closed");
        }
        do {
            aVar = this.f1601g;
            if (aVar.f1568g >= j3) {
                return;
            }
        } while (this.f1600f.f(aVar, 8192L) != -1);
        throw new EOFException();
    }

    @Override // R2.t
    public final long f(a aVar, long j3) {
        A2.i.e(aVar, "sink");
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        if (this.f1602h) {
            throw new IllegalStateException("closed");
        }
        a aVar2 = this.f1601g;
        if (aVar2.f1568g == 0 && this.f1600f.f(aVar2, 8192L) == -1) {
            return -1L;
        }
        return aVar2.f(aVar, Math.min(j3, aVar2.f1568g));
    }

    public final void g(long j3) throws EOFException {
        if (this.f1602h) {
            throw new IllegalStateException("closed");
        }
        while (j3 > 0) {
            a aVar = this.f1601g;
            if (aVar.f1568g == 0 && this.f1600f.f(aVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j3, aVar.f1568g);
            aVar.i(jMin);
            j3 -= jMin;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f1602h;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        A2.i.e(byteBuffer, "sink");
        a aVar = this.f1601g;
        if (aVar.f1568g == 0 && this.f1600f.f(aVar, 8192L) == -1) {
            return -1;
        }
        return aVar.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.f1600f + ')';
    }
}
