package p073T1;

import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: T1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0764a {

    /* JADX INFO: renamed from: a */
    public final String f1887a;

    /* JADX INFO: renamed from: b */
    public final String f1888b;

    /* JADX INFO: renamed from: c */
    public final String f1889c;

    public C0764a(String str, String str2) {
        this.f1887a = str;
        this.f1888b = null;
        this.f1889c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0764a.class != obj.getClass()) {
            return false;
        }
        C0764a c0764a = (C0764a) obj;
        if (this.f1887a.equals(c0764a.f1887a)) {
            return this.f1889c.equals(c0764a.f1889c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1889c.hashCode() + (this.f1887a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DartEntrypoint( bundle path: ");
        sb.append(this.f1887a);
        sb.append(", function: ");
        return AbstractC1664d0.m3553c(sb, this.f1889c, " )");
    }

    public C0764a(String str, String str2, String str3) {
        this.f1887a = str;
        this.f1888b = str2;
        this.f1889c = str3;
    }
}
