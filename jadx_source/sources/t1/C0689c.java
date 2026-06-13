package t1;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: t1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0689c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f5406b;

    public C0689c(String str, Map map) {
        this.f5405a = str;
        this.f5406b = map;
    }

    public static C0689c a(String str) {
        return new C0689c(str, Collections.emptyMap());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0689c)) {
            return false;
        }
        C0689c c0689c = (C0689c) obj;
        return this.f5405a.equals(c0689c.f5405a) && this.f5406b.equals(c0689c.f5406b);
    }

    public final int hashCode() {
        return this.f5406b.hashCode() + (this.f5405a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f5405a + ", properties=" + this.f5406b.values() + "}";
    }
}
