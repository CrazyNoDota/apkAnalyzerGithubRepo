package J;

import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: renamed from: J.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0086q extends t2.f implements z2.q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f892j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f893k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f894l;

    public /* synthetic */ C0086q(int i3, InterfaceC0670d interfaceC0670d) {
        super(i3, interfaceC0670d);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        switch (this.f892j) {
            case 0:
                EnumC0678a enumC0678a = EnumC0678a.f5389f;
                int i3 = this.f893k;
                if (i3 == 0) {
                    T2.a.R(obj);
                    this.f893k = 1;
                    if (O.a((O) this.f894l, this) == enumC0678a) {
                        return enumC0678a;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    T2.a.R(obj);
                }
                return C0638h.f5170a;
            default:
                EnumC0678a enumC0678a2 = EnumC0678a.f5389f;
                int i4 = this.f893k;
                if (i4 == 0) {
                    T2.a.R(obj);
                    L.b bVar = (L.b) this.f894l;
                    this.f893k = 1;
                    bVar.getClass();
                    obj = L.b.a(bVar, this);
                    if (obj == enumC0678a2) {
                        return enumC0678a2;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    T2.a.R(obj);
                }
                return obj;
        }
    }

    public final Object p(Object obj, Object obj2, t2.b bVar) {
        switch (this.f892j) {
            case 0:
                return new C0086q((O) this.f894l, bVar).l(C0638h.f5170a);
            default:
                ((Boolean) obj2).getClass();
                C0086q c0086q = new C0086q(3, bVar);
                c0086q.f894l = (L.b) obj;
                return c0086q.l(C0638h.f5170a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0086q(O o3, InterfaceC0670d interfaceC0670d) {
        super(3, interfaceC0670d);
        this.f894l = o3;
    }
}
