package p035J;

import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.F */
/* JADX INFO: loaded from: classes.dex */
public final class C0383F extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public Object f808j;

    /* JADX INFO: renamed from: k */
    public int f809k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ boolean f810l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0392O f811m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f812n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0383F(C0392O c0392o, int i3, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f811m = c0392o;
        this.f812n = i3;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0383F c0383f = new C0383F(this.f811m, this.f812n, interfaceC2042d);
        c0383f.f810l = ((Boolean) obj).booleanValue();
        return c0383f;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C0383F) mo885c(bool, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo884l(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            s2.a r0 = p160s2.EnumC2064a.f5641f
            int r1 = r6.f809k
            J.O r2 = r6.f811m
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            java.lang.Object r0 = r6.f808j
            p074T2.AbstractC0776a.m1422R(r7)
            goto L45
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            boolean r1 = r6.f810l
            p074T2.AbstractC0776a.m1422R(r7)
            goto L32
        L22:
            p074T2.AbstractC0776a.m1422R(r7)
            boolean r1 = r6.f810l
            r6.f810l = r1
            r6.f809k = r4
            java.lang.Object r7 = r2.m893h(r6)
            if (r7 != r0) goto L32
            return r0
        L32:
            if (r1 == 0) goto L4c
            J.Y r1 = r2.m891f()
            r6.f808j = r7
            r6.f809k = r3
            java.lang.Integer r1 = r1.m896a()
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
            int r0 = r6.f812n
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
        throw new UnsupportedOperationException("Method not decompiled: p035J.C0383F.mo884l(java.lang.Object):java.lang.Object");
    }
}
