package R2;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ReentrantLock f1590i = new ReentrantLock();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RandomAccessFile f1591j;

    public h(boolean z3, RandomAccessFile randomAccessFile) {
        this.f1587f = z3;
        this.f1591j = randomAccessFile;
    }

    public static c b(h hVar) {
        if (!hVar.f1587f) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = hVar.f1590i;
        reentrantLock.lock();
        try {
            if (hVar.f1588g) {
                throw new IllegalStateException("closed");
            }
            hVar.f1589h++;
            reentrantLock.unlock();
            return new c(hVar, 0L);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void a() {
        if (!this.f1587f) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f1590i;
        reentrantLock.lock();
        try {
            if (this.f1588g) {
                throw new IllegalStateException("closed");
            }
            synchronized (this) {
                this.f1591j.getFD().sync();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long c() {
        long length;
        ReentrantLock reentrantLock = this.f1590i;
        reentrantLock.lock();
        try {
            if (this.f1588g) {
                throw new IllegalStateException("closed");
            }
            synchronized (this) {
                length = this.f1591j.length();
            }
            return length;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f1590i;
        reentrantLock.lock();
        try {
            if (this.f1588g) {
                return;
            }
            this.f1588g = true;
            if (this.f1589h != 0) {
                return;
            }
            synchronized (this) {
                this.f1591j.close();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final d d(long j3) {
        ReentrantLock reentrantLock = this.f1590i;
        reentrantLock.lock();
        try {
            if (this.f1588g) {
                throw new IllegalStateException("closed");
            }
            this.f1589h++;
            reentrantLock.unlock();
            return new d(this, j3);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
