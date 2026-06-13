package p2;

import A2.i;
import java.io.Serializable;

/* JADX INFO: renamed from: p2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0633c implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f5163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f5164g;

    public C0633c(Object obj, Object obj2) {
        this.f5163f = obj;
        this.f5164g = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0633c)) {
            return false;
        }
        C0633c c0633c = (C0633c) obj;
        return i.a(this.f5163f, c0633c.f5163f) && i.a(this.f5164g, c0633c.f5164g);
    }

    public final int hashCode() {
        Object obj = this.f5163f;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f5164g;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f5163f + ", " + this.f5164g + ')';
    }
}
