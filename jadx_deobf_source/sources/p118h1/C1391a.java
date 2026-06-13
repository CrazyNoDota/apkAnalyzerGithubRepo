package p118h1;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: h1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1391a {

    /* JADX INFO: renamed from: b */
    public static final C1391a f3661b = new C1391a(Collections.unmodifiableMap(new HashMap()));

    /* JADX INFO: renamed from: a */
    public final Map f3662a;

    public C1391a(Map map) {
        this.f3662a = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1391a) {
            return this.f3662a.equals(((C1391a) obj).f3662a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3662a.hashCode();
    }

    public final String toString() {
        return this.f3662a.toString();
    }
}
