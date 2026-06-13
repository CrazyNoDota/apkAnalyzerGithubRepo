package J;

import I2.InterfaceC0064u;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class H extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f776j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O f777k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(O o3, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f777k = o3;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        return new H(this.f777k, interfaceC0670d);
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((H) c((InterfaceC0064u) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f776j;
        O o3 = this.f777k;
        try {
            if (i3 == 0) {
                T2.a.R(obj);
                if (o3.f807m.l() instanceof P) {
                    return o3.f807m.l();
                }
                this.f776j = 1;
                if (o3.g(this) == enumC0678a) {
                    return enumC0678a;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    T2.a.R(obj);
                    return (Z) obj;
                }
                T2.a.R(obj);
            }
            this.f776j = 2;
            obj = O.d(o3, false, this);
            if (obj == enumC0678a) {
                return enumC0678a;
            }
            return (Z) obj;
        } catch (Throwable th) {
            return new S(th, -1);
        }
    }
}
