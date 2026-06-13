package J;

import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: renamed from: J.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0090v extends t2.f implements z2.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f909j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ G f910k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0090v(G g3, InterfaceC0670d interfaceC0670d) {
        super(1, interfaceC0670d);
        this.f910k = g3;
    }

    @Override // z2.l
    public final Object j(Object obj) {
        return new C0090v(this.f910k, (InterfaceC0670d) obj).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f909j;
        if (i3 == 0) {
            T2.a.R(obj);
            this.f909j = 1;
            obj = this.f910k.j(this);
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
