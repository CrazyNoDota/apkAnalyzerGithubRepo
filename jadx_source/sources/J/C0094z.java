package J;

import I2.C0056l;
import I2.InterfaceC0064u;
import p2.C0638h;
import r2.C0676j;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: renamed from: J.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0094z extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f924j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O f925k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0094z(O o3, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f925k = o3;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        return new C0094z(this.f925k, interfaceC0670d);
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((C0094z) c((InterfaceC0064u) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f924j;
        C0638h c0638h = C0638h.f5170a;
        O o3 = this.f925k;
        if (i3 == 0) {
            T2.a.R(obj);
            this.f924j = 1;
            Object objU = ((C0056l) o3.f808n.f513g).U(this);
            if (objU != enumC0678a) {
                objU = c0638h;
            }
            if (objU == enumC0678a) {
                return enumC0678a;
            }
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    T2.a.R(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            T2.a.R(obj);
        }
        L2.d dVar = o3.f().f838c;
        L2.d dVarA = dVar instanceof M2.j ? M2.l.a((M2.j) dVar, null, 0, 2, 1) : new M2.h(dVar, C0676j.f5373f, 0, 2);
        C0093y c0093y = new C0093y(0, o3);
        this.f924j = 2;
        return dVarA.g(c0093y, this) == enumC0678a ? enumC0678a : c0638h;
    }
}
