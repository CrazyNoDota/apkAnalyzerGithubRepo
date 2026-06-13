package p071T;

/* JADX INFO: renamed from: T.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0736b {

    /* JADX INFO: renamed from: a */
    public long f1801a = 0;

    /* JADX INFO: renamed from: b */
    public C0736b f1802b;

    /* JADX INFO: renamed from: a */
    public final int m1348a(int i3) {
        C0736b c0736b = this.f1802b;
        if (c0736b == null) {
            return i3 >= 64 ? Long.bitCount(this.f1801a) : Long.bitCount(this.f1801a & ((1 << i3) - 1));
        }
        if (i3 < 64) {
            return Long.bitCount(this.f1801a & ((1 << i3) - 1));
        }
        return Long.bitCount(this.f1801a) + c0736b.m1348a(i3 - 64);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1349b(int i3) {
        if (i3 < 64) {
            return (this.f1801a & (1 << i3)) != 0;
        }
        if (this.f1802b == null) {
            this.f1802b = new C0736b();
        }
        return this.f1802b.m1349b(i3 - 64);
    }

    /* JADX INFO: renamed from: c */
    public final void m1350c() {
        this.f1801a = 0L;
        C0736b c0736b = this.f1802b;
        if (c0736b != null) {
            c0736b.m1350c();
        }
    }

    public final String toString() {
        if (this.f1802b == null) {
            return Long.toBinaryString(this.f1801a);
        }
        return this.f1802b.toString() + "xx" + Long.toBinaryString(this.f1801a);
    }
}
