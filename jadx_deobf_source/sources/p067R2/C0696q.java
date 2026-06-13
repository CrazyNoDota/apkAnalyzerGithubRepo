package p067R2;

import p003A2.AbstractC0011i;
import p154q2.AbstractC1987c;

/* JADX INFO: renamed from: R2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0696q {

    /* JADX INFO: renamed from: a */
    public final byte[] f1671a;

    /* JADX INFO: renamed from: b */
    public int f1672b;

    /* JADX INFO: renamed from: c */
    public int f1673c;

    /* JADX INFO: renamed from: d */
    public boolean f1674d;

    /* JADX INFO: renamed from: e */
    public final boolean f1675e;

    /* JADX INFO: renamed from: f */
    public C0696q f1676f;

    /* JADX INFO: renamed from: g */
    public C0696q f1677g;

    public C0696q() {
        this.f1671a = new byte[8192];
        this.f1675e = true;
        this.f1674d = false;
    }

    /* JADX INFO: renamed from: a */
    public final C0696q m1316a() {
        C0696q c0696q = this.f1676f;
        if (c0696q == this) {
            c0696q = null;
        }
        C0696q c0696q2 = this.f1677g;
        AbstractC0011i.m23b(c0696q2);
        c0696q2.f1676f = this.f1676f;
        C0696q c0696q3 = this.f1676f;
        AbstractC0011i.m23b(c0696q3);
        c0696q3.f1677g = this.f1677g;
        this.f1676f = null;
        this.f1677g = null;
        return c0696q;
    }

    /* JADX INFO: renamed from: b */
    public final void m1317b(C0696q c0696q) {
        AbstractC0011i.m26e(c0696q, "segment");
        c0696q.f1677g = this;
        c0696q.f1676f = this.f1676f;
        C0696q c0696q2 = this.f1676f;
        AbstractC0011i.m23b(c0696q2);
        c0696q2.f1677g = c0696q;
        this.f1676f = c0696q;
    }

    /* JADX INFO: renamed from: c */
    public final C0696q m1318c() {
        this.f1674d = true;
        return new C0696q(this.f1671a, this.f1672b, this.f1673c, true);
    }

    /* JADX INFO: renamed from: d */
    public final void m1319d(C0696q c0696q, int i3) {
        AbstractC0011i.m26e(c0696q, "sink");
        if (!c0696q.f1675e) {
            throw new IllegalStateException("only owner can write");
        }
        int i4 = c0696q.f1673c;
        int i5 = i4 + i3;
        byte[] bArr = c0696q.f1671a;
        if (i5 > 8192) {
            if (c0696q.f1674d) {
                throw new IllegalArgumentException();
            }
            int i6 = c0696q.f1672b;
            if (i5 - i6 > 8192) {
                throw new IllegalArgumentException();
            }
            AbstractC1987c.m3815K0(0, i6, i4, bArr, bArr);
            c0696q.f1673c -= c0696q.f1672b;
            c0696q.f1672b = 0;
        }
        int i7 = c0696q.f1673c;
        int i8 = this.f1672b;
        AbstractC1987c.m3815K0(i7, i8, i8 + i3, this.f1671a, bArr);
        c0696q.f1673c += i3;
        this.f1672b += i3;
    }

    public C0696q(byte[] bArr, int i3, int i4, boolean z3) {
        AbstractC0011i.m26e(bArr, "data");
        this.f1671a = bArr;
        this.f1672b = i3;
        this.f1673c = i4;
        this.f1674d = z3;
        this.f1675e = false;
    }
}
