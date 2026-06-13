package p048M2;

import p034I2.AbstractC0316C;
import p034I2.AbstractC0374w;
import p034I2.InterfaceC0372u;
import p041K2.AbstractC0457i;
import p041K2.C0450b;
import p041K2.C0463o;
import p044L2.AbstractC0497r;
import p044L2.InterfaceC0484e;
import p059P2.C0609d;
import p074T2.AbstractC0776a;
import p150p2.C1949h;
import p157r2.C2043e;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: M2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0521d extends AbstractC2085f implements InterfaceC2203p {

    /* JADX INFO: renamed from: j */
    public int f1225j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f1226k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC0484e f1227l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ AbstractC0523f f1228m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0521d(InterfaceC0484e interfaceC0484e, AbstractC0523f abstractC0523f, InterfaceC2042d interfaceC2042d) {
        super(2, interfaceC2042d);
        this.f1227l = interfaceC0484e;
        this.f1228m = abstractC0523f;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: c */
    public final InterfaceC2042d mo885c(Object obj, InterfaceC2042d interfaceC2042d) {
        C0521d c0521d = new C0521d(this.f1227l, this.f1228m, interfaceC2042d);
        c0521d.f1226k = obj;
        return c0521d;
    }

    @Override // p184z2.InterfaceC2203p
    /* JADX INFO: renamed from: i */
    public final Object mo664i(Object obj, Object obj2) {
        return ((C0521d) mo885c((InterfaceC0372u) obj, (InterfaceC2042d) obj2)).mo884l(C1949h.f5410a);
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) throws Throwable {
        EnumC2064a enumC2064a = EnumC2064a.f5641f;
        int i3 = this.f1225j;
        C1949h c1949h = C1949h.f5410a;
        if (i3 == 0) {
            AbstractC0776a.m1422R(obj);
            InterfaceC0372u interfaceC0372u = (InterfaceC0372u) this.f1226k;
            AbstractC0523f abstractC0523f = this.f1228m;
            int i4 = abstractC0523f.f1233g;
            if (i4 == -3) {
                i4 = -2;
            }
            InterfaceC2203p c0522e = new C0522e(abstractC0523f, null);
            C0450b c0450bM957a = AbstractC0457i.m957a(i4, abstractC0523f.f1234h, 4);
            InterfaceC2047i interfaceC2047iM869a = AbstractC0374w.m869a(interfaceC0372u.mo810j(), abstractC0523f.f1232f, true);
            C0609d c0609d = AbstractC0316C.f696a;
            if (interfaceC2047iM869a != c0609d && interfaceC2047iM869a.mo832n(C2043e.f5624f) == null) {
                interfaceC2047iM869a = interfaceC2047iM869a.mo830d(c0609d);
            }
            C0463o c0463o = new C0463o(interfaceC2047iM869a, c0450bM957a);
            c0463o.m808W(3, c0463o, c0522e);
            this.f1225j = 1;
            Object objM977b = AbstractC0497r.m977b(this.f1227l, c0463o, true, this);
            if (objM977b != enumC2064a) {
                objM977b = c1949h;
            }
            if (objM977b == enumC2064a) {
                return enumC2064a;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0776a.m1422R(obj);
        }
        return c1949h;
    }
}
