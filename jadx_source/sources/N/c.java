package N;

import java.util.concurrent.atomic.AtomicBoolean;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;
import z2.p;

/* JADX INFO: loaded from: classes.dex */
public final class c extends t2.f implements p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f1212k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ t2.f f1213l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(p pVar, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f1213l = (t2.f) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [t2.f, z2.p] */
    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        c cVar = new c(this.f1213l, interfaceC0670d);
        cVar.f1212k = obj;
        return cVar;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((c) c((b) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [t2.f, z2.p] */
    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f1211j;
        if (i3 == 0) {
            T2.a.R(obj);
            b bVar = (b) this.f1212k;
            this.f1211j = 1;
            obj = this.f1213l.i(bVar, this);
            if (obj == enumC0678a) {
                return enumC0678a;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            T2.a.R(obj);
        }
        b bVar2 = (b) obj;
        A2.i.c(bVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((AtomicBoolean) bVar2.f1210b.f99g).set(true);
        return bVar2;
    }
}
