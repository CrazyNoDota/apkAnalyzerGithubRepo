package p115g2;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
import p098b2.C1040q;
import p098b2.C1041r;

/* JADX INFO: renamed from: g2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1386j extends C1041r {

    /* JADX INFO: renamed from: d */
    public static final C1386j f3641d = new C1386j();

    @Override // p098b2.C1041r
    /* JADX INFO: renamed from: f */
    public final Object mo2255f(byte b3, ByteBuffer byteBuffer) {
        if (b3 == -128) {
            return C1387k.m3052a((ArrayList) m2254e(byteBuffer));
        }
        if (b3 != -127) {
            return super.mo2255f(b3, byteBuffer);
        }
        ArrayList arrayList = (ArrayList) m2254e(byteBuffer);
        C1388l c1388l = new C1388l();
        String str = (String) arrayList.get(0);
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"name\" is null.");
        }
        c1388l.f3656a = str;
        Object obj = arrayList.get(1);
        C1387k c1387kM3052a = obj == null ? null : C1387k.m3052a((ArrayList) obj);
        if (c1387kM3052a == null) {
            throw new IllegalStateException("Nonnull field \"options\" is null.");
        }
        c1388l.f3657b = c1387kM3052a;
        c1388l.f3658c = (Boolean) arrayList.get(2);
        Map map = (Map) arrayList.get(3);
        if (map == null) {
            throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
        }
        c1388l.f3659d = map;
        return c1388l;
    }

    @Override // p098b2.C1041r
    /* JADX INFO: renamed from: k */
    public final void mo2256k(C1040q c1040q, Object obj) {
        if (obj instanceof C1387k) {
            c1040q.write(128);
            mo2256k(c1040q, ((C1387k) obj).m3053b());
            return;
        }
        if (!(obj instanceof C1388l)) {
            super.mo2256k(c1040q, obj);
            return;
        }
        c1040q.write(129);
        C1388l c1388l = (C1388l) obj;
        c1388l.getClass();
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(c1388l.f3656a);
        C1387k c1387k = c1388l.f3657b;
        arrayList.add(c1387k == null ? null : c1387k.m3053b());
        arrayList.add(c1388l.f3658c);
        arrayList.add(c1388l.f3659d);
        mo2256k(c1040q, arrayList);
    }
}
