package k2;

/* JADX INFO: renamed from: k2.O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0499O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumC0497M f4586b;

    public C0499O(String str, EnumC0497M enumC0497M) {
        this.f4585a = str;
        this.f4586b = enumC0497M;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0499O)) {
            return false;
        }
        C0499O c0499o = (C0499O) obj;
        return A2.i.a(this.f4585a, c0499o.f4585a) && this.f4586b == c0499o.f4586b;
    }

    public final int hashCode() {
        String str = this.f4585a;
        return this.f4586b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "StringListResult(jsonEncodedValue=" + this.f4585a + ", type=" + this.f4586b + ")";
    }
}
