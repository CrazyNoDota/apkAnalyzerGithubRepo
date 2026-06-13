package M2;

import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class e extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1179j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f1180k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f1181l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f1181l = fVar;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        e eVar = new e(this.f1181l, interfaceC0670d);
        eVar.f1180k = obj;
        return eVar;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((e) c((K2.p) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f1179j;
        if (i3 == 0) {
            T2.a.R(obj);
            K2.p pVar = (K2.p) this.f1180k;
            this.f1179j = 1;
            if (this.f1181l.a(pVar, this) == enumC0678a) {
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
