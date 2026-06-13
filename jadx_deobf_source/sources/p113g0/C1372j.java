package p113g0;

import java.util.Collection;
import java.util.List;
import p154q2.AbstractC1988d;

/* JADX INFO: renamed from: g0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1372j {

    /* JADX INFO: renamed from: a */
    public final Object f3616a;

    public C1372j(List list) {
        this.f3616a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C1372j.class.equals(obj.getClass())) {
            return false;
        }
        return this.f3616a.equals(((C1372j) obj).f3616a);
    }

    public final int hashCode() {
        return this.f3616a.hashCode();
    }

    public final String toString() {
        return AbstractC1988d.m3818Q((Collection) this.f3616a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
