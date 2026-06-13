package R2;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class m extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f1595f;

    public m(n nVar) {
        this.f1595f = nVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.f1595f.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        n nVar = this.f1595f;
        if (nVar.f1598h) {
            return;
        }
        nVar.flush();
    }

    public final String toString() {
        return this.f1595f + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int i3) throws IOException {
        n nVar = this.f1595f;
        if (nVar.f1598h) {
            throw new IOException("closed");
        }
        nVar.f1597g.o((byte) i3);
        nVar.a();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i3, int i4) throws IOException {
        A2.i.e(bArr, "data");
        n nVar = this.f1595f;
        if (!nVar.f1598h) {
            nVar.f1597g.n(bArr, i3, i4);
            nVar.a();
            return;
        }
        throw new IOException("closed");
    }
}
