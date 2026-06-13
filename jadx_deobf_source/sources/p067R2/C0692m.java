package p067R2;

import java.io.IOException;
import java.io.OutputStream;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: R2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0692m extends OutputStream {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0693n f1663f;

    public C0692m(C0693n c0693n) {
        this.f1663f = c0693n;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.f1663f.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        C0693n c0693n = this.f1663f;
        if (c0693n.f1666h) {
            return;
        }
        c0693n.flush();
    }

    public final String toString() {
        return this.f1663f + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int i3) throws IOException {
        C0693n c0693n = this.f1663f;
        if (c0693n.f1666h) {
            throw new IOException("closed");
        }
        c0693n.f1665g.m1273o((byte) i3);
        c0693n.m1309a();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i3, int i4) throws IOException {
        AbstractC0011i.m26e(bArr, "data");
        C0693n c0693n = this.f1663f;
        if (!c0693n.f1666h) {
            c0693n.f1665g.m1272n(bArr, i3, i4);
            c0693n.m1309a();
            return;
        }
        throw new IOException("closed");
    }
}
