package S2;

import A2.h;
import A2.i;
import A2.n;
import R2.l;
import R2.p;
import R2.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import p2.C0633c;
import q2.AbstractC0645d;
import q2.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f1661a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final LinkedHashMap a(ArrayList arrayList) {
        List<d> listAsList;
        String str = l.f1593g;
        l lVarK = G0.f.k("/", false);
        C0633c[] c0633cArr = {new C0633c(lVarK, new d(lVarK))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(o.d0(1));
        C0633c c0633c = c0633cArr[0];
        linkedHashMap.put(c0633c.f5163f, c0633c.f5164g);
        e eVar = new e(0);
        if (arrayList.size() <= 1) {
            listAsList = AbstractC0645d.S(arrayList);
        } else {
            Object[] array = arrayList.toArray(new Object[0]);
            i.e(array, "<this>");
            if (array.length > 1) {
                Arrays.sort(array, eVar);
            }
            listAsList = Arrays.asList(array);
            i.d(listAsList, "asList(...)");
        }
        for (d dVar : listAsList) {
            if (((d) linkedHashMap.put(dVar.f1668a, dVar)) == null) {
                while (true) {
                    l lVar = dVar.f1668a;
                    l lVarC = lVar.c();
                    if (lVarC != null) {
                        d dVar2 = (d) linkedHashMap.get(lVarC);
                        if (dVar2 != null) {
                            dVar2.f1672f.add(lVar);
                            break;
                        }
                        d dVar3 = new d(lVarC);
                        linkedHashMap.put(lVarC, dVar3);
                        dVar3.f1672f.add(lVar);
                        dVar = dVar3;
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static final String b(int i3) {
        M0.a.e(16);
        String string = Integer.toString(i3, 16);
        i.d(string, "toString(this, checkRadix(radix))");
        return "0x".concat(string);
    }

    public static final d c(p pVar) throws IOException {
        Long lValueOf;
        int i3;
        long j3;
        int iA = pVar.a();
        if (iA != 33639248) {
            throw new IOException("bad zip: expected " + b(33639248) + " but was " + b(iA));
        }
        pVar.g(4L);
        short sC = pVar.c();
        int i4 = sC & 65535;
        if ((sC & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + b(i4));
        }
        int iC = pVar.c() & 65535;
        short sC2 = pVar.c();
        int i5 = sC2 & 65535;
        short sC3 = pVar.c();
        int i6 = sC3 & 65535;
        if (i5 == -1) {
            lValueOf = null;
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.set(14, 0);
            gregorianCalendar.set(((i6 >> 9) & 127) + 1980, ((i6 >> 5) & 15) - 1, sC3 & 31, (i5 >> 11) & 31, (i5 >> 5) & 63, (sC2 & 31) << 1);
            lValueOf = Long.valueOf(gregorianCalendar.getTime().getTime());
        }
        Long l3 = lValueOf;
        pVar.a();
        A2.p pVar2 = new A2.p();
        pVar2.f21f = ((long) pVar.a()) & 4294967295L;
        A2.p pVar3 = new A2.p();
        pVar3.f21f = ((long) pVar.a()) & 4294967295L;
        int iC2 = pVar.c() & 65535;
        int iC3 = pVar.c() & 65535;
        int iC4 = pVar.c() & 65535;
        pVar.g(8L);
        A2.p pVar4 = new A2.p();
        pVar4.f21f = ((long) pVar.a()) & 4294967295L;
        String strD = pVar.d(iC2);
        if (H2.l.g0(strD, (char) 0, false, 2) >= 0) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        if (pVar3.f21f == 4294967295L) {
            j3 = 8;
            i3 = iC;
        } else {
            i3 = iC;
            j3 = 0;
        }
        if (pVar2.f21f == 4294967295L) {
            j3 += (long) 8;
        }
        if (pVar4.f21f == 4294967295L) {
            j3 += (long) 8;
        }
        long j4 = j3;
        n nVar = new n();
        d(pVar, iC3, new f(nVar, j4, pVar3, pVar, pVar2, pVar4));
        if (j4 > 0 && !nVar.f19f) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        String strD2 = pVar.d(iC4);
        String str = l.f1593g;
        return new d(G0.f.k("/", false).d(strD), strD.endsWith("/"), strD2, pVar2.f21f, pVar3.f21f, i3, l3, pVar4.f21f);
    }

    public static final void d(p pVar, int i3, z2.p pVar2) {
        long j3 = i3;
        while (j3 != 0) {
            if (j3 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iC = pVar.c() & 65535;
            long jC = ((long) pVar.c()) & 65535;
            long j4 = j3 - ((long) 4);
            if (j4 < jC) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            pVar.e(jC);
            R2.a aVar = pVar.f1601g;
            long j5 = aVar.f1568g;
            pVar2.i(Integer.valueOf(iC), Long.valueOf(jC));
            long j6 = (aVar.f1568g + jC) - j5;
            if (j6 < 0) {
                throw new IOException(h.j("unsupported zip: too many bytes processed for ", iC));
            }
            if (j6 > 0) {
                aVar.i(j6);
            }
            j3 = j4 - jC;
        }
    }

    public static final int e(s sVar, int i3) {
        int i4;
        i.e(sVar, "<this>");
        int i5 = i3 + 1;
        int length = sVar.f1612j.length;
        int[] iArr = sVar.f1613k;
        i.e(iArr, "<this>");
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
