package g2;

import b2.q;
import b2.r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f3487d = new j();

    @Override // b2.r
    public final Object f(byte b3, ByteBuffer byteBuffer) {
        if (b3 == -128) {
            return k.a((ArrayList) e(byteBuffer));
        }
        if (b3 != -127) {
            return super.f(b3, byteBuffer);
        }
        ArrayList arrayList = (ArrayList) e(byteBuffer);
        l lVar = new l();
        String str = (String) arrayList.get(0);
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"name\" is null.");
        }
        lVar.f3501a = str;
        Object obj = arrayList.get(1);
        k kVarA = obj == null ? null : k.a((ArrayList) obj);
        if (kVarA == null) {
            throw new IllegalStateException("Nonnull field \"options\" is null.");
        }
        lVar.f3502b = kVarA;
        lVar.f3503c = (Boolean) arrayList.get(2);
        Map map = (Map) arrayList.get(3);
        if (map == null) {
            throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
        }
        lVar.f3504d = map;
        return lVar;
    }

    @Override // b2.r
    public final void k(q qVar, Object obj) {
        if (obj instanceof k) {
            qVar.write(128);
            k(qVar, ((k) obj).b());
            return;
        }
        if (!(obj instanceof l)) {
            super.k(qVar, obj);
            return;
        }
        qVar.write(129);
        l lVar = (l) obj;
        lVar.getClass();
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(lVar.f3501a);
        k kVar = lVar.f3502b;
        arrayList.add(kVar == null ? null : kVar.b());
        arrayList.add(lVar.f3503c);
        arrayList.add(lVar.f3504d);
        k(qVar, arrayList);
    }
}
