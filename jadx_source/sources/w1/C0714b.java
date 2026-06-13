package w1;

import java.io.OutputStream;

/* JADX INFO: renamed from: w1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0714b extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5483f;

    @Override // java.io.OutputStream
    public final void write(int i3) {
        this.f5483f++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f5483f += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i3, int i4) {
        int i5;
        if (i3 >= 0 && i3 <= bArr.length && i4 >= 0 && (i5 = i3 + i4) <= bArr.length && i5 >= 0) {
            this.f5483f += (long) i4;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
