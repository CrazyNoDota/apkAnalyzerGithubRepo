package g0;

import java.util.Collection;
import java.util.List;
import q2.AbstractC0645d;

/* JADX INFO: renamed from: g0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0329j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3462a;

    public C0329j(List list) {
        this.f3462a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C0329j.class.equals(obj.getClass())) {
            return false;
        }
        return this.f3462a.equals(((C0329j) obj).f3462a);
    }

    public final int hashCode() {
        return this.f3462a.hashCode();
    }

    public final String toString() {
        return AbstractC0645d.Q((Collection) this.f3462a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
