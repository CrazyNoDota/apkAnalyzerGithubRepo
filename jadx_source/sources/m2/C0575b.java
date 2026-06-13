package m2;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: m2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0575b extends b2.r {
    @Override // b2.r
    public Object f(byte b3, ByteBuffer byteBuffer) {
        A2.i.e(byteBuffer, "buffer");
        int i3 = 0;
        if (b3 == -127) {
            Long l3 = (Long) e(byteBuffer);
            if (l3 == null) {
                return null;
            }
            int iLongValue = (int) l3.longValue();
            EnumC0592s[] enumC0592sArrValues = EnumC0592s.values();
            int length = enumC0592sArrValues.length;
            while (i3 < length) {
                EnumC0592s enumC0592s = enumC0592sArrValues[i3];
                if (enumC0592s.f5015f == iLongValue) {
                    return enumC0592s;
                }
                i3++;
            }
            return null;
        }
        if (b3 == -126) {
            Long l4 = (Long) e(byteBuffer);
            if (l4 == null) {
                return null;
            }
            int iLongValue2 = (int) l4.longValue();
            EnumC0585l[] enumC0585lArrValues = EnumC0585l.values();
            int length2 = enumC0585lArrValues.length;
            while (i3 < length2) {
                EnumC0585l enumC0585l = enumC0585lArrValues[i3];
                if (enumC0585l.f4997f == iLongValue2) {
                    return enumC0585l;
                }
                i3++;
            }
            return null;
        }
        if (b3 == -125) {
            Long l5 = (Long) e(byteBuffer);
            if (l5 == null) {
                return null;
            }
            int iLongValue3 = (int) l5.longValue();
            EnumC0598y[] enumC0598yArrValues = EnumC0598y.values();
            int length3 = enumC0598yArrValues.length;
            while (i3 < length3) {
                EnumC0598y enumC0598y = enumC0598yArrValues[i3];
                if (enumC0598y.f5027f == iLongValue3) {
                    return enumC0598y;
                }
                i3++;
            }
            return null;
        }
        if (b3 == -124) {
            Long l6 = (Long) e(byteBuffer);
            if (l6 == null) {
                return null;
            }
            int iLongValue4 = (int) l6.longValue();
            EnumC0570P[] enumC0570PArrValues = EnumC0570P.values();
            int length4 = enumC0570PArrValues.length;
            while (i3 < length4) {
                EnumC0570P enumC0570P = enumC0570PArrValues[i3];
                if (enumC0570P.f4916f == iLongValue4) {
                    return enumC0570P;
                }
                i3++;
            }
            return null;
        }
        if (b3 != -123) {
            return super.f(b3, byteBuffer);
        }
        Long l7 = (Long) e(byteBuffer);
        if (l7 == null) {
            return null;
        }
        int iLongValue5 = (int) l7.longValue();
        EnumC0597x[] enumC0597xArrValues = EnumC0597x.values();
        int length5 = enumC0597xArrValues.length;
        while (i3 < length5) {
            EnumC0597x enumC0597x = enumC0597xArrValues[i3];
            if (enumC0597x.f5024f == iLongValue5) {
                return enumC0597x;
            }
            i3++;
        }
        return null;
    }

    @Override // b2.r
    public void k(b2.q qVar, Object obj) {
        if (obj instanceof EnumC0592s) {
            qVar.write(129);
            k(qVar, Long.valueOf(((EnumC0592s) obj).f5015f));
            return;
        }
        if (obj instanceof EnumC0585l) {
            qVar.write(130);
            k(qVar, Long.valueOf(((EnumC0585l) obj).f4997f));
            return;
        }
        if (obj instanceof EnumC0598y) {
            qVar.write(131);
            k(qVar, Long.valueOf(((EnumC0598y) obj).f5027f));
        } else if (obj instanceof EnumC0570P) {
            qVar.write(132);
            k(qVar, Long.valueOf(((EnumC0570P) obj).f4916f));
        } else if (!(obj instanceof EnumC0597x)) {
            super.k(qVar, obj);
        } else {
            qVar.write(133);
            k(qVar, Long.valueOf(((EnumC0597x) obj).f5024f));
        }
    }
}
