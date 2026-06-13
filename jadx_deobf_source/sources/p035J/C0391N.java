package p035J;

import p003A2.C0017o;
import p042L.C0477j;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.N */
/* JADX INFO: loaded from: classes.dex */
public final class C0391N extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public C0017o f836j;

    /* JADX INFO: renamed from: k */
    public int f837k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f838l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0017o f839m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0392O f840n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f841o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f842p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0391N(C0017o c0017o, C0392O c0392o, Object obj, boolean z3, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f839m = c0017o;
        this.f840n = c0392o;
        this.f841o = obj;
        this.f842p = z3;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0391N c0391n = new C0391N(this.f839m, this.f840n, this.f841o, this.f842p, interfaceC2042d);
        c0391n.f838l = obj;
        return c0391n;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0391N) mo885c((C0477j) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo884l(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            s2.a r0 = p160s2.EnumC2064a.f5641f
            int r1 = r8.f837k
            A2.o r2 = r8.f839m
            java.lang.Object r3 = r8.f841o
            J.O r4 = r8.f840n
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L28
            if (r1 == r6) goto L1e
            if (r1 != r5) goto L16
            p074T2.AbstractC0776a.m1422R(r9)
            goto L65
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            A2.o r1 = r8.f836j
            java.lang.Object r6 = r8.f838l
            L.j r6 = (p042L.C0477j) r6
            p074T2.AbstractC0776a.m1422R(r9)
            goto L4f
        L28:
            p074T2.AbstractC0776a.m1422R(r9)
            java.lang.Object r9 = r8.f838l
            L.j r9 = (p042L.C0477j) r9
            J.Y r1 = r4.m891f()
            r8.f838l = r9
            r8.f836j = r2
            r8.f837k = r6
            C.k r1 = r1.f880b
            java.lang.Object r1 = r1.f107g
            java.util.concurrent.atomic.AtomicInteger r1 = (java.util.concurrent.atomic.AtomicInteger) r1
            int r1 = r1.incrementAndGet()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r1)
            if (r6 != r0) goto L4b
            return r0
        L4b:
            r1 = r2
            r7 = r6
            r6 = r9
            r9 = r7
        L4f:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r1.f20f = r9
            r9 = 0
            r8.f838l = r9
            r8.f836j = r9
            r8.f837k = r5
            java.lang.Object r9 = r6.m971b(r3, r8)
            if (r9 != r0) goto L65
            return r0
        L65:
            boolean r9 = r8.f842p
            if (r9 == 0) goto L7d
            C.k r9 = r4.f850m
            J.c r0 = new J.c
            if (r3 == 0) goto L74
            int r1 = r3.hashCode()
            goto L75
        L74:
            r1 = 0
        L75:
            int r2 = r2.f20f
            r0.<init>(r3, r1, r2)
            r9.m380D(r0)
        L7d:
            p2.h r9 = p150p2.C1949h.f5410a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p035J.C0391N.mo884l(java.lang.Object):java.lang.Object");
    }
}
