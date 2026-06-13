package p048M2;

import p003A2.AbstractC0011i;
import p003A2.AbstractC0022t;
import p038J2.C0440c;
import p044L2.InterfaceC0483d;
import p052N2.AbstractC0553a;
import p052N2.C0575w;
import p157r2.C2048j;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p160s2.EnumC2064a;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: M2.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0529l {

    /* JADX INFO: renamed from: a */
    public static final C0575w f1242a = new C0575w("NULL");

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC0483d m1066a(InterfaceC0527j interfaceC0527j, C0440c c0440c, int i3, int i4, int i5) {
        InterfaceC2047i interfaceC2047i = c0440c;
        if ((i5 & 1) != 0) {
            interfaceC2047i = C2048j.f5625f;
        }
        if ((i5 & 2) != 0) {
            i3 = -3;
        }
        if ((i5 & 4) != 0) {
            i4 = 1;
        }
        return interfaceC0527j.mo975d(interfaceC2047i, i3, i4);
    }

    /* JADX INFO: renamed from: b */
    public static final Object m1067b(InterfaceC2047i interfaceC2047i, Object obj, Object obj2, InterfaceC2203p interfaceC2203p, InterfaceC2042d interfaceC2042d) {
        Object objM1092m = AbstractC0553a.m1092m(interfaceC2047i, obj2);
        try {
            C0536s c0536s = new C0536s(interfaceC2042d, interfaceC2047i);
            AbstractC0022t.m35a(2, interfaceC2203p);
            Object objMo664i = interfaceC2203p.mo664i(obj, c0536s);
            AbstractC0553a.m1086g(interfaceC2047i, objM1092m);
            if (objMo664i == EnumC2064a.f5641f) {
                AbstractC0011i.m26e(interfaceC2042d, "frame");
            }
            return objMo664i;
        } catch (Throwable th) {
            AbstractC0553a.m1086g(interfaceC2047i, objM1092m);
            throw th;
        }
    }
}
