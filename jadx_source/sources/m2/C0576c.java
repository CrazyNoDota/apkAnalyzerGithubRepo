package m2;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: m2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0576c extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4958a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0576c(Object obj) {
        this(obj, null);
        A2.i.e(obj, "instance");
    }

    public final boolean equals(Object obj) {
        T t3 = get();
        return t3 != 0 ? (obj instanceof C0576c) && ((C0576c) obj).get() == t3 : obj == this;
    }

    public final int hashCode() {
        return this.f4958a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0576c(Object obj, ReferenceQueue referenceQueue) {
        super(obj, referenceQueue);
        A2.i.e(obj, "instance");
        this.f4958a = System.identityHashCode(obj);
    }
}
