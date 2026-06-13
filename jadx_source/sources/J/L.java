package J;

import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class L extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f787k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ O f788l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(O o3, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f788l = o3;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        L l3 = new L(this.f788l, interfaceC0670d);
        l3.f787k = obj;
        return l3;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((L) c((Q) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f786j;
        if (i3 == 0) {
            T2.a.R(obj);
            Q q3 = (Q) this.f787k;
            this.f786j = 1;
            if (O.b(this.f788l, q3, this) == enumC0678a) {
                return enumC0678a;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            T2.a.R(obj);
        }
        return C0638h.f5170a;
    }
}
