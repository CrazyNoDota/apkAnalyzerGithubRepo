package p138m2;

import java.nio.ByteBuffer;
import p003A2.AbstractC0011i;
import p098b2.C1040q;
import p098b2.C1041r;

/* JADX INFO: renamed from: m2.b */
/* JADX INFO: loaded from: classes.dex */
public class C1854b extends C1041r {
    @Override // p098b2.C1041r
    /* JADX INFO: renamed from: f */
    public Object mo2255f(byte b3, ByteBuffer byteBuffer) {
        AbstractC0011i.m26e(byteBuffer, "buffer");
        int i3 = 0;
        if (b3 == -127) {
            Long l3 = (Long) m2254e(byteBuffer);
            if (l3 == null) {
                return null;
            }
            int iLongValue = (int) l3.longValue();
            EnumC1875s[] enumC1875sArrValues = EnumC1875s.values();
            int length = enumC1875sArrValues.length;
            while (i3 < length) {
                EnumC1875s enumC1875s = enumC1875sArrValues[i3];
                if (enumC1875s.f5248f == iLongValue) {
                    return enumC1875s;
                }
                i3++;
            }
            return null;
        }
        if (b3 == -126) {
            Long l4 = (Long) m2254e(byteBuffer);
            if (l4 == null) {
                return null;
            }
            int iLongValue2 = (int) l4.longValue();
            EnumC1868l[] enumC1868lArrValues = EnumC1868l.values();
            int length2 = enumC1868lArrValues.length;
            while (i3 < length2) {
                EnumC1868l enumC1868l = enumC1868lArrValues[i3];
                if (enumC1868l.f5230f == iLongValue2) {
                    return enumC1868l;
                }
                i3++;
            }
            return null;
        }
        if (b3 == -125) {
            Long l5 = (Long) m2254e(byteBuffer);
            if (l5 == null) {
                return null;
            }
            int iLongValue3 = (int) l5.longValue();
            EnumC1881y[] enumC1881yArrValues = EnumC1881y.values();
            int length3 = enumC1881yArrValues.length;
            while (i3 < length3) {
                EnumC1881y enumC1881y = enumC1881yArrValues[i3];
                if (enumC1881y.f5260f == iLongValue3) {
                    return enumC1881y;
                }
                i3++;
            }
            return null;
        }
        if (b3 == -124) {
            Long l6 = (Long) m2254e(byteBuffer);
            if (l6 == null) {
                return null;
            }
            int iLongValue4 = (int) l6.longValue();
            EnumC1842P[] enumC1842PArrValues = EnumC1842P.values();
            int length4 = enumC1842PArrValues.length;
            while (i3 < length4) {
                EnumC1842P enumC1842P = enumC1842PArrValues[i3];
                if (enumC1842P.f5147f == iLongValue4) {
                    return enumC1842P;
                }
                i3++;
            }
            return null;
        }
        if (b3 != -123) {
            return super.mo2255f(b3, byteBuffer);
        }
        Long l7 = (Long) m2254e(byteBuffer);
        if (l7 == null) {
            return null;
        }
        int iLongValue5 = (int) l7.longValue();
        EnumC1880x[] enumC1880xArrValues = EnumC1880x.values();
        int length5 = enumC1880xArrValues.length;
        while (i3 < length5) {
            EnumC1880x enumC1880x = enumC1880xArrValues[i3];
            if (enumC1880x.f5257f == iLongValue5) {
                return enumC1880x;
            }
            i3++;
        }
        return null;
    }

    @Override // p098b2.C1041r
    /* JADX INFO: renamed from: k */
    public void mo2256k(C1040q c1040q, Object obj) {
        if (obj instanceof EnumC1875s) {
            c1040q.write(129);
            mo2256k(c1040q, Long.valueOf(((EnumC1875s) obj).f5248f));
            return;
        }
        if (obj instanceof EnumC1868l) {
            c1040q.write(130);
            mo2256k(c1040q, Long.valueOf(((EnumC1868l) obj).f5230f));
            return;
        }
        if (obj instanceof EnumC1881y) {
            c1040q.write(131);
            mo2256k(c1040q, Long.valueOf(((EnumC1881y) obj).f5260f));
        } else if (obj instanceof EnumC1842P) {
            c1040q.write(132);
            mo2256k(c1040q, Long.valueOf(((EnumC1842P) obj).f5147f));
        } else if (!(obj instanceof EnumC1880x)) {
            super.mo2256k(c1040q, obj);
        } else {
            c1040q.write(133);
            mo2256k(c1040q, Long.valueOf(((EnumC1880x) obj).f5257f));
        }
    }
}
