package h1;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: h1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0343a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0343a f3506b = new C0343a(Collections.unmodifiableMap(new HashMap()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f3507a;

    public C0343a(Map map) {
        this.f3507a = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0343a) {
            return this.f3507a.equals(((C0343a) obj).f3507a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3507a.hashCode();
    }

    public final String toString() {
        return this.f3507a.toString();
    }
}
