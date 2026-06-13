package J;

import p2.C0633c;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class C extends t2.f implements z2.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Throwable f748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ O f750l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(O o3, InterfaceC0670d interfaceC0670d) {
        super(1, interfaceC0670d);
        this.f750l = o3;
    }

    @Override // z2.l
    public final Object j(Object obj) {
        return new C(this.f750l, (InterfaceC0670d) obj).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        Throwable th;
        Z s3;
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f749k;
        O o3 = this.f750l;
        try {
        } catch (Throwable th2) {
            Y yF = o3.f();
            this.f748j = th2;
            this.f749k = 2;
            Integer numA = yF.a();
            if (numA == enumC0678a) {
                return enumC0678a;
            }
            th = th2;
            obj = numA;
        }
        if (i3 == 0) {
            T2.a.R(obj);
            this.f749k = 1;
            obj = O.e(o3, true, this);
            if (obj == enumC0678a) {
                return enumC0678a;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = this.f748j;
                T2.a.R(obj);
                s3 = new S(th, ((Number) obj).intValue());
                return new C0633c(s3, Boolean.TRUE);
            }
            T2.a.R(obj);
        }
        s3 = (Z) obj;
        return new C0633c(s3, Boolean.TRUE);
    }
}
