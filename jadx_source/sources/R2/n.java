package R2;

import java.io.Closeable;
import java.io.Flushable;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Closeable, Flushable, WritableByteChannel {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f1596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f1597g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1598h;

    public n(c cVar) {
        this.f1596f = cVar;
    }

    public final void a() {
        if (this.f1598h) {
            throw new IllegalStateException("closed");
        }
        a aVar = this.f1597g;
        long j3 = aVar.f1568g;
        if (j3 == 0) {
            j3 = 0;
        } else {
            q qVar = aVar.f1567f;
            A2.i.b(qVar);
            q qVar2 = qVar.f1608g;
            A2.i.b(qVar2);
            int i3 = qVar2.f1605c;
            if (i3 < 8192 && qVar2.e) {
                j3 -= (long) (i3 - qVar2.f1604b);
            }
        }
        if (j3 > 0) {
            this.f1596f.a(aVar, j3);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws Throwable {
        c cVar = this.f1596f;
        if (this.f1598h) {
            return;
        }
        try {
            a aVar = this.f1597g;
            long j3 = aVar.f1568g;
            if (j3 > 0) {
                cVar.a(aVar, j3);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            cVar.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f1598h = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.f1598h) {
            throw new IllegalStateException("closed");
        }
        a aVar = this.f1597g;
        long j3 = aVar.f1568g;
        c cVar = this.f1596f;
        if (j3 > 0) {
            cVar.a(aVar, j3);
        }
        cVar.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f1598h;
    }

    public final String toString() {
        return "buffer(" + this.f1596f + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        A2.i.e(byteBuffer, "source");
        if (this.f1598h) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f1597g.write(byteBuffer);
        a();
        return iWrite;
    }
}
