package J;

import I2.AbstractC0066w;
import I2.C0056l;
import I2.InterfaceC0064u;
import java.util.concurrent.atomic.AtomicInteger;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class J extends t2.f implements z2.p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f781j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f782k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ O f783l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t2.f f784m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public J(O o3, z2.p pVar, InterfaceC0670d interfaceC0670d) {
        super(2, interfaceC0670d);
        this.f783l = o3;
        this.f784m = (t2.f) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [t2.f, z2.p] */
    @Override // t2.b
    public final InterfaceC0670d c(Object obj, InterfaceC0670d interfaceC0670d) {
        J j3 = new J(this.f783l, this.f784m, interfaceC0670d);
        j3.f782k = obj;
        return j3;
    }

    @Override // z2.p
    public final Object i(Object obj, Object obj2) {
        return ((J) c((InterfaceC0064u) obj, (InterfaceC0670d) obj2)).l(C0638h.f5170a);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [t2.f, z2.p] */
    @Override // t2.b
    public final Object l(Object obj) throws Throwable {
        EnumC0678a enumC0678a = EnumC0678a.f5389f;
        int i3 = this.f781j;
        if (i3 == 0) {
            T2.a.R(obj);
            InterfaceC0064u interfaceC0064u = (InterfaceC0064u) this.f782k;
            C0056l c0056l = new C0056l(true);
            c0056l.H(null);
            O o3 = this.f783l;
            Q q3 = new Q(this.f784m, c0056l, o3.f807m.l(), interfaceC0064u.j());
            I1.C c3 = o3.f811q;
            Object objI = ((K2.b) c3.f514h).i(q3);
            if (objI instanceof K2.g) {
                K2.g gVar = objI instanceof K2.g ? (K2.g) objI : null;
                Throwable th = gVar != null ? gVar.f1007a : null;
                if (th == null) {
                    throw new K2.l("Channel was closed normally");
                }
                throw th;
            }
            if (objI instanceof K2.h) {
                throw new IllegalStateException("Check failed.");
            }
            if (((AtomicInteger) ((C.k) c3.f515i).f99g).getAndIncrement() == 0) {
                AbstractC0066w.g((InterfaceC0064u) c3.f512f, new U(c3, null));
            }
            this.f781j = 1;
            obj = c0056l.U(this);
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
