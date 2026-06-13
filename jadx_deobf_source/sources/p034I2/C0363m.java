package p034I2;

import java.util.concurrent.CancellationException;
import p003A2.AbstractC0011i;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: I2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0363m {

    /* JADX INFO: renamed from: a */
    public final Object f750a;

    /* JADX INFO: renamed from: b */
    public final C0318E f751b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2199l f752c;

    /* JADX INFO: renamed from: d */
    public final Object f753d;

    /* JADX INFO: renamed from: e */
    public final Throwable f754e;

    public C0363m(Object obj, C0318E c0318e, InterfaceC2199l interfaceC2199l, Object obj2, Throwable th) {
        this.f750a = obj;
        this.f751b = c0318e;
        this.f752c = interfaceC2199l;
        this.f753d = obj2;
        this.f754e = th;
    }

    /* JADX INFO: renamed from: a */
    public static C0363m m867a(C0363m c0363m, C0318E c0318e, CancellationException cancellationException, int i3) {
        Object obj = c0363m.f750a;
        if ((i3 & 2) != 0) {
            c0318e = c0363m.f751b;
        }
        C0318E c0318e2 = c0318e;
        InterfaceC2199l interfaceC2199l = c0363m.f752c;
        Object obj2 = c0363m.f753d;
        Throwable th = cancellationException;
        if ((i3 & 16) != 0) {
            th = c0363m.f754e;
        }
        c0363m.getClass();
        return new C0363m(obj, c0318e2, interfaceC2199l, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0363m)) {
            return false;
        }
        C0363m c0363m = (C0363m) obj;
        return AbstractC0011i.m22a(this.f750a, c0363m.f750a) && AbstractC0011i.m22a(this.f751b, c0363m.f751b) && AbstractC0011i.m22a(this.f752c, c0363m.f752c) && AbstractC0011i.m22a(this.f753d, c0363m.f753d) && AbstractC0011i.m22a(this.f754e, c0363m.f754e);
    }

    public final int hashCode() {
        Object obj = this.f750a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        C0318E c0318e = this.f751b;
        int iHashCode2 = (iHashCode + (c0318e == null ? 0 : c0318e.hashCode())) * 31;
        InterfaceC2199l interfaceC2199l = this.f752c;
        int iHashCode3 = (iHashCode2 + (interfaceC2199l == null ? 0 : interfaceC2199l.hashCode())) * 31;
        Object obj2 = this.f753d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f754e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f750a + ", cancelHandler=" + this.f751b + ", onCancellation=" + this.f752c + ", idempotentResume=" + this.f753d + ", cancelCause=" + this.f754e + ')';
    }

    public /* synthetic */ C0363m(Object obj, C0318E c0318e, InterfaceC2199l interfaceC2199l, CancellationException cancellationException, int i3) {
        this(obj, (i3 & 2) != 0 ? null : c0318e, (i3 & 4) != 0 ? null : interfaceC2199l, (Object) null, (i3 & 16) != 0 ? null : cancellationException);
    }
}
