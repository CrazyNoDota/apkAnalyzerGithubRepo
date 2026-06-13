package T1;

import k.d0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1803c;

    public a(String str, String str2) {
        this.f1801a = str;
        this.f1802b = null;
        this.f1803c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f1801a.equals(aVar.f1801a)) {
            return this.f1803c.equals(aVar.f1803c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1803c.hashCode() + (this.f1801a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DartEntrypoint( bundle path: ");
        sb.append(this.f1801a);
        sb.append(", function: ");
        return d0.c(sb, this.f1803c, " )");
    }

    public a(String str, String str2, String str3) {
        this.f1801a = str;
        this.f1802b = str2;
        this.f1803c = str3;
    }
}
