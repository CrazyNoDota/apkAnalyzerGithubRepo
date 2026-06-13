package p049N;

import java.util.concurrent.atomic.AtomicBoolean;
import p003A2.AbstractC0011i;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: N.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0540c extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f1261j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f1262k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AbstractC2085f f1263l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0540c(InterfaceC2203p interfaceC2203p, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f1263l = (AbstractC2085f) interfaceC2203p;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [t2.f, z2.p] */
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0540c c0540c = new C0540c(this.f1263l, interfaceC2042d);
        c0540c.f1262k = obj;
        return c0540c;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0540c) mo885c((C0539b) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [t2.f, z2.p] */
    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f1261j;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            C0539b c0539b = (C0539b) this.f1262k;
            this.f1261j = 1;
            obj = this.f1263l.mo664i(c0539b, this);
            if (obj == enumC2064a) {
                return enumC2064a;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0776a.m1422R(obj);
        }
        C0539b c0539b2 = (C0539b) obj;
        AbstractC0011i.m24c(c0539b2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((AtomicBoolean) c0539b2.f1260b.f107g).set(true);
        return c0539b2;
    }
}
