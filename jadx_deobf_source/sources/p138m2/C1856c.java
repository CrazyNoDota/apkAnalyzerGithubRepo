package p138m2;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: m2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1856c extends WeakReference {

    /* JADX INFO: renamed from: a */
    public final int f5190a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1856c(Object obj) {
        this(obj, null);
        AbstractC0011i.m26e(obj, "instance");
    }

    public final boolean equals(Object obj) {
        T t3 = get();
        return t3 != 0 ? (obj instanceof C1856c) && ((C1856c) obj).get() == t3 : obj == this;
    }

    public final int hashCode() {
        return this.f5190a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1856c(Object obj, ReferenceQueue referenceQueue) {
        super(obj, referenceQueue);
        AbstractC0011i.m26e(obj, "instance");
        this.f5190a = System.identityHashCode(obj);
    }
}
