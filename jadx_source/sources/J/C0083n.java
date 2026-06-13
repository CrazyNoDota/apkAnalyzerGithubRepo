package J;

import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: renamed from: J.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0083n extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O f888k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0083n(O o3, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f888k = o3;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        return new C0083n(this.f888k, interfaceC0670d);
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((C0083n) c((L2.e) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f887j;
        if (i3 == 0) {
            T2.a.R(obj);
            this.f887j = 1;
            if (O.c(this.f888k, this) == enumC0678a) {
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
