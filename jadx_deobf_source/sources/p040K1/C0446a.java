package p040K1;

import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: K1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0446a {

    /* JADX INFO: renamed from: a */
    public final String f1009a;

    /* JADX INFO: renamed from: b */
    public final String f1010b;

    public C0446a(String str, String str2) {
        this.f1009a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f1010b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0446a)) {
            return false;
        }
        C0446a c0446a = (C0446a) obj;
        return this.f1009a.equals(c0446a.f1009a) && this.f1010b.equals(c0446a.f1010b);
    }

    public final int hashCode() {
        return ((this.f1009a.hashCode() ^ 1000003) * 1000003) ^ this.f1010b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.f1009a);
        sb.append(", version=");
        return AbstractC1664d0.m3553c(sb, this.f1010b, "}");
    }
}
