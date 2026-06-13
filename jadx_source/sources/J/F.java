package J;

import p2.C0638h;
import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public final class F extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ boolean f767l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ O f768m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f769n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(O o3, int i3, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f768m = o3;
        this.f769n = i3;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        F f2 = new F(this.f768m, this.f769n, interfaceC0670d);
        f2.f767l = ((Boolean) obj).booleanValue();
        return f2;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((F) c(bool, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    @Override // t2.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            s2.a r0 = s2.EnumC0678a.f5389f
            int r1 = r6.f766k
            J.O r2 = r6.f768m
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            java.lang.Object r0 = r6.f765j
            T2.a.R(r7)
            goto L45
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            boolean r1 = r6.f767l
            T2.a.R(r7)
            goto L32
        L22:
            T2.a.R(r7)
            boolean r1 = r6.f767l
            r6.f767l = r1
            r6.f766k = r4
            java.lang.Object r7 = r2.h(r6)
            if (r7 != r0) goto L32
            return r0
        L32:
            if (r1 == 0) goto L4c
            J.Y r1 = r2.f()
            r6.f765j = r7
            r6.f766k = r3
            java.lang.Integer r1 = r1.a()
            if (r1 != r0) goto L43
            return r0
        L43:
            r0 = r7
            r7 = r1
        L45:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            goto L51
        L4c:
            int r0 = r6.f769n
            r5 = r0
            r0 = r7
            r7 = r5
        L51:
            J.c r1 = new J.c
            if (r0 == 0) goto L5a
            int r2 = r0.hashCode()
            goto L5b
        L5a:
            r2 = 0
        L5b:
            r1.<init>(r0, r2, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: J.F.l(java.lang.Object):java.lang.Object");
    }
}
