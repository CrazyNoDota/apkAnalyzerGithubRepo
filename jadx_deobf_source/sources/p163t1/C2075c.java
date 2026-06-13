package p163t1;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: t1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2075c {

    /* JADX INFO: renamed from: a */
    public final String f5658a;

    /* JADX INFO: renamed from: b */
    public final Map f5659b;

    public C2075c(String str, Map map) {
        this.f5658a = str;
        this.f5659b = map;
    }

    /* JADX INFO: renamed from: a */
    public static C2075c m3915a(String str) {
        return new C2075c(str, Collections.emptyMap());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2075c)) {
            return false;
        }
        C2075c c2075c = (C2075c) obj;
        return this.f5658a.equals(c2075c.f5658a) && this.f5659b.equals(c2075c.f5659b);
    }

    public final int hashCode() {
        return this.f5659b.hashCode() + (this.f5658a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f5658a + ", properties=" + this.f5659b.values() + "}";
    }
}
