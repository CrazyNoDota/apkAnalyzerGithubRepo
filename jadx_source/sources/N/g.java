package N;

import java.util.LinkedHashMap;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;
import z2.p;

/* JADX INFO: loaded from: classes.dex */
public final class g extends t2.f implements p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f1218k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ t2.f f1219l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(p pVar, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f1219l = (t2.f) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [t2.f, z2.p] */
    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        g gVar = new g(this.f1219l, interfaceC0670d);
        gVar.f1218k = obj;
        return gVar;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((g) c((b) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [t2.f, z2.p] */
    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f1217j;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b bVar = (b) this.f1218k;
            T2.a.R(obj);
            return bVar;
        }
        T2.a.R(obj);
        b bVar2 = new b(new LinkedHashMap(((b) this.f1218k).a()), false);
        this.f1218k = bVar2;
        this.f1217j = 1;
        return this.f1219l.i(bVar2, this) == enumC0678a ? enumC0678a : bVar2;
    }
}
