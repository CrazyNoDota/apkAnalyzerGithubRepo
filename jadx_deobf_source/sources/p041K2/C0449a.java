package p041K2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p003A2.AbstractC0011i;
import p034I2.AbstractC0374w;
import p034I2.C0349f;
import p034I2.InterfaceC0364m0;
import p044L2.C0485f;
import p046M0.AbstractC0511a;
import p052N2.AbstractC0573u;
import p052N2.AbstractC0574v;
import p052N2.C0568p;
import p052N2.C0575w;
import p074T2.AbstractC0776a;
import p157r2.InterfaceC2047i;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: K2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0449a implements InterfaceC0364m0 {

    /* JADX INFO: renamed from: f */
    public Object f1016f = AbstractC0452d.f1046p;

    /* JADX INFO: renamed from: g */
    public C0349f f1017g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0450b f1018h;

    public C0449a(C0450b c0450b) {
        this.f1018h = c0450b;
    }

    @Override // p034I2.InterfaceC0364m0
    /* JADX INFO: renamed from: a */
    public final void mo850a(AbstractC0573u abstractC0573u, int i3) {
        C0349f c0349f = this.f1017g;
        if (c0349f != null) {
            c0349f.mo850a(abstractC0573u, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m926b(C0485f c0485f) throws Throwable {
        C0349f c0349f;
        Boolean bool;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0450b.f1024m;
        C0450b c0450b = this.f1018h;
        C0458j c0458j = (C0458j) atomicReferenceFieldUpdater.get(c0450b);
        while (true) {
            c0450b.getClass();
            if (c0450b.m948r(C0450b.f1019h.get(c0450b), true)) {
                this.f1016f = AbstractC0452d.f1042l;
                Throwable thM944m = c0450b.m944m();
                if (thM944m == null) {
                    return Boolean.FALSE;
                }
                int i3 = AbstractC0574v.f1326a;
                throw thM944m;
            }
            long andIncrement = C0450b.f1020i.getAndIncrement(c0450b);
            long j3 = AbstractC0452d.f1032b;
            long j4 = andIncrement / j3;
            int i4 = (int) (andIncrement % j3);
            if (c0458j.f1325h != j4) {
                C0458j c0458jM942k = c0450b.m942k(j4, c0458j);
                if (c0458jM942k == null) {
                    continue;
                } else {
                    c0458j = c0458jM942k;
                }
            }
            Object objM932A = c0450b.m932A(c0458j, i4, andIncrement, null);
            C0575w c0575w = AbstractC0452d.f1043m;
            if (objM932A == c0575w) {
                throw new IllegalStateException("unreachable");
            }
            C0575w c0575w2 = AbstractC0452d.f1045o;
            if (objM932A == c0575w2) {
                if (andIncrement < c0450b.m947p()) {
                    c0458j.m1094a();
                }
            } else {
                if (objM932A != AbstractC0452d.f1044n) {
                    c0458j.m1094a();
                    this.f1016f = objM932A;
                    return Boolean.TRUE;
                }
                C0450b c0450b2 = this.f1018h;
                C0349f c0349fM871c = AbstractC0374w.m871c(AbstractC0511a.m1036u(c0485f));
                try {
                    this.f1017g = c0349fM871c;
                    c0349f = c0349fM871c;
                    try {
                        Object objM932A2 = c0450b2.m932A(c0458j, i4, andIncrement, this);
                        if (objM932A2 == c0575w) {
                            mo850a(c0458j, i4);
                        } else {
                            C0568p c0568p = null;
                            InterfaceC2047i interfaceC2047i = c0349f.f742j;
                            InterfaceC2199l interfaceC2199l = c0450b2.f1029g;
                            if (objM932A2 == c0575w2) {
                                if (andIncrement < c0450b2.m947p()) {
                                    c0458j.m1094a();
                                }
                                C0458j c0458j2 = (C0458j) C0450b.f1024m.get(c0450b2);
                                while (true) {
                                    if (c0450b2.m948r(C0450b.f1019h.get(c0450b2), true)) {
                                        C0349f c0349f2 = this.f1017g;
                                        AbstractC0011i.m23b(c0349f2);
                                        this.f1017g = null;
                                        this.f1016f = AbstractC0452d.f1042l;
                                        Throwable thM944m2 = c0450b.m944m();
                                        if (thM944m2 == null) {
                                            c0349f2.mo811m(Boolean.FALSE);
                                        } else {
                                            c0349f2.mo811m(AbstractC0776a.m1445l(thM944m2));
                                        }
                                    } else {
                                        long andIncrement2 = C0450b.f1020i.getAndIncrement(c0450b2);
                                        long j5 = AbstractC0452d.f1032b;
                                        long j6 = andIncrement2 / j5;
                                        int i5 = (int) (andIncrement2 % j5);
                                        if (c0458j2.f1325h != j6) {
                                            C0458j c0458jM942k2 = c0450b2.m942k(j6, c0458j2);
                                            if (c0458jM942k2 != null) {
                                                c0458j2 = c0458jM942k2;
                                            }
                                        }
                                        InterfaceC2199l interfaceC2199l2 = interfaceC2199l;
                                        Object objM932A3 = c0450b2.m932A(c0458j2, i5, andIncrement2, this);
                                        if (objM932A3 == AbstractC0452d.f1043m) {
                                            mo850a(c0458j2, i5);
                                            break;
                                        }
                                        if (objM932A3 == AbstractC0452d.f1045o) {
                                            if (andIncrement2 < c0450b2.m947p()) {
                                                c0458j2.m1094a();
                                            }
                                            interfaceC2199l = interfaceC2199l2;
                                        } else {
                                            if (objM932A3 == AbstractC0452d.f1044n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            c0458j2.m1094a();
                                            this.f1016f = objM932A3;
                                            this.f1017g = null;
                                            bool = Boolean.TRUE;
                                            if (interfaceC2199l2 != null) {
                                                c0568p = new C0568p(interfaceC2199l2, objM932A3, interfaceC2047i);
                                            }
                                        }
                                    }
                                }
                            } else {
                                c0458j.m1094a();
                                this.f1016f = objM932A2;
                                this.f1017g = null;
                                bool = Boolean.TRUE;
                                if (interfaceC2199l != null) {
                                    c0568p = new C0568p(interfaceC2199l, objM932A2, interfaceC2047i);
                                }
                            }
                            c0349f.mo843f(bool, c0568p);
                        }
                        return c0349f.m858u();
                    } catch (Throwable th) {
                        th = th;
                        c0349f.m848B();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c0349f = c0349fM871c;
                }
            }
        }
    }
}
