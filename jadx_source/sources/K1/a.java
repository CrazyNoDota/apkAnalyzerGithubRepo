package K1;

import k.d0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f965b;

    public a(String str, String str2) {
        this.f964a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f965b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f964a.equals(aVar.f964a) && this.f965b.equals(aVar.f965b);
    }

    public final int hashCode() {
        return ((this.f964a.hashCode() ^ 1000003) * 1000003) ^ this.f965b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.f964a);
        sb.append(", version=");
        return d0.c(sb, this.f965b, "}");
    }
}
