package k2;

import I2.InterfaceC0064u;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: renamed from: k2.J, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0494J extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0495K f4572k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f4573l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f4574m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0494J(C0495K c0495k, String str, String str2, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f4572k = c0495k;
        this.f4573l = str;
        this.f4574m = str2;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        return new C0494J(this.f4572k, this.f4573l, this.f4574m, interfaceC0670d);
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((C0494J) c((InterfaceC0064u) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f4571j;
        if (i3 == 0) {
            T2.a.R(obj);
            this.f4571j = 1;
            if (C0495K.r(this.f4572k, this.f4573l, this.f4574m, this) == enumC0678a) {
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
