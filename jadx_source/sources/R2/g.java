package R2;

import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class g implements t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FileInputStream f1586f;

    public g(FileInputStream fileInputStream) {
        this.f1586f = fileInputStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f1586f.close();
    }

    @Override // R2.t
    public final long f(a aVar, long j3) throws IOException {
        String message;
        A2.i.e(aVar, "sink");
        if (j3 == 0) {
            return 0L;
        }
        if (j3 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j3).toString());
        }
        try {
            q qVarK = aVar.k(1);
            int i3 = this.f1586f.read(qVarK.f1603a, qVarK.f1605c, (int) Math.min(j3, 8192 - qVarK.f1605c));
            if (i3 != -1) {
                qVarK.f1605c += i3;
                long j4 = i3;
                aVar.f1568g += j4;
                return j4;
            }
            if (qVarK.f1604b != qVarK.f1605c) {
                return -1L;
            }
            aVar.f1567f = qVarK.a();
            r.a(qVarK);
            return -1L;
        } catch (AssertionError e) {
            int i4 = k.f1592a;
            if (e.getCause() == null || (message = e.getMessage()) == null || H2.l.f0(0, 2, message, "getsockname failed", false) < 0) {
                throw e;
            }
            throw new IOException(e);
        }
    }

    public final String toString() {
        return "source(" + this.f1586f + ')';
    }
}
