package J;

import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class N extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public A2.o f793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f795l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ A2.o f796m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ O f797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f798o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f799p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(A2.o oVar, O o3, Object obj, boolean z3, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f796m = oVar;
        this.f797n = o3;
        this.f798o = obj;
        this.f799p = z3;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        N n3 = new N(this.f796m, this.f797n, this.f798o, this.f799p, interfaceC0670d);
        n3.f795l = obj;
        return n3;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((N) c((L.j) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    @Override // t2.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            s2.a r0 = s2.EnumC0678a.f5389f
            int r1 = r8.f794k
            A2.o r2 = r8.f796m
            java.lang.Object r3 = r8.f798o
            J.O r4 = r8.f797n
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L28
            if (r1 == r6) goto L1e
            if (r1 != r5) goto L16
            T2.a.R(r9)
            goto L65
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            A2.o r1 = r8.f793j
            java.lang.Object r6 = r8.f795l
            L.j r6 = (L.j) r6
            T2.a.R(r9)
            goto L4f
        L28:
            T2.a.R(r9)
            java.lang.Object r9 = r8.f795l
            L.j r9 = (L.j) r9
            J.Y r1 = r4.f()
            r8.f795l = r9
            r8.f793j = r2
            r8.f794k = r6
            C.k r1 = r1.f837b
            java.lang.Object r1 = r1.f99g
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
            r8.f795l = r9
            r8.f793j = r9
            r8.f794k = r5
            java.lang.Object r9 = r6.b(r3, r8)
            if (r9 != r0) goto L65
            return r0
        L65:
            boolean r9 = r8.f799p
            if (r9 == 0) goto L7d
            C.k r9 = r4.f807m
            J.c r0 = new J.c
            if (r3 == 0) goto L74
            int r1 = r3.hashCode()
            goto L75
        L74:
            r1 = 0
        L75:
            int r2 = r2.f20f
            r0.<init>(r3, r1, r2)
            r9.D(r0)
        L7d:
            p2.h r9 = p2.C0638h.f5170a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: J.N.l(java.lang.Object):java.lang.Object");
    }
}
