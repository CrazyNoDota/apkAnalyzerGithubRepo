package p067R2;

import java.io.IOException;
import java.io.InputStream;
import p003A2.AbstractC0011i;
import p091a.AbstractC0872a;

/* JADX INFO: renamed from: R2.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0694o extends InputStream {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0695p f1667f;

    public C0694o(C0695p c0695p) {
        this.f1667f = c0695p;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        C0695p c0695p = this.f1667f;
        if (c0695p.f1670h) {
            throw new IOException("closed");
        }
        return (int) Math.min(c0695p.f1669g.f1635g, Integer.MAX_VALUE);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f1667f.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        C0695p c0695p = this.f1667f;
        if (c0695p.f1670h) {
            throw new IOException("closed");
        }
        C0680a c0680a = c0695p.f1669g;
        if (c0680a.f1635g == 0 && c0695p.f1668f.mo1264f(c0680a, 8192L) == -1) {
            return -1;
        }
        return c0680a.m1262d() & 255;
    }

    public final String toString() {
        return this.f1667f + ".inputStream()";
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        AbstractC0011i.m26e(bArr, "data");
        C0695p c0695p = this.f1667f;
        if (!c0695p.f1670h) {
            AbstractC0872a.m1648f(bArr.length, i3, i4);
            C0680a c0680a = c0695p.f1669g;
            if (c0680a.f1635g == 0 && c0695p.f1668f.mo1264f(c0680a, 8192L) == -1) {
                return -1;
            }
            return c0680a.read(bArr, i3, i4);
        }
        throw new IOException("closed");
    }
}
