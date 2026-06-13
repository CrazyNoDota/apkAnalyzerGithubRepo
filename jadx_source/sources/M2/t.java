package M2;

import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class t extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1205j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f1206k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ L2.e f1207l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(L2.e eVar, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f1207l = eVar;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        t tVar = new t(this.f1207l, interfaceC0670d);
        tVar.f1206k = obj;
        return tVar;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((t) c(obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f1205j;
        if (i3 == 0) {
            T2.a.R(obj);
            Object obj2 = this.f1206k;
            this.f1205j = 1;
            if (this.f1207l.b(obj2, this) == enumC0678a) {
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
