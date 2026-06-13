package p2;

import A2.i;
import java.io.Serializable;

/* JADX INFO: renamed from: p2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0634d implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Throwable f5165f;

    public C0634d(Throwable th) {
        i.e(th, "exception");
        this.f5165f = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0634d) {
            if (i.a(this.f5165f, ((C0634d) obj).f5165f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5165f.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f5165f + ')';
    }
}
