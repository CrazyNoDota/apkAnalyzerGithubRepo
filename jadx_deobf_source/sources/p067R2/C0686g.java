package p067R2;

import java.io.FileInputStream;
import java.io.IOException;
import p003A2.AbstractC0011i;
import p030H2.AbstractC0261l;

/* JADX INFO: renamed from: R2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0686g implements InterfaceC0699t {

    /* JADX INFO: renamed from: f */
    public final FileInputStream f1654f;

    public C0686g(FileInputStream fileInputStream) {
        this.f1654f = fileInputStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f1654f.close();
    }

    @Override // p067R2.InterfaceC0699t
    /* JADX INFO: renamed from: f */
    public final long mo1264f(C0680a c0680a, long j3) throws IOException {
        String message;
        AbstractC0011i.m26e(c0680a, "sink");
        if (j3 == 0) {
            return 0L;
        }
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        try {
            C0696q c0696qM1269k = c0680a.m1269k(1);
            int i3 = this.f1654f.read(c0696qM1269k.f1671a, c0696qM1269k.f1673c, (int) Math.min(j3, 8192 - c0696qM1269k.f1673c));
            if (i3 != -1) {
                c0696qM1269k.f1673c += i3;
                long j4 = i3;
                c0680a.f1635g += j4;
                return j4;
            }
            if (c0696qM1269k.f1672b != c0696qM1269k.f1673c) {
                return -1L;
            }
            c0680a.f1634f = c0696qM1269k.m1316a();
            AbstractC0697r.m1320a(c0696qM1269k);
            return -1L;
        } catch (AssertionError e) {
            int i4 = AbstractC0690k.f1660a;
            if (e.getCause() == null || (message = e.getMessage()) == null || AbstractC0261l.m667f0(0, 2, message, "getsockname failed", false) < 0) {
                throw e;
            }
            throw new IOException(e);
        }
    }

    public final String toString() {
        return "source(" + this.f1654f + ')';
    }
}
