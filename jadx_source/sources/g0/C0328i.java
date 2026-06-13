package g0;

import android.app.Activity;
import h0.InterfaceC0342a;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;
import z2.p;

/* JADX INFO: renamed from: g0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0328i extends t2.f implements p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3458j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f3459k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0321b f3460l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Activity f3461m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0328i(C0321b c0321b, Activity activity, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f3460l = c0321b;
        this.f3461m = activity;
    }

    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        C0328i c0328i = new C0328i(this.f3460l, this.f3461m, interfaceC0670d);
        c0328i.f3459k = obj;
        return c0328i;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((C0328i) c((K2.p) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f3458j;
        if (i3 == 0) {
            T2.a.R(obj);
            K2.p pVar = (K2.p) this.f3459k;
            R1.m mVar = new R1.m(1, pVar);
            C0321b c0321b = this.f3460l;
            ((InterfaceC0342a) c0321b.f3444g).b(this.f3461m, new R.d(), mVar);
            M.b bVar = new M.b(c0321b, 1, mVar);
            this.f3458j = 1;
            if (K2.i.b(pVar, bVar, this) == enumC0678a) {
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
