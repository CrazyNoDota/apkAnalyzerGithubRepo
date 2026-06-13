package l2;

import b2.q;
import b2.r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: l2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0525c extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0525c f4675d = new C0525c();

    @Override // b2.r
    public final Object f(byte b3, ByteBuffer byteBuffer) {
        if (b3 != -127) {
            if (b3 != -126) {
                return super.f(b3, byteBuffer);
            }
            ArrayList arrayList = (ArrayList) e(byteBuffer);
            C0523a c0523a = new C0523a();
            Boolean bool = (Boolean) arrayList.get(0);
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"showTitle\" is null.");
            }
            c0523a.f4673a = bool;
            return c0523a;
        }
        ArrayList arrayList2 = (ArrayList) e(byteBuffer);
        C0527e c0527e = new C0527e();
        Boolean bool2 = (Boolean) arrayList2.get(0);
        if (bool2 == null) {
            throw new IllegalStateException("Nonnull field \"enableJavaScript\" is null.");
        }
        c0527e.f4678a = bool2;
        Boolean bool3 = (Boolean) arrayList2.get(1);
        if (bool3 == null) {
            throw new IllegalStateException("Nonnull field \"enableDomStorage\" is null.");
        }
        c0527e.f4679b = bool3;
        Map map = (Map) arrayList2.get(2);
        if (map == null) {
            throw new IllegalStateException("Nonnull field \"headers\" is null.");
        }
        c0527e.f4680c = map;
        return c0527e;
    }

    @Override // b2.r
    public final void k(q qVar, Object obj) {
        if (obj instanceof C0527e) {
            qVar.write(129);
            C0527e c0527e = (C0527e) obj;
            c0527e.getClass();
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(c0527e.f4678a);
            arrayList.add(c0527e.f4679b);
            arrayList.add(c0527e.f4680c);
            k(qVar, arrayList);
            return;
        }
        if (!(obj instanceof C0523a)) {
            super.k(qVar, obj);
            return;
        }
        qVar.write(130);
        C0523a c0523a = (C0523a) obj;
        c0523a.getClass();
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(c0523a.f4673a);
        k(qVar, arrayList2);
    }
}
