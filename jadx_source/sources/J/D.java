package J;

import p2.C0633c;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class D extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Throwable f751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ boolean f753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ O f754m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f755n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(O o3, int i3, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f754m = o3;
        this.f755n = i3;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        D d3 = new D(this.f754m, this.f755n, interfaceC0670d);
        d3.f753l = ((Boolean) obj).booleanValue();
        return d3;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((D) c(bool, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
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
    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        Throwable th;
        int iIntValue;
        ?? r02;
        ?? r03;
        Z z3;
        ?? r1;
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        ?? r12 = this.f752k;
        O o3 = this.f754m;
        try {
        } catch (Throwable th2) {
            if (r12 == 0) {
                ?? r5 = r12;
                th = th2;
                iIntValue = this.f755n;
                r02 = r5 == true ? 1 : 0;
                S s3 = new S(th, iIntValue);
                r1 = r02;
                z3 = s3;
                return new C0633c(z3, Boolean.valueOf((boolean) r1));
            }
            Y yF = o3.f();
            this.f751j = th2;
            this.f753l = r12;
            this.f752k = 2;
            Integer numA = yF.a();
            if (numA == enumC0678a) {
                return enumC0678a;
            }
            r03 = r12;
            th = th2;
            obj = numA;
        }
        if (r12 == 0) {
            T2.a.R(obj);
            boolean z4 = this.f753l;
            this.f753l = z4;
            this.f752k = 1;
            obj = O.e(o3, z4, this);
            r12 = z4;
            if (obj == enumC0678a) {
                return enumC0678a;
            }
        } else {
            if (r12 != 1) {
                if (r12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z5 = this.f753l;
                th = this.f751j;
                T2.a.R(obj);
                r03 = z5;
                iIntValue = ((Number) obj).intValue();
                r02 = r03;
                S s32 = new S(th, iIntValue);
                r1 = r02;
                z3 = s32;
                return new C0633c(z3, Boolean.valueOf((boolean) r1));
            }
            boolean z6 = this.f753l;
            T2.a.R(obj);
            r12 = z6;
        }
        z3 = (Z) obj;
        r1 = r12;
        return new C0633c(z3, Boolean.valueOf((boolean) r1));
    }
}
