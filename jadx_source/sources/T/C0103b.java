package T;

/* JADX INFO: renamed from: T.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0103b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1721a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0103b f1722b;

    public final int a(int i3) {
        C0103b c0103b = this.f1722b;
        if (c0103b == null) {
            return i3 >= 64 ? Long.bitCount(this.f1721a) : Long.bitCount(this.f1721a & ((1 << i3) - 1));
        }
        if (i3 < 64) {
            return Long.bitCount(this.f1721a & ((1 << i3) - 1));
        }
        return Long.bitCount(this.f1721a) + c0103b.a(i3 - 64);
    }

    public final boolean b(int i3) {
        if (i3 < 64) {
            return (this.f1721a & (1 << i3)) != 0;
        }
        if (this.f1722b == null) {
            this.f1722b = new C0103b();
        }
        return this.f1722b.b(i3 - 64);
    }

    public final void c() {
        this.f1721a = 0L;
        C0103b c0103b = this.f1722b;
        if (c0103b != null) {
            c0103b.c();
        }
    }

    public final String toString() {
        if (this.f1722b == null) {
            return Long.toBinaryString(this.f1721a);
        }
        return this.f1722b.toString() + "xx" + Long.toBinaryString(this.f1721a);
    }
}
