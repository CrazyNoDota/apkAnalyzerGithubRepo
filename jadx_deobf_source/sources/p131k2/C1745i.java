package p131k2;

import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: k2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1745i {

    /* JADX INFO: renamed from: a */
    public final String f4817a;

    /* JADX INFO: renamed from: b */
    public final boolean f4818b;

    public C1745i(String str, boolean z3) {
        this.f4817a = str;
        this.f4818b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1745i)) {
            return false;
        }
        C1745i c1745i = (C1745i) obj;
        return AbstractC0011i.m22a(this.f4817a, c1745i.f4817a) && this.f4818b == c1745i.f4818b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        String str = this.f4817a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z3 = this.f4818b;
        ?? r1 = z3;
        if (z3) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final String toString() {
        return "SharedPreferencesPigeonOptions(fileName=" + this.f4817a + ", useDataStore=" + this.f4818b + ")";
    }
}
