package D0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class m extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f206c;

    public m(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f206c = bArr;
    }

    @Override // D0.l
    public final byte[] g() {
        return this.f206c;
    }
}
