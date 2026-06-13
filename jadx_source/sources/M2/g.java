package M2;

import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class g extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1185j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f1186k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h f1187l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f1187l = hVar;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        g gVar = new g(this.f1187l, interfaceC0670d);
        gVar.f1186k = obj;
        return gVar;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((g) c((L2.e) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f1185j;
        C0638h c0638h = C0638h.f5170a;
        if (i3 == 0) {
            T2.a.R(obj);
            L2.e eVar = (L2.e) this.f1186k;
            this.f1185j = 1;
            Object objG = this.f1187l.f1188i.g(eVar, this);
            if (objG != enumC0678a) {
                objG = c0638h;
            }
            if (objG == enumC0678a) {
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
