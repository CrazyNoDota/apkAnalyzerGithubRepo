package p019E2;

/* JADX INFO: renamed from: E2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0164c extends C0162a {

    /* JADX INFO: renamed from: i */
    public static final C0164c f273i = new C0164c(1, 0, 1);

    @Override // p019E2.C0162a
    public final boolean equals(Object obj) {
        if (obj instanceof C0164c) {
            if (!isEmpty() || !((C0164c) obj).isEmpty()) {
                C0164c c0164c = (C0164c) obj;
                if (this.f266f == c0164c.f266f) {
                    if (this.f267g == c0164c.f267g) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m534g(int i3) {
        return this.f266f <= i3 && i3 <= this.f267g;
    }

    @Override // p019E2.C0162a
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f266f * 31) + this.f267g;
    }

    @Override // p019E2.C0162a
    public final boolean isEmpty() {
        return this.f266f > this.f267g;
    }

    @Override // p019E2.C0162a
    public final String toString() {
        return this.f266f + ".." + this.f267g;
    }
}
