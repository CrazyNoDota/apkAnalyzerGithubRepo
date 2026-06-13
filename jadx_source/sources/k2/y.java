package k2;

import I2.InterfaceC0064u;
import J.InterfaceC0077h;
import android.content.Context;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class y extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public A2.q f4659j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4660k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f4661l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0495K f4662m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ A2.q f4663n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(String str, C0495K c0495k, A2.q qVar, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f4661l = str;
        this.f4662m = c0495k;
        this.f4663n = qVar;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        return new y(this.f4661l, this.f4662m, this.f4663n, interfaceC0670d);
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((y) c((InterfaceC0064u) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        A2.q qVar;
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f4660k;
        if (i3 == 0) {
            T2.a.R(obj);
            N.e eVar = new N.e(this.f4661l);
            Context context = this.f4662m.f4575f;
            if (context == null) {
                A2.i.g("context");
                throw null;
            }
            C0515p c0515p = new C0515p(((InterfaceC0077h) AbstractC0496L.a(context).f970g).getData(), eVar, 2);
            A2.q qVar2 = this.f4663n;
            this.f4659j = qVar2;
            this.f4660k = 1;
            Object objC = L2.r.c(c0515p, this);
            if (objC == enumC0678a) {
                return enumC0678a;
            }
            qVar = qVar2;
            obj = objC;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qVar = this.f4659j;
            T2.a.R(obj);
        }
        qVar.f22f = obj;
        return C0638h.f5170a;
    }
}
