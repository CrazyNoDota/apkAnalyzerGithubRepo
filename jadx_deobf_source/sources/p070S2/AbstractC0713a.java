package p070S2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import p003A2.AbstractC0010h;
import p003A2.AbstractC0011i;
import p003A2.C0016n;
import p003A2.C0018p;
import p024G0.C0214f;
import p030H2.AbstractC0261l;
import p046M0.AbstractC0511a;
import p067R2.C0680a;
import p067R2.C0691l;
import p067R2.C0695p;
import p067R2.C0698s;
import p150p2.C1944c;
import p154q2.AbstractC1988d;
import p154q2.AbstractC1999o;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: S2.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0713a {

    /* JADX INFO: renamed from: a */
    public static final char[] f1735a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    public static final LinkedHashMap m1333a(ArrayList arrayList) {
        List<C0716d> listAsList;
        String str = C0691l.f1661g;
        C0691l c0691lM613k = C0214f.m613k("/", false);
        C1944c[] c1944cArr = {new C1944c(c0691lM613k, new C0716d(c0691lM613k))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1999o.m3825d0(1));
        C1944c c1944c = c1944cArr[0];
        linkedHashMap.put(c1944c.f5403f, c1944c.f5404g);
        C0717e c0717e = new C0717e(0);
        if (arrayList.size() <= 1) {
            listAsList = AbstractC1988d.m3820S(arrayList);
        } else {
            Object[] array = arrayList.toArray(new Object[0]);
            AbstractC0011i.m26e(array, "<this>");
            if (array.length > 1) {
                Arrays.sort(array, c0717e);
            }
            listAsList = Arrays.asList(array);
            AbstractC0011i.m25d(listAsList, "asList(...)");
        }
        for (C0716d c0716d : listAsList) {
            if (((C0716d) linkedHashMap.put(c0716d.f1743a, c0716d)) == null) {
                while (true) {
                    C0691l c0691l = c0716d.f1743a;
                    C0691l c0691lM1304c = c0691l.m1304c();
                    if (c0691lM1304c != null) {
                        C0716d c0716d2 = (C0716d) linkedHashMap.get(c0691lM1304c);
                        if (c0716d2 != null) {
                            c0716d2.f1748f.add(c0691l);
                            break;
                        }
                        C0716d c0716d3 = new C0716d(c0691lM1304c);
                        linkedHashMap.put(c0691lM1304c, c0716d3);
                        c0716d3.f1748f.add(c0691l);
                        c0716d = c0716d3;
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: b */
    public static final String m1334b(int i3) {
        AbstractC0511a.m1027e(16);
        String string = Integer.toString(i3, 16);
        AbstractC0011i.m25d(string, "toString(this, checkRadix(radix))");
        return "0x".concat(string);
    }

    /* JADX INFO: renamed from: c */
    public static final C0716d m1335c(C0695p c0695p) throws IOException {
        Long lValueOf;
        int i3;
        long j3;
        int iM1310a = c0695p.m1310a();
        if (iM1310a != 33639248) {
            throw new IOException("bad zip: expected " + m1334b(33639248) + " but was " + m1334b(iM1310a));
        }
        c0695p.m1315g(4L);
        short sM1312c = c0695p.m1312c();
        int i4 = sM1312c & 65535;
        if ((sM1312c & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m1334b(i4));
        }
        int iM1312c = c0695p.m1312c() & 65535;
        short sM1312c2 = c0695p.m1312c();
        int i5 = sM1312c2 & 65535;
        short sM1312c3 = c0695p.m1312c();
        int i6 = sM1312c3 & 65535;
        if (i5 == -1) {
            lValueOf = null;
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.set(14, 0);
            gregorianCalendar.set(((i6 >> 9) & 127) + 1980, ((i6 >> 5) & 15) - 1, sM1312c3 & 31, (i5 >> 11) & 31, (i5 >> 5) & 63, (sM1312c2 & 31) << 1);
            lValueOf = Long.valueOf(gregorianCalendar.getTime().getTime());
        }
        Long l3 = lValueOf;
        c0695p.m1310a();
        C0018p c0018p = new C0018p();
        c0018p.f21f = ((long) c0695p.m1310a()) & 4294967295L;
        C0018p c0018p2 = new C0018p();
        c0018p2.f21f = ((long) c0695p.m1310a()) & 4294967295L;
        int iM1312c2 = c0695p.m1312c() & 65535;
        int iM1312c3 = c0695p.m1312c() & 65535;
        int iM1312c4 = c0695p.m1312c() & 65535;
        c0695p.m1315g(8L);
        C0018p c0018p3 = new C0018p();
        c0018p3.f21f = ((long) c0695p.m1310a()) & 4294967295L;
        String strM1313d = c0695p.m1313d(iM1312c2);
        if (AbstractC0261l.m668g0(strM1313d, (char) 0, false, 2) >= 0) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        if (c0018p2.f21f == 4294967295L) {
            j3 = 8;
            i3 = iM1312c;
        } else {
            i3 = iM1312c;
            j3 = 0;
        }
        if (c0018p.f21f == 4294967295L) {
            j3 += (long) 8;
        }
        if (c0018p3.f21f == 4294967295L) {
            j3 += (long) 8;
        }
        long j4 = j3;
        C0016n c0016n = new C0016n();
        m1336d(c0695p, iM1312c3, new C0718f(c0016n, j4, c0018p2, c0695p, c0018p, c0018p3));
        if (j4 > 0 && !c0016n.f19f) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        String strM1313d2 = c0695p.m1313d(iM1312c4);
        String str = C0691l.f1661g;
        return new C0716d(C0214f.m613k("/", false).m1305d(strM1313d), strM1313d.endsWith("/"), strM1313d2, c0018p.f21f, c0018p2.f21f, i3, l3, c0018p3.f21f);
    }

    /* JADX INFO: renamed from: d */
    public static final void m1336d(C0695p c0695p, int i3, InterfaceC2203p interfaceC2203p) {
        long j3 = i3;
        while (j3 != 0) {
            if (j3 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iM1312c = c0695p.m1312c() & 65535;
            long jM1312c = ((long) c0695p.m1312c()) & 65535;
            long j4 = j3 - ((long) 4);
            if (j4 < jM1312c) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            c0695p.m1314e(jM1312c);
            C0680a c0680a = c0695p.f1669g;
            long j5 = c0680a.f1635g;
            interfaceC2203p.mo664i(Integer.valueOf(iM1312c), Long.valueOf(jM1312c));
            long j6 = (c0680a.f1635g + jM1312c) - j5;
            if (j6 < 0) {
                throw new IOException(AbstractC0010h.m15j("unsupported zip: too many bytes processed for ", iM1312c));
            }
            if (j6 > 0) {
                c0680a.m1267i(j6);
            }
            j3 = j4 - jM1312c;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final int m1337e(C0698s c0698s, int i3) {
        int i4;
        AbstractC0011i.m26e(c0698s, "<this>");
        int i5 = i3 + 1;
        int length = c0698s.f1681j.length;
        int[] iArr = c0698s.f1682k;
        AbstractC0011i.m26e(iArr, "<this>");
        int i6 = length - 1;
        int i7 = 0;
        while (true) {
            if (i7 <= i6) {
                i4 = (i7 + i6) >>> 1;
                int i8 = iArr[i4];
                if (i8 >= i5) {
                    if (i8 <= i5) {
                        break;
                    }
                    i6 = i4 - 1;
                } else {
                    i7 = i4 + 1;
                }
            } else {
                i4 = (-i7) - 1;
                break;
            }
        }
        return i4 >= 0 ? i4 : ~i4;
    }
}
