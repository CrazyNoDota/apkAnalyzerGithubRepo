package I2;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: I2.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0057m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z2.l f711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f712d;
    public final Throwable e;

    public C0057m(Object obj, E e, z2.l lVar, Object obj2, Throwable th) {
        this.f709a = obj;
        this.f710b = e;
        this.f711c = lVar;
        this.f712d = obj2;
        this.e = th;
    }

    public static C0057m a(C0057m c0057m, E e, CancellationException cancellationException, int i3) {
        Object obj = c0057m.f709a;
        if ((i3 & 2) != 0) {
            e = c0057m.f710b;
        }
        E e3 = e;
        z2.l lVar = c0057m.f711c;
        Object obj2 = c0057m.f712d;
        Throwable th = cancellationException;
        if ((i3 & 16) != 0) {
            th = c0057m.e;
        }
        c0057m.getClass();
        return new C0057m(obj, e3, lVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0057m)) {
            return false;
        }
        C0057m c0057m = (C0057m) obj;
        return A2.i.a(this.f709a, c0057m.f709a) && A2.i.a(this.f710b, c0057m.f710b) && A2.i.a(this.f711c, c0057m.f711c) && A2.i.a(this.f712d, c0057m.f712d) && A2.i.a(this.e, c0057m.e);
    }

    public final int hashCode() {
        Object obj = this.f709a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        E e = this.f710b;
        int iHashCode2 = (iHashCode + (e == null ? 0 : e.hashCode())) * 31;
        z2.l lVar = this.f711c;
        int iHashCode3 = (iHashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.f712d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f709a + ", cancelHandler=" + this.f710b + ", onCancellation=" + this.f711c + ", idempotentResume=" + this.f712d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ C0057m(Object obj, E e, z2.l lVar, CancellationException cancellationException, int i3) {
        this(obj, (i3 & 2) != 0 ? null : e, (i3 & 4) != 0 ? null : lVar, (Object) null, (i3 & 16) != 0 ? null : cancellationException);
    }
}
