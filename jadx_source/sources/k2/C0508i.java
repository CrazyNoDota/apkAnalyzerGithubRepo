package k2;

/* JADX INFO: renamed from: k2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0508i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4603b;

    public C0508i(String str, boolean z3) {
        this.f4602a = str;
        this.f4603b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0508i)) {
            return false;
        }
        C0508i c0508i = (C0508i) obj;
        return A2.i.a(this.f4602a, c0508i.f4602a) && this.f4603b == c0508i.f4603b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        String str = this.f4602a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z3 = this.f4603b;
        ?? r1 = z3;
        if (z3) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final String toString() {
        return "SharedPreferencesPigeonOptions(fileName=" + this.f4602a + ", useDataStore=" + this.f4603b + ")";
    }
}
