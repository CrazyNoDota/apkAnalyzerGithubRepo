package p033I1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: I1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0291d extends FilterInputStream {

    /* JADX INFO: renamed from: f */
    public long f632f;

    /* JADX INFO: renamed from: g */
    public long f633g;

    public C0291d(InputStream inputStream) {
        super(inputStream);
        this.f633g = -1L;
        this.f632f = 1048577L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        return (int) Math.min(((FilterInputStream) this).in.available(), this.f632f);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i3) {
        ((FilterInputStream) this).in.mark(i3);
        this.f633g = this.f632f;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (this.f632f == 0) {
            return -1;
        }
        int i3 = ((FilterInputStream) this).in.read();
        if (i3 != -1) {
            this.f632f--;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.f633g == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.f632f = this.f633g;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j3) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(Math.min(j3, this.f632f));
        this.f632f -= jSkip;
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        long j3 = this.f632f;
        if (j3 == 0) {
            return -1;
        }
        int i5 = ((FilterInputStream) this).in.read(bArr, i3, (int) Math.min(i4, j3));
        if (i5 != -1) {
            this.f632f -= (long) i5;
        }
        return i5;
    }
}
