package e0;

import I2.InterfaceC0064u;
import J.C0093y;
import L2.d;
import R1.m;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;
import t2.f;
import z2.p;

/* JADX INFO: renamed from: e0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0311a extends f implements p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3327j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d f3328k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ m f3329l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0311a(d dVar, m mVar, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f3328k = dVar;
        this.f3329l = mVar;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        return new C0311a(this.f3328k, this.f3329l, interfaceC0670d);
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((C0311a) c((InterfaceC0064u) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f3327j;
        if (i3 == 0) {
            T2.a.R(obj);
            C0093y c0093y = new C0093y(2, this.f3329l);
            this.f3327j = 1;
            if (this.f3328k.g(c0093y, this) == enumC0678a) {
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
