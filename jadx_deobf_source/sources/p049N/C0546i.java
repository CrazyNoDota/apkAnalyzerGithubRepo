package p049N;

import androidx.datastore.preferences.protobuf.AbstractC0957v;
import androidx.datastore.preferences.protobuf.AbstractC0959x;
import androidx.datastore.preferences.protobuf.C0930g;
import androidx.datastore.preferences.protobuf.C0940l;
import androidx.datastore.preferences.protobuf.C0961z;
import androidx.datastore.preferences.protobuf.InterfaceC0958w;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import p003A2.AbstractC0011i;
import p028H0.C0248b;
import p035J.C0405b;
import p045M.AbstractC0509j;
import p045M.C0503d;
import p045M.C0505f;
import p045M.C0506g;
import p045M.C0507h;
import p045M.C0508i;
import p045M.C0510k;
import p067R2.C0692m;
import p067R2.C0693n;
import p067R2.C0694o;
import p067R2.C0695p;
import p154q2.AbstractC1988d;

/* JADX INFO: renamed from: N.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0546i {

    /* JADX INFO: renamed from: a */
    public static final C0546i f1271a = new C0546i();

    /* JADX INFO: renamed from: a */
    public final C0539b m1074a(C0695p c0695p) throws C0405b {
        byte[] bArr;
        try {
            C0505f c0505fM981q = C0505f.m981q(new C0694o(c0695p));
            C0539b c0539b = new C0539b(false);
            AbstractC0543f[] abstractC0543fArr = (AbstractC0543f[]) Arrays.copyOf(new AbstractC0543f[0], 0);
            AbstractC0011i.m26e(abstractC0543fArr, "pairs");
            c0539b.m1071b();
            if (abstractC0543fArr.length > 0) {
                AbstractC0543f abstractC0543f = abstractC0543fArr[0];
                throw null;
            }
            Map mapM983o = c0505fM981q.m983o();
            AbstractC0011i.m25d(mapM983o, "preferencesProto.preferencesMap");
            for (Map.Entry entry : mapM983o.entrySet()) {
                String str = (String) entry.getKey();
                C0510k c0510k = (C0510k) entry.getValue();
                AbstractC0011i.m25d(str, "name");
                AbstractC0011i.m25d(c0510k, "value");
                int iM1005E = c0510k.m1005E();
                switch (iM1005E == 0 ? -1 : AbstractC0545h.f1270a[AbstractC0509j.m989b(iM1005E)]) {
                    case -1:
                        throw new C0405b("Value case is null.", null);
                    case 0:
                    default:
                        throw new C0248b();
                    case 1:
                        c0539b.m1073d(new C0542e(str), Boolean.valueOf(c0510k.m1006v()));
                        break;
                    case 2:
                        c0539b.m1073d(new C0542e(str), Float.valueOf(c0510k.m1009z()));
                        break;
                    case 3:
                        c0539b.m1073d(new C0542e(str), Double.valueOf(c0510k.m1008y()));
                        break;
                    case 4:
                        c0539b.m1073d(new C0542e(str), Integer.valueOf(c0510k.m1001A()));
                        break;
                    case 5:
                        c0539b.m1073d(new C0542e(str), Long.valueOf(c0510k.m1002B()));
                        break;
                    case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                        C0542e c0542e = new C0542e(str);
                        String strM1003C = c0510k.m1003C();
                        AbstractC0011i.m25d(strM1003C, "value.string");
                        c0539b.m1073d(c0542e, strM1003C);
                        break;
                    case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                        C0542e c0542e2 = new C0542e(str);
                        InterfaceC0958w interfaceC0958wM987p = c0510k.m1004D().m987p();
                        AbstractC0011i.m25d(interfaceC0958wM987p, "value.stringSet.stringsList");
                        c0539b.m1073d(c0542e2, AbstractC1988d.m3822U(interfaceC0958wM987p));
                        break;
                    case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                        C0542e c0542e3 = new C0542e(str);
                        C0930g c0930gM1007w = c0510k.m1007w();
                        int size = c0930gM1007w.size();
                        if (size == 0) {
                            bArr = AbstractC0959x.f2664b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            c0930gM1007w.mo1942j(bArr2, size);
                            bArr = bArr2;
                        }
                        AbstractC0011i.m25d(bArr, "value.bytes.toByteArray()");
                        c0539b.m1073d(c0542e3, bArr);
                        break;
                    case 9:
                        throw new C0405b("Value not set.", null);
                }
            }
            return new C0539b(new LinkedHashMap(c0539b.m1070a()), true);
        } catch (C0961z e) {
            throw new C0405b("Unable to parse preferences proto.", e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1075b(Object obj, C0693n c0693n) throws IOException {
        AbstractC0957v abstractC0957vM2095a;
        Map mapM1070a = ((C0539b) obj).m1070a();
        C0503d c0503dM980p = C0505f.m980p();
        for (Map.Entry entry : mapM1070a.entrySet()) {
            C0542e c0542e = (C0542e) entry.getKey();
            Object value = entry.getValue();
            String str = c0542e.f1266a;
            if (value instanceof Boolean) {
                C0508i c0508iM991F = C0510k.m991F();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                c0508iM991F.m2097c();
                C0510k.m997s((C0510k) c0508iM991F.f2662g, zBooleanValue);
                abstractC0957vM2095a = c0508iM991F.m2095a();
            } else if (value instanceof Float) {
                C0508i c0508iM991F2 = C0510k.m991F();
                float fFloatValue = ((Number) value).floatValue();
                c0508iM991F2.m2097c();
                C0510k.m998t((C0510k) c0508iM991F2.f2662g, fFloatValue);
                abstractC0957vM2095a = c0508iM991F2.m2095a();
            } else if (value instanceof Double) {
                C0508i c0508iM991F3 = C0510k.m991F();
                double dDoubleValue = ((Number) value).doubleValue();
                c0508iM991F3.m2097c();
                C0510k.m995q((C0510k) c0508iM991F3.f2662g, dDoubleValue);
                abstractC0957vM2095a = c0508iM991F3.m2095a();
            } else if (value instanceof Integer) {
                C0508i c0508iM991F4 = C0510k.m991F();
                int iIntValue = ((Number) value).intValue();
                c0508iM991F4.m2097c();
                C0510k.m999u((C0510k) c0508iM991F4.f2662g, iIntValue);
                abstractC0957vM2095a = c0508iM991F4.m2095a();
            } else if (value instanceof Long) {
                C0508i c0508iM991F5 = C0510k.m991F();
                long jLongValue = ((Number) value).longValue();
                c0508iM991F5.m2097c();
                C0510k.m992n((C0510k) c0508iM991F5.f2662g, jLongValue);
                abstractC0957vM2095a = c0508iM991F5.m2095a();
            } else if (value instanceof String) {
                C0508i c0508iM991F6 = C0510k.m991F();
                c0508iM991F6.m2097c();
                C0510k.m993o((C0510k) c0508iM991F6.f2662g, (String) value);
                abstractC0957vM2095a = c0508iM991F6.m2095a();
            } else if (value instanceof Set) {
                C0508i c0508iM991F7 = C0510k.m991F();
                C0506g c0506gM986q = C0507h.m986q();
                AbstractC0011i.m24c(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                c0506gM986q.m2097c();
                C0507h.m984n((C0507h) c0506gM986q.f2662g, (Set) value);
                c0508iM991F7.m2097c();
                C0510k.m994p((C0510k) c0508iM991F7.f2662g, (C0507h) c0506gM986q.m2095a());
                abstractC0957vM2095a = c0508iM991F7.m2095a();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                C0508i c0508iM991F8 = C0510k.m991F();
                byte[] bArr = (byte[]) value;
                C0930g c0930g = C0930g.f2589h;
                C0930g c0930gM1954i = C0930g.m1954i(bArr, 0, bArr.length);
                c0508iM991F8.m2097c();
                C0510k.m996r((C0510k) c0508iM991F8.f2662g, c0930gM1954i);
                abstractC0957vM2095a = c0508iM991F8.m2095a();
            }
            c0503dM980p.getClass();
            str.getClass();
            c0503dM980p.m2097c();
            C0505f.m979n((C0505f) c0503dM980p.f2662g).put(str, (C0510k) abstractC0957vM2095a);
        }
        C0505f c0505f = (C0505f) c0503dM980p.m2095a();
        C0692m c0692m = new C0692m(c0693n);
        int iMo1929a = c0505f.mo1929a(null);
        Logger logger = C0940l.f2622f;
        if (iMo1929a > 4096) {
            iMo1929a = 4096;
        }
        C0940l c0940l = new C0940l(c0692m, iMo1929a);
        c0505f.mo1930b(c0940l);
        if (c0940l.f2627d > 0) {
            c0940l.m2074k1();
        }
    }
}
