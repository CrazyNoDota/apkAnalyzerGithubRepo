package p067R2;

import java.io.Closeable;
import java.io.Flushable;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: R2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0693n implements Closeable, Flushable, WritableByteChannel {

    /* JADX INFO: renamed from: f */
    public final C0682c f1664f;

    /* JADX INFO: renamed from: g */
    public final C0680a f1665g = new C0680a();

    /* JADX INFO: renamed from: h */
    public boolean f1666h;

    public C0693n(C0682c c0682c) {
        this.f1664f = c0682c;
    }

    /* JADX INFO: renamed from: a */
    public final void m1309a() {
        if (this.f1666h) {
            throw new IllegalStateException("closed");
        }
        C0680a c0680a = this.f1665g;
        long j3 = c0680a.f1635g;
        if (j3 == 0) {
            j3 = 0;
        } else {
            C0696q c0696q = c0680a.f1634f;
            AbstractC0011i.m23b(c0696q);
            C0696q c0696q2 = c0696q.f1677g;
            AbstractC0011i.m23b(c0696q2);
            int i3 = c0696q2.f1673c;
            if (i3 < 8192 && c0696q2.f1675e) {
                j3 -= (long) (i3 - c0696q2.f1672b);
            }
        }
        if (j3 > 0) {
            this.f1664f.m1290a(c0680a, j3);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws Throwable {
        C0682c c0682c = this.f1664f;
        if (this.f1666h) {
            return;
        }
        try {
            C0680a c0680a = this.f1665g;
            long j3 = c0680a.f1635g;
            if (j3 > 0) {
                c0682c.m1290a(c0680a, j3);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            c0682c.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f1666h = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.f1666h) {
            throw new IllegalStateException("closed");
        }
        C0680a c0680a = this.f1665g;
        long j3 = c0680a.f1635g;
        C0682c c0682c = this.f1664f;
        if (j3 > 0) {
            c0682c.m1290a(c0680a, j3);
        }
        c0682c.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f1666h;
    }

    public final String toString() {
        return "buffer(" + this.f1664f + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        AbstractC0011i.m26e(byteBuffer, "source");
        if (this.f1666h) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f1665g.write(byteBuffer);
        m1309a();
        return iWrite;
    }
}
