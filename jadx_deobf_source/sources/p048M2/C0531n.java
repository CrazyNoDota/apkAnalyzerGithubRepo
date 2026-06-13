package p048M2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p026G2.AbstractC0238c;
import p026G2.C0242g;
import p030H2.AbstractC0261l;
import p030H2.C0252c;
import p030H2.C0259j;
import p030H2.C0260k;
import p034I2.C0340a0;
import p034I2.C0371t;
import p034I2.InterfaceC0330Q;
import p044L2.InterfaceC0484e;
import p150p2.AbstractC1946e;
import p150p2.C1949h;
import p154q2.AbstractC1988d;
import p157r2.C2048j;
import p157r2.InterfaceC2042d;
import p157r2.InterfaceC2047i;
import p160s2.EnumC2064a;
import p164t2.AbstractC2081b;
import p164t2.InterfaceC2082c;

/* JADX INFO: renamed from: M2.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0531n extends AbstractC2081b implements InterfaceC0484e {

    /* JADX INFO: renamed from: i */
    public final InterfaceC0484e f1244i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2047i f1245j;

    /* JADX INFO: renamed from: k */
    public final int f1246k;

    /* JADX INFO: renamed from: l */
    public InterfaceC2047i f1247l;

    /* JADX INFO: renamed from: m */
    public InterfaceC2042d f1248m;

    public C0531n(InterfaceC0484e interfaceC0484e, InterfaceC2047i interfaceC2047i) {
        super(C0528k.f1241f, C2048j.f5625f);
        this.f1244i = interfaceC0484e;
        this.f1245j = interfaceC2047i;
        this.f1246k = ((Number) interfaceC2047i.mo831e(0, C0530m.f1243g)).intValue();
    }

    @Override // p044L2.InterfaceC0484e
    /* JADX INFO: renamed from: b */
    public final Object mo903b(Object obj, InterfaceC2042d interfaceC2042d) {
        try {
            Object objM1069p = m1069p(interfaceC2042d, obj);
            return objM1069p == EnumC2064a.f5641f ? objM1069p : C1949h.f5410a;
        } catch (Throwable th) {
            this.f1247l = new C0526i(th, interfaceC2042d.mo809h());
            throw th;
        }
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: e */
    public final StackTraceElement mo1068e() {
        return null;
    }

    @Override // p164t2.AbstractC2081b, p164t2.InterfaceC2082c
    /* JADX INFO: renamed from: g */
    public final InterfaceC2082c mo851g() {
        InterfaceC2042d interfaceC2042d = this.f1248m;
        if (interfaceC2042d instanceof InterfaceC2082c) {
            return (InterfaceC2082c) interfaceC2042d;
        }
        return null;
    }

    @Override // p164t2.AbstractC2081b, p157r2.InterfaceC2042d
    /* JADX INFO: renamed from: h */
    public final InterfaceC2047i mo809h() {
        InterfaceC2047i interfaceC2047i = this.f1247l;
        return interfaceC2047i == null ? C2048j.f5625f : interfaceC2047i;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        Throwable thM3807a = AbstractC1946e.m3807a(obj);
        if (thM3807a != null) {
            this.f1247l = new C0526i(thM3807a, mo809h());
        }
        InterfaceC2042d interfaceC2042d = this.f1248m;
        if (interfaceC2042d != null) {
            interfaceC2042d.mo811m(obj);
        }
        return EnumC2064a.f5641f;
    }

    /* JADX INFO: renamed from: p */
    public final Object m1069p(InterfaceC2042d interfaceC2042d, Object obj) {
        Comparable comparable;
        String strSubstring;
        InterfaceC2047i interfaceC2047iMo809h = interfaceC2042d.mo809h();
        InterfaceC0330Q interfaceC0330Q = (InterfaceC0330Q) interfaceC2047iMo809h.mo832n(C0371t.f767g);
        if (interfaceC0330Q != null && !interfaceC0330Q.mo791b()) {
            throw ((C0340a0) interfaceC0330Q).m815A();
        }
        InterfaceC2047i interfaceC2047i = this.f1247l;
        if (interfaceC2047i != interfaceC2047iMo809h) {
            int i3 = 0;
            if (interfaceC2047i instanceof C0526i) {
                String str = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((C0526i) interfaceC2047i).f1239f + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                AbstractC0011i.m26e(str, "<this>");
                List listAsList = Arrays.asList("\r\n", "\n", "\r");
                AbstractC0011i.m25d(listAsList, "asList(...)");
                List listM658N = AbstractC0238c.m658N(new C0242g(new C0252c(str, 0, 0, new C0259j(listAsList, false)), new C0260k(0, str)));
                ArrayList<String> arrayList = new ArrayList();
                for (Object obj2 : listM658N) {
                    if (!AbstractC0261l.m669h0((String) obj2)) {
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
                listM658N.size();
                int size = listM658N.size() - 1;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listM658N) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        throw new ArithmeticException("Index overflow has happened.");
                    }
                    String str3 = (String) obj3;
                    if ((i3 == 0 || i3 == size) && AbstractC0261l.m669h0(str3)) {
                        strSubstring = null;
                    } else {
                        AbstractC0011i.m26e(str3, "<this>");
                        if (iIntValue < 0) {
                            throw new IllegalArgumentException(AbstractC0010h.m14i(iIntValue, "Requested character count ", " is less than zero.").toString());
                        }
                        int length4 = str3.length();
                        if (iIntValue <= length4) {
                            length4 = iIntValue;
                        }
                        strSubstring = str3.substring(length4);
                        AbstractC0011i.m25d(strSubstring, "substring(...)");
                    }
                    if (strSubstring != null) {
                        arrayList3.add(strSubstring);
                    }
                    i3 = i4;
                }
                StringBuilder sb = new StringBuilder(length3);
                AbstractC1988d.m3817P(arrayList3, sb, "\n", "", "", -1, "...", null);
                String string = sb.toString();
                AbstractC0011i.m25d(string, "toString(...)");
                throw new IllegalStateException(string.toString());
            }
            if (((Number) interfaceC2047iMo809h.mo831e(0, new C0534q(this))).intValue() != this.f1246k) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f1245j + ",\n\t\tbut emission happened in " + interfaceC2047iMo809h + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f1247l = interfaceC2047iMo809h;
        }
        this.f1248m = interfaceC2042d;
        C0532o c0532o = AbstractC0533p.f1250a;
        InterfaceC0484e interfaceC0484e = this.f1244i;
        AbstractC0011i.m24c(interfaceC0484e, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        c0532o.getClass();
        Object objMo903b = interfaceC0484e.mo903b(obj, this);
        if (!AbstractC0011i.m22a(objMo903b, EnumC2064a.f5641f)) {
            this.f1248m = null;
        }
        return objMo903b;
    }
}
