package p150p2;

import java.io.Serializable;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: p2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1944c implements Serializable {

    /* JADX INFO: renamed from: f */
    public final Object f5403f;

    /* JADX INFO: renamed from: g */
    public final Object f5404g;

    public C1944c(Object obj, Object obj2) {
        this.f5403f = obj;
        this.f5404g = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1944c)) {
            return false;
        }
        C1944c c1944c = (C1944c) obj;
        return AbstractC0011i.m22a(this.f5403f, c1944c.f5403f) && AbstractC0011i.m22a(this.f5404g, c1944c.f5404g);
    }

    public final int hashCode() {
        Object obj = this.f5403f;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f5404g;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f5403f + ", " + this.f5404g + ')';
    }
}
