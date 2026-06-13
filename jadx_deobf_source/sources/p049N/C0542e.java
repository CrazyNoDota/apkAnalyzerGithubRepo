package p049N;

import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: N.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0542e {

    /* JADX INFO: renamed from: a */
    public final String f1266a;

    public C0542e(String str) {
        AbstractC0011i.m26e(str, "name");
        this.f1266a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0542e)) {
            return false;
        }
        return AbstractC0011i.m22a(this.f1266a, ((C0542e) obj).f1266a);
    }

    public final int hashCode() {
        return this.f1266a.hashCode();
    }

    public final String toString() {
        return this.f1266a;
    }
}
