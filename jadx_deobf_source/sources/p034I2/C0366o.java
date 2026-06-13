package p034I2;

import p003A2.AbstractC0011i;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: I2.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0366o {

    /* JADX INFO: renamed from: a */
    public final Object f757a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2199l f758b;

    public C0366o(Object obj, InterfaceC2199l interfaceC2199l) {
        this.f757a = obj;
        this.f758b = interfaceC2199l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0366o)) {
            return false;
        }
        C0366o c0366o = (C0366o) obj;
        return AbstractC0011i.m22a(this.f757a, c0366o.f757a) && AbstractC0011i.m22a(this.f758b, c0366o.f758b);
    }

    public final int hashCode() {
        Object obj = this.f757a;
        return this.f758b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f757a + ", onCancellation=" + this.f758b + ')';
    }
}
