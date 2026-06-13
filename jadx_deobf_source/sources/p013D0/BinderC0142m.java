package p013D0;

import java.util.Arrays;

/* JADX INFO: renamed from: D0.m */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0142m extends AbstractBinderC0141l {

    /* JADX INFO: renamed from: c */
    public final byte[] f220c;

    public BinderC0142m(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f220c = bArr;
    }

    @Override // p013D0.AbstractBinderC0141l
    /* JADX INFO: renamed from: g */
    public final byte[] mo496g() {
        return this.f220c;
    }
}
