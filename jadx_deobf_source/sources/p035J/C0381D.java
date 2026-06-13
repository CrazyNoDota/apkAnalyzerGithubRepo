package p035J;

import p074T2.AbstractC0776a;
import p150p2.C1944c;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: J.D */
/* JADX INFO: loaded from: classes.dex */
public final class C0381D extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public Throwable f794j;

    /* JADX INFO: renamed from: k */
    public int f795k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ boolean f796l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0392O f797m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f798n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0381D(C0392O c0392o, int i3, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f797m = c0392o;
        this.f798n = i3;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0381D c0381d = new C0381D(this.f797m, this.f798n, interfaceC2042d);
        c0381d.f796l = ((Boolean) obj).booleanValue();
        return c0381d;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C0381D) mo885c(bool, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v0 */
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        Throwable th;
        int iIntValue;
        ?? r02;
        ?? r03;
        AbstractC0402Z abstractC0402Z;
        ?? r1;
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        ?? r12 = this.f795k;
        C0392O c0392o = this.f797m;
        try {
        } catch (Throwable th2) {
            if (r12 == 0) {
                ?? r5 = r12;
                th = th2;
                iIntValue = this.f798n;
                r02 = r5 == true ? 1 : 0;
                C0395S c0395s = new C0395S(th, iIntValue);
                r1 = r02;
                abstractC0402Z = c0395s;
                return new C1944c(abstractC0402Z, Boolean.valueOf((boolean) r1));
            }
            C0401Y c0401yM891f = c0392o.m891f();
            this.f794j = th2;
            this.f796l = r12;
            this.f795k = 2;
            Integer numM896a = c0401yM891f.m896a();
            if (numM896a == enumC2064a) {
                return enumC2064a;
            }
            r03 = r12;
            th = th2;
            obj = numM896a;
        }
        if (r12 == 0) {
            AbstractC0776a.m1422R(obj);
            boolean z3 = this.f796l;
            this.f796l = z3;
            this.f795k = 1;
            obj = C0392O.m890e(c0392o, z3, this);
            r12 = z3;
            if (obj == enumC2064a) {
                return enumC2064a;
            }
        } else {
            if (r12 != 1) {
                if (r12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z4 = this.f796l;
                th = this.f794j;
                AbstractC0776a.m1422R(obj);
                r03 = z4;
                iIntValue = ((Number) obj).intValue();
                r02 = r03;
                C0395S c0395s2 = new C0395S(th, iIntValue);
                r1 = r02;
                abstractC0402Z = c0395s2;
                return new C1944c(abstractC0402Z, Boolean.valueOf((boolean) r1));
            }
            boolean z5 = this.f796l;
            AbstractC0776a.m1422R(obj);
            r12 = z5;
        }
        abstractC0402Z = (AbstractC0402Z) obj;
        r1 = r12;
        return new C1944c(abstractC0402Z, Boolean.valueOf((boolean) r1));
    }
}
