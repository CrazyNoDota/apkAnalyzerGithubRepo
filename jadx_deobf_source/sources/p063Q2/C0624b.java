package p063Q2;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0012j;
import p030H2.C0260k;
import p033I1.C0271C;
import p034I2.InterfaceC0364m0;
import p035J.C0388K;
import p041K2.AbstractC0452d;
import p041K2.AbstractC0457i;
import p041K2.C0450b;
import p041K2.C0455g;
import p041K2.C0456h;
import p041K2.C0458j;
import p150p2.C1949h;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: Q2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0624b extends AbstractC0012j implements InterfaceC2199l {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f1457g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f1458h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object f1459i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0624b(Object obj, int i3, Object obj2) {
        super(1);
        this.f1457g = i3;
        this.f1458h = obj;
        this.f1459i = obj2;
    }

    @Override // p184z2.InterfaceC2199l
    /* JADX INFO: renamed from: j */
    public final Object mo32j(Object obj) {
        Object c0455g;
        C0458j c0458j;
        C1949h c1949h;
        C1949h c1949h2;
        switch (this.f1457g) {
            case 0:
                ((C0625c) this.f1459i).getClass();
                ((C0626d) this.f1458h).m1179e(null);
                return C1949h.f5410a;
            case 1:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0626d.f1462g;
                ((C0625c) this.f1459i).getClass();
                C0626d c0626d = (C0626d) this.f1458h;
                atomicReferenceFieldUpdater.set(c0626d, null);
                c0626d.m1179e(null);
                return C1949h.f5410a;
            default:
                Throwable th = (Throwable) obj;
                ((C0260k) this.f1458h).mo32j(th);
                C0271C c0271c = (C0271C) this.f1459i;
                ((C0450b) c0271c.f548h).m937f(th, false);
                do {
                    C0450b c0450b = (C0450b) c0271c.f548h;
                    c0450b.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = C0450b.f1020i;
                    long j3 = atomicLongFieldUpdater.get(c0450b);
                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = C0450b.f1019h;
                    long j4 = atomicLongFieldUpdater2.get(c0450b);
                    if (c0450b.m948r(j4, true)) {
                        c0455g = new C0455g(c0450b.m944m());
                    } else {
                        long j5 = j4 & 1152921504606846975L;
                        Object obj2 = AbstractC0457i.f1054a;
                        if (j3 >= j5) {
                            c0455g = obj2;
                        } else {
                            Object obj3 = AbstractC0452d.f1041k;
                            C0458j c0458j2 = (C0458j) C0450b.f1024m.get(c0450b);
                            for (boolean z3 = true; !c0450b.m948r(atomicLongFieldUpdater2.get(c0450b), z3); z3 = true) {
                                long andIncrement = atomicLongFieldUpdater.getAndIncrement(c0450b);
                                long j6 = AbstractC0452d.f1032b;
                                Object obj4 = obj2;
                                long j7 = andIncrement / j6;
                                int i3 = (int) (andIncrement % j6);
                                if (c0458j2.f1325h != j7) {
                                    C0458j c0458jM942k = c0450b.m942k(j7, c0458j2);
                                    if (c0458jM942k == null) {
                                        continue;
                                        obj2 = obj4;
                                    } else {
                                        c0458j = c0458jM942k;
                                    }
                                } else {
                                    c0458j = c0458j2;
                                }
                                Object objM932A = c0450b.m932A(c0458j, i3, andIncrement, obj3);
                                if (objM932A == AbstractC0452d.f1043m) {
                                    InterfaceC0364m0 interfaceC0364m0 = obj3 instanceof InterfaceC0364m0 ? (InterfaceC0364m0) obj3 : null;
                                    if (interfaceC0364m0 != null) {
                                        interfaceC0364m0.mo850a(c0458j, i3);
                                    }
                                    c0450b.m934C(andIncrement);
                                    c0458j.m1115h();
                                    obj2 = obj4;
                                } else if (objM932A == AbstractC0452d.f1045o) {
                                    if (andIncrement < c0450b.m947p()) {
                                        c0458j.m1094a();
                                    }
                                    c0458j2 = c0458j;
                                    obj2 = obj4;
                                } else {
                                    if (objM932A == AbstractC0452d.f1044n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    c0458j.m1094a();
                                    obj2 = objM932A;
                                }
                                c0455g = obj2;
                            }
                            c0455g = new C0455g(c0450b.m944m());
                        }
                    }
                    c1949h = null;
                    if (c0455g instanceof C0456h) {
                        c0455g = null;
                    }
                    c1949h2 = C1949h.f5410a;
                    if (c0455g != null) {
                        C0388K.f828g.mo664i(c0455g, th);
                        c1949h = c1949h2;
                    }
                } while (c1949h != null);
                return c1949h2;
        }
    }
}
