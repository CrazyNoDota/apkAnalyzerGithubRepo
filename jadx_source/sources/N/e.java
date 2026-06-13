package N;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1216a;

    public e(String str) {
        A2.i.e(str, "name");
        this.f1216a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        return A2.i.a(this.f1216a, ((e) obj).f1216a);
    }

    public final int hashCode() {
        return this.f1216a.hashCode();
    }

    public final String toString() {
        return this.f1216a;
    }
}
