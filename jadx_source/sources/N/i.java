package N;

import J.C0071b;
import M.j;
import M.k;
import R2.m;
import R2.n;
import R2.o;
import R2.p;
import androidx.datastore.preferences.protobuf.AbstractC0157v;
import androidx.datastore.preferences.protobuf.AbstractC0159x;
import androidx.datastore.preferences.protobuf.C0143g;
import androidx.datastore.preferences.protobuf.C0148l;
import androidx.datastore.preferences.protobuf.C0161z;
import androidx.datastore.preferences.protobuf.InterfaceC0158w;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import q2.AbstractC0645d;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f1221a = new i();

    public final b a(p pVar) throws C0071b {
        byte[] bArr;
        try {
            M.f fVarQ = M.f.q(new o(pVar));
            b bVar = new b(false);
            f[] fVarArr = (f[]) Arrays.copyOf(new f[0], 0);
            A2.i.e(fVarArr, "pairs");
            bVar.b();
            if (fVarArr.length > 0) {
                f fVar = fVarArr[0];
                throw null;
            }
            Map mapO = fVarQ.o();
            A2.i.d(mapO, "preferencesProto.preferencesMap");
            for (Map.Entry entry : mapO.entrySet()) {
                String str = (String) entry.getKey();
                k kVar = (k) entry.getValue();
                A2.i.d(str, "name");
                A2.i.d(kVar, "value");
                int iE = kVar.E();
                switch (iE == 0 ? -1 : h.f1220a[j.b(iE)]) {
                    case -1:
                        throw new C0071b("Value case is null.", null);
                    case 0:
                    default:
                        throw new H0.b();
                    case 1:
                        bVar.d(new e(str), Boolean.valueOf(kVar.v()));
                        break;
                    case 2:
                        bVar.d(new e(str), Float.valueOf(kVar.z()));
                        break;
                    case 3:
                        bVar.d(new e(str), Double.valueOf(kVar.y()));
                        break;
                    case 4:
                        bVar.d(new e(str), Integer.valueOf(kVar.A()));
                        break;
                    case 5:
                        bVar.d(new e(str), Long.valueOf(kVar.B()));
                        break;
                    case k.STRING_SET_FIELD_NUMBER /* 6 */:
                        e eVar = new e(str);
                        String strC = kVar.C();
                        A2.i.d(strC, "value.string");
                        bVar.d(eVar, strC);
                        break;
                    case k.DOUBLE_FIELD_NUMBER /* 7 */:
                        e eVar2 = new e(str);
                        InterfaceC0158w interfaceC0158wP = kVar.D().p();
                        A2.i.d(interfaceC0158wP, "value.stringSet.stringsList");
                        bVar.d(eVar2, AbstractC0645d.U(interfaceC0158wP));
                        break;
                    case k.BYTES_FIELD_NUMBER /* 8 */:
                        e eVar3 = new e(str);
                        C0143g c0143gW = kVar.w();
                        int size = c0143gW.size();
                        if (size == 0) {
                            bArr = AbstractC0159x.f2539b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            c0143gW.j(bArr2, size);
                            bArr = bArr2;
                        }
                        A2.i.d(bArr, "value.bytes.toByteArray()");
                        bVar.d(eVar3, bArr);
                        break;
                    case 9:
                        throw new C0071b("Value not set.", null);
                }
            }
            return new b(new LinkedHashMap(bVar.a()), true);
        } catch (C0161z e) {
            throw new C0071b("Unable to parse preferences proto.", e);
        }
    }

    public final void b(Object obj, n nVar) throws IOException {
        AbstractC0157v abstractC0157vA;
        Map mapA = ((b) obj).a();
        M.d dVarP = M.f.p();
        for (Map.Entry entry : mapA.entrySet()) {
            e eVar = (e) entry.getKey();
            Object value = entry.getValue();
            String str = eVar.f1216a;
            if (value instanceof Boolean) {
                M.i iVarF = k.F();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                iVarF.c();
                k.s((k) iVarF.f2537g, zBooleanValue);
                abstractC0157vA = iVarF.a();
            } else if (value instanceof Float) {
                M.i iVarF2 = k.F();
                float fFloatValue = ((Number) value).floatValue();
                iVarF2.c();
                k.t((k) iVarF2.f2537g, fFloatValue);
                abstractC0157vA = iVarF2.a();
            } else if (value instanceof Double) {
                M.i iVarF3 = k.F();
                double dDoubleValue = ((Number) value).doubleValue();
                iVarF3.c();
                k.q((k) iVarF3.f2537g, dDoubleValue);
                abstractC0157vA = iVarF3.a();
            } else if (value instanceof Integer) {
                M.i iVarF4 = k.F();
                int iIntValue = ((Number) value).intValue();
                iVarF4.c();
                k.u((k) iVarF4.f2537g, iIntValue);
                abstractC0157vA = iVarF4.a();
            } else if (value instanceof Long) {
                M.i iVarF5 = k.F();
                long jLongValue = ((Number) value).longValue();
                iVarF5.c();
                k.n((k) iVarF5.f2537g, jLongValue);
                abstractC0157vA = iVarF5.a();
            } else if (value instanceof String) {
                M.i iVarF6 = k.F();
                iVarF6.c();
                k.o((k) iVarF6.f2537g, (String) value);
                abstractC0157vA = iVarF6.a();
            } else if (value instanceof Set) {
                M.i iVarF7 = k.F();
                M.g gVarQ = M.h.q();
                A2.i.c(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                gVarQ.c();
                M.h.n((M.h) gVarQ.f2537g, (Set) value);
                iVarF7.c();
                k.p((k) iVarF7.f2537g, (M.h) gVarQ.a());
                abstractC0157vA = iVarF7.a();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                M.i iVarF8 = k.F();
                byte[] bArr = (byte[]) value;
                C0143g c0143g = C0143g.f2469h;
                C0143g c0143gI = C0143g.i(bArr, 0, bArr.length);
                iVarF8.c();
                k.r((k) iVarF8.f2537g, c0143gI);
                abstractC0157vA = iVarF8.a();
            }
            dVarP.getClass();
            str.getClass();
            dVarP.c();
            M.f.n((M.f) dVarP.f2537g).put(str, (k) abstractC0157vA);
        }
        M.f fVar = (M.f) dVarP.a();
        m mVar = new m(nVar);
        int iA = fVar.a(null);
        Logger logger = C0148l.f2498f;
        if (iA > 4096) {
            iA = 4096;
        }
        C0148l c0148l = new C0148l(mVar, iA);
        fVar.b(c0148l);
        if (c0148l.f2503d > 0) {
            c0148l.k1();
        }
    }
}
