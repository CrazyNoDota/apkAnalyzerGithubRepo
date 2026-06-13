package M2;

import I2.AbstractC0066w;
import I2.C;
import I2.InterfaceC0064u;
import p2.C0638h;
import r2.C0671e;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class d extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f1176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ L2.e f1177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f f1178m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(L2.e eVar, f fVar, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f1177l = eVar;
        this.f1178m = fVar;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        d dVar = new d(this.f1177l, this.f1178m, interfaceC0670d);
        dVar.f1176k = obj;
        return dVar;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((d) c((InterfaceC0064u) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f1175j;
        C0638h c0638h = C0638h.f5170a;
        if (i3 == 0) {
            T2.a.R(obj);
            InterfaceC0064u interfaceC0064u = (InterfaceC0064u) this.f1176k;
            f fVar = this.f1178m;
            int i4 = fVar.f1183g;
            if (i4 == -3) {
                i4 = -2;
            }
            z2.p eVar = new e(fVar, null);
            K2.b bVarA = K2.i.a(i4, fVar.f1184h, 4);
            InterfaceC0675i interfaceC0675iA = AbstractC0066w.a(interfaceC0064u.j(), fVar.f1182f, true);
            P2.d dVar = C.f656a;
            if (interfaceC0675iA != dVar && interfaceC0675iA.n(C0671e.f5372f) == null) {
                interfaceC0675iA = interfaceC0675iA.d(dVar);
            }
            K2.o oVar = new K2.o(interfaceC0675iA, bVarA);
            oVar.W(3, oVar, eVar);
            this.f1175j = 1;
            Object objB = L2.r.b(this.f1177l, oVar, true, this);
            if (objB != enumC0678a) {
                objB = c0638h;
            }
            if (objB == enumC0678a) {
                return enumC0678a;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            T2.a.R(obj);
        }
        return c0638h;
    }
}
