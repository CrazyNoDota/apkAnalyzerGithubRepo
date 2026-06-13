package S1;

import R1.AbstractActivityC0099d;
import io.flutter.plugin.platform.q;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1656a = new ArrayList();

    public g(AbstractActivityC0099d abstractActivityC0099d, String[] strArr) {
        V1.e eVar = (V1.e) C0.d.F().f116h;
        if (eVar.f1890a) {
            return;
        }
        eVar.c(abstractActivityC0099d.getApplicationContext());
        eVar.a(abstractActivityC0099d.getApplicationContext(), strArr);
    }

    public final c a(f fVar) {
        c cVar;
        AbstractActivityC0099d abstractActivityC0099d = fVar.f1651a;
        T1.a aVar = fVar.f1652b;
        String str = fVar.f1653c;
        List<String> list = fVar.f1654d;
        q qVar = new q();
        boolean z3 = fVar.e;
        boolean z4 = fVar.f1655f;
        if (aVar == null) {
            V1.e eVar = (V1.e) C0.d.F().f116h;
            if (!eVar.f1890a) {
                throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
            }
            aVar = new T1.a((String) eVar.f1893d.f640c, "main");
        }
        T1.a aVar2 = aVar;
        ArrayList arrayList = this.f1656a;
        if (arrayList.size() == 0) {
            cVar = new c(abstractActivityC0099d, null, qVar, null, z3, z4);
            if (str != null) {
                ((C0.d) cVar.f1628i.f99g).G("setInitialRoute", str, null);
            }
            cVar.f1623c.a(aVar2, list);
        } else {
            c cVar2 = (c) arrayList.get(0);
            if (!cVar2.f1621a.isAttached()) {
                throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
            }
            long j3 = c.f1619y;
            cVar = new c(abstractActivityC0099d, cVar2.f1621a.spawn(aVar2.f1803c, aVar2.f1802b, str, list, j3), qVar, null, z3, z4);
        }
        arrayList.add(cVar);
        cVar.f1641v.add(new e(this, cVar));
        return cVar;
    }
}
