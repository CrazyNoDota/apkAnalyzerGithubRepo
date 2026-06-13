package M2;

import N2.AbstractC0095a;
import N2.w;
import r2.C0676j;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f1192a = new w("NULL");

    public static /* synthetic */ L2.d a(j jVar, J2.c cVar, int i3, int i4, int i5) {
        InterfaceC0675i interfaceC0675i = cVar;
        if ((i5 & 1) != 0) {
            interfaceC0675i = C0676j.f5373f;
        }
        if ((i5 & 2) != 0) {
            i3 = -3;
        }
        if ((i5 & 4) != 0) {
            i4 = 1;
        }
        return jVar.d(interfaceC0675i, i3, i4);
    }

    public static final Object b(InterfaceC0675i interfaceC0675i, Object obj, Object obj2, z2.p pVar, InterfaceC0670d interfaceC0670d) {
        Object objM = AbstractC0095a.m(interfaceC0675i, obj2);
        try {
            s sVar = new s(interfaceC0670d, interfaceC0675i);
            A2.t.a(2, pVar);
            Object objI = pVar.i(obj, sVar);
            AbstractC0095a.g(interfaceC0675i, objM);
            if (objI == EnumC0678a.f5389f) {
                A2.i.e(interfaceC0670d, "frame");
            }
            return objI;
        } catch (Throwable th) {
            AbstractC0095a.g(interfaceC0675i, objM);
            throw th;
        }
    }
}
