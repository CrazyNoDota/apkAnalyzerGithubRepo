package M2;

import I2.C0063t;
import I2.Q;
import I2.a0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p2.AbstractC0635e;
import p2.C0638h;
import q2.AbstractC0645d;
import r2.C0676j;
import r2.InterfaceC0670d;
import r2.InterfaceC0675i;
import s2.EnumC0678a;

/* JADX INFO: loaded from: classes.dex */
public final class n extends t2.b implements L2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final L2.e f1194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC0675i f1195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InterfaceC0675i f1197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public InterfaceC0670d f1198m;

    public n(L2.e eVar, InterfaceC0675i interfaceC0675i) {
        super(k.f1191f, C0676j.f5373f);
        this.f1194i = eVar;
        this.f1195j = interfaceC0675i;
        this.f1196k = ((Number) interfaceC0675i.e(0, m.f1193g)).intValue();
    }

    @Override // L2.e
    public final Object b(Object obj, InterfaceC0670d interfaceC0670d) {
        try {
            Object objP = p(interfaceC0670d, obj);
            return objP == EnumC0678a.f5389f ? objP : C0638h.f5170a;
        } catch (Throwable th) {
            this.f1197l = new i(th, interfaceC0670d.h());
            throw th;
        }
    }

    @Override // t2.b
    public final StackTraceElement e() {
        return null;
    }

    @Override // t2.b, t2.c
    public final t2.c g() {
        InterfaceC0670d interfaceC0670d = this.f1198m;
        if (interfaceC0670d instanceof t2.c) {
            return (t2.c) interfaceC0670d;
        }
        return null;
    }

    @Override // t2.b, r2.InterfaceC0670d
    public final InterfaceC0675i h() {
        InterfaceC0675i interfaceC0675i = this.f1197l;
        return interfaceC0675i == null ? C0676j.f5373f : interfaceC0675i;
    }

    @Override // t2.b
    public final Object l(Object obj) {
        Throwable thA = AbstractC0635e.a(obj);
        if (thA != null) {
            this.f1197l = new i(thA, h());
        }
        InterfaceC0670d interfaceC0670d = this.f1198m;
        if (interfaceC0670d != null) {
            interfaceC0670d.m(obj);
        }
        return EnumC0678a.f5389f;
    }

    public final Object p(InterfaceC0670d interfaceC0670d, Object obj) {
        Comparable comparable;
        String strSubstring;
        InterfaceC0675i interfaceC0675iH = interfaceC0670d.h();
        Q q3 = (Q) interfaceC0675iH.n(C0063t.f725g);
        if (q3 != null && !q3.b()) {
            throw ((a0) q3).A();
        }
        InterfaceC0675i interfaceC0675i = this.f1197l;
        if (interfaceC0675i != interfaceC0675iH) {
            int i3 = 0;
            if (interfaceC0675i instanceof i) {
                String str = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((i) interfaceC0675i).f1189f + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                A2.i.e(str, "<this>");
                List listAsList = Arrays.asList("\r\n", "\n", "\r");
                A2.i.d(listAsList, "asList(...)");
                List listN = G2.c.N(new G2.g(new H2.c(str, 0, 0, new H2.j(listAsList, false)), new H2.k(0, str)));
                ArrayList<String> arrayList = new ArrayList();
                for (Object obj2 : listN) {
                    if (!H2.l.h0((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str2 : arrayList) {
                    int length = str2.length();
                    int length2 = 0;
                    while (true) {
                        if (length2 >= length) {
                            length2 = -1;
                            break;
                        }
                        char cCharAt = str2.charAt(length2);
                        if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                            break;
                        }
                        length2++;
                    }
                    if (length2 == -1) {
                        length2 = str2.length();
                    }
                    arrayList2.add(Integer.valueOf(length2));
                }
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    comparable = (Comparable) it.next();
                    while (it.hasNext()) {
                        Comparable comparable2 = (Comparable) it.next();
                        if (comparable.compareTo(comparable2) > 0) {
                            comparable = comparable2;
                        }
                    }
                } else {
                    comparable = null;
                }
                Integer num = (Integer) comparable;
                int iIntValue = num != null ? num.intValue() : 0;
                int length3 = str.length();
                listN.size();
                int size = listN.size() - 1;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listN) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        throw new ArithmeticException("Index overflow has happened.");
                    }
                    String str3 = (String) obj3;
                    if ((i3 == 0 || i3 == size) && H2.l.h0(str3)) {
                        strSubstring = null;
                    } else {
                        A2.i.e(str3, "<this>");
                        if (iIntValue < 0) {
                            throw new IllegalArgumentException(A2.h.i(iIntValue, "Requested character count ", " is less than zero.").toString());
                        }
                        int length4 = str3.length();
                        if (iIntValue <= length4) {
                            length4 = iIntValue;
                        }
                        strSubstring = str3.substring(length4);
                        A2.i.d(strSubstring, "substring(...)");
                    }
                    if (strSubstring != null) {
                        arrayList3.add(strSubstring);
                    }
                    i3 = i4;
                }
                StringBuilder sb = new StringBuilder(length3);
                AbstractC0645d.P(arrayList3, sb, "\n", "", "", -1, "...", null);
                String string = sb.toString();
                A2.i.d(string, "toString(...)");
                throw new IllegalStateException(string.toString());
            }
            if (((Number) interfaceC0675iH.e(0, new q(this))).intValue() != this.f1196k) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f1195j + ",\n\t\tbut emission happened in " + interfaceC0675iH + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f1197l = interfaceC0675iH;
        }
        this.f1198m = interfaceC0670d;
        o oVar = p.f1200a;
        L2.e eVar = this.f1194i;
        A2.i.c(eVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        oVar.getClass();
        Object objB = eVar.b(obj, this);
        if (!A2.i.a(objB, EnumC0678a.f5389f)) {
            this.f1198m = null;
        }
        return objB;
    }
}
