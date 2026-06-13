package J;

import java.util.List;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: renamed from: J.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0073d extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f846j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f847k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ List f848l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0073d(List list, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f848l = list;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        C0073d c0073d = new C0073d(this.f848l, interfaceC0670d);
        c0073d.f847k = obj;
        return c0073d;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((C0073d) c((C0080k) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f846j;
        if (i3 == 0) {
            T2.a.R(obj);
            C0080k c0080k = (C0080k) this.f847k;
            this.f846j = 1;
            if (T2.a.a(this.f848l, c0080k, this) == enumC0678a) {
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
