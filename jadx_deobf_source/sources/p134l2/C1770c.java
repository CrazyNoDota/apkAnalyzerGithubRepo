package p134l2;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
import p098b2.C1040q;
import p098b2.C1041r;

/* JADX INFO: renamed from: l2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1770c extends C1041r {

    /* JADX INFO: renamed from: d */
    public static final C1770c f4892d = new C1770c();

    @Override // p098b2.C1041r
    /* JADX INFO: renamed from: f */
    public final Object mo2255f(byte b3, ByteBuffer byteBuffer) {
        if (b3 != -127) {
            if (b3 != -126) {
                return super.mo2255f(b3, byteBuffer);
            }
            ArrayList arrayList = (ArrayList) m2254e(byteBuffer);
            C1768a c1768a = new C1768a();
            Boolean bool = (Boolean) arrayList.get(0);
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"showTitle\" is null.");
            }
            c1768a.f4890a = bool;
            return c1768a;
        }
        ArrayList arrayList2 = (ArrayList) m2254e(byteBuffer);
        C1772e c1772e = new C1772e();
        Boolean bool2 = (Boolean) arrayList2.get(0);
        if (bool2 == null) {
            throw new IllegalStateException("Nonnull field \"enableJavaScript\" is null.");
        }
        c1772e.f4895a = bool2;
        Boolean bool3 = (Boolean) arrayList2.get(1);
        if (bool3 == null) {
            throw new IllegalStateException("Nonnull field \"enableDomStorage\" is null.");
        }
        c1772e.f4896b = bool3;
        Map map = (Map) arrayList2.get(2);
        if (map == null) {
            throw new IllegalStateException("Nonnull field \"headers\" is null.");
        }
        c1772e.f4897c = map;
        return c1772e;
    }

    @Override // p098b2.C1041r
    /* JADX INFO: renamed from: k */
    public final void mo2256k(C1040q c1040q, Object obj) {
        if (obj instanceof C1772e) {
            c1040q.write(129);
            C1772e c1772e = (C1772e) obj;
            c1772e.getClass();
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(c1772e.f4895a);
            arrayList.add(c1772e.f4896b);
            arrayList.add(c1772e.f4897c);
            mo2256k(c1040q, arrayList);
            return;
        }
        if (!(obj instanceof C1768a)) {
            super.mo2256k(c1040q, obj);
            return;
        }
        c1040q.write(130);
        C1768a c1768a = (C1768a) obj;
        c1768a.getClass();
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(c1768a.f4890a);
        mo2256k(c1040q, arrayList2);
    }
}
