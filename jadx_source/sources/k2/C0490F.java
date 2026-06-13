package k2;

import I2.InterfaceC0064u;
import android.content.Context;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: renamed from: k2.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0490F extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f4557k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0495K f4558l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ double f4559m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0490F(String str, C0495K c0495k, double d3, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f4557k = str;
        this.f4558l = c0495k;
        this.f4559m = d3;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        return new C0490F(this.f4557k, this.f4558l, this.f4559m, interfaceC0670d);
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((C0490F) c((InterfaceC0064u) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f4556j;
        if (i3 == 0) {
            T2.a.R(obj);
            N.e eVar = new N.e(this.f4557k);
            Context context = this.f4558l.f4575f;
            if (context == null) {
                A2.i.g("context");
                throw null;
            }
            K1.c cVarA = AbstractC0496L.a(context);
            C0489E c0489e = new C0489E(eVar, this.f4559m, null);
            this.f4556j = 1;
            if (cVarA.o(new N.g(c0489e, null), this) == enumC0678a) {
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
