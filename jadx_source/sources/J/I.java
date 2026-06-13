package J;

import I2.InterfaceC0064u;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class I extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f778j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ t2.f f779k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0072c f780l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public I(z2.p pVar, C0072c c0072c, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f779k = (t2.f) pVar;
        this.f780l = c0072c;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [t2.f, z2.p] */
    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        return new I(this.f779k, this.f780l, interfaceC0670d);
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((I) c((InterfaceC0064u) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [t2.f, z2.p] */
    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f778j;
        if (i3 == 0) {
            T2.a.R(obj);
            Object obj2 = this.f780l.f842b;
            this.f778j = 1;
            obj = this.f779k.i(obj2, this);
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
