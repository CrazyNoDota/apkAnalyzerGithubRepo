package k2;

import I2.InterfaceC0064u;
import android.content.Context;
import java.util.List;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: renamed from: k2.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0510k extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4606j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0495K f4607k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ List f4608l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0510k(C0495K c0495k, List list, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f4607k = c0495k;
        this.f4608l = list;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        return new C0510k(this.f4607k, this.f4608l, interfaceC0670d);
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((C0510k) c((InterfaceC0064u) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f4606j;
        if (i3 == 0) {
            T2.a.R(obj);
            Context context = this.f4607k.f4575f;
            if (context == null) {
                A2.i.g("context");
                throw null;
            }
            K1.c cVarA = AbstractC0496L.a(context);
            C0509j c0509j = new C0509j(this.f4608l, null);
            this.f4606j = 1;
            obj = cVarA.o(new N.g(c0509j, null), this);
            if (obj == enumC0678a) {
                return enumC0678a;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            T2.a.R(obj);
        }
        return obj;
    }
}
