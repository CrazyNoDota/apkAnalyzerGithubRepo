package p104d0;

import java.math.BigInteger;
import p003A2.AbstractC0011i;
import p030H2.AbstractC0261l;
import p049N.C0541d;
import p150p2.C1947f;

/* JADX INFO: renamed from: d0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1319i implements Comparable {

    /* JADX INFO: renamed from: k */
    public static final C1319i f3465k;

    /* JADX INFO: renamed from: f */
    public final int f3466f;

    /* JADX INFO: renamed from: g */
    public final int f3467g;

    /* JADX INFO: renamed from: h */
    public final int f3468h;

    /* JADX INFO: renamed from: i */
    public final String f3469i;

    /* JADX INFO: renamed from: j */
    public final C1947f f3470j = new C1947f(new C0541d(4, this));

    static {
        new C1319i(0, 0, 0, "");
        f3465k = new C1319i(0, 1, 0, "");
        new C1319i(1, 0, 0, "");
    }

    public C1319i(int i3, int i4, int i5, String str) {
        this.f3466f = i3;
        this.f3467g = i4;
        this.f3468h = i5;
        this.f3469i = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1319i c1319i = (C1319i) obj;
        AbstractC0011i.m26e(c1319i, "other");
        Object objM3808a = this.f3470j.m3808a();
        AbstractC0011i.m25d(objM3808a, "<get-bigInteger>(...)");
        Object objM3808a2 = c1319i.f3470j.m3808a();
        AbstractC0011i.m25d(objM3808a2, "<get-bigInteger>(...)");
        return ((BigInteger) objM3808a).compareTo((BigInteger) objM3808a2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1319i)) {
            return false;
        }
        C1319i c1319i = (C1319i) obj;
        return this.f3466f == c1319i.f3466f && this.f3467g == c1319i.f3467g && this.f3468h == c1319i.f3468h;
    }

    public final int hashCode() {
        return ((((527 + this.f3466f) * 31) + this.f3467g) * 31) + this.f3468h;
    }

    public final String toString() {
        String str;
        String str2 = this.f3469i;
        if (AbstractC0261l.m669h0(str2)) {
            str = "";
        } else {
            str = "-" + str2;
        }
        return this.f3466f + '.' + this.f3467g + '.' + this.f3468h + str;
    }
}
