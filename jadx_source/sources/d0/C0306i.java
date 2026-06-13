package d0;

import H2.l;
import java.math.BigInteger;
import p2.C0636f;

/* JADX INFO: renamed from: d0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0306i implements Comparable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0306i f3316k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0636f f3321j = new C0636f(new N.d(4, this));

    static {
        new C0306i(0, 0, 0, "");
        f3316k = new C0306i(0, 1, 0, "");
        new C0306i(1, 0, 0, "");
    }

    public C0306i(int i3, int i4, int i5, String str) {
        this.f3317f = i3;
        this.f3318g = i4;
        this.f3319h = i5;
        this.f3320i = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0306i c0306i = (C0306i) obj;
        A2.i.e(c0306i, "other");
        Object objA = this.f3321j.a();
        A2.i.d(objA, "<get-bigInteger>(...)");
        Object objA2 = c0306i.f3321j.a();
        A2.i.d(objA2, "<get-bigInteger>(...)");
        return ((BigInteger) objA).compareTo((BigInteger) objA2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0306i)) {
            return false;
        }
        C0306i c0306i = (C0306i) obj;
        return this.f3317f == c0306i.f3317f && this.f3318g == c0306i.f3318g && this.f3319h == c0306i.f3319h;
    }

    public final int hashCode() {
        return ((((527 + this.f3317f) * 31) + this.f3318g) * 31) + this.f3319h;
    }

    public final String toString() {
        String str;
        String str2 = this.f3320i;
        if (l.h0(str2)) {
            str = "";
        } else {
            str = "-" + str2;
        }
        return this.f3317f + '.' + this.f3318g + '.' + this.f3319h + str;
    }
}
