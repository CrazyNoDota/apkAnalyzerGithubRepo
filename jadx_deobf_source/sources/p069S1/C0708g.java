package p069S1;

import io.flutter.plugin.platform.C1495q;
import java.util.ArrayList;
import java.util.List;
import p009C0.C0098d;
import p066R1.AbstractActivityC0657d;
import p073T1.C0764a;
import p079V1.C0794e;

/* JADX INFO: renamed from: S1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0708g {

    /* JADX INFO: renamed from: a */
    public final ArrayList f1730a = new ArrayList();

    public C0708g(AbstractActivityC0657d abstractActivityC0657d, String[] strArr) {
        C0794e c0794e = (C0794e) C0098d.m407F().f125h;
        if (c0794e.f1978a) {
            return;
        }
        c0794e.m1480c(abstractActivityC0657d.getApplicationContext());
        c0794e.m1479a(abstractActivityC0657d.getApplicationContext(), strArr);
    }

    /* JADX INFO: renamed from: a */
    public final C0704c m1332a(C0707f c0707f) {
        C0704c c0704c;
        AbstractActivityC0657d abstractActivityC0657d = c0707f.f1724a;
        C0764a c0764a = c0707f.f1725b;
        String str = c0707f.f1726c;
        List<String> list = c0707f.f1727d;
        C1495q c1495q = new C1495q();
        boolean z3 = c0707f.f1728e;
        boolean z4 = c0707f.f1729f;
        if (c0764a == null) {
            C0794e c0794e = (C0794e) C0098d.m407F().f125h;
            if (!c0794e.f1978a) {
                throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
            }
            c0764a = new C0764a((String) c0794e.f1981d.f678c, "main");
        }
        C0764a c0764a2 = c0764a;
        ArrayList arrayList = this.f1730a;
        if (arrayList.size() == 0) {
            c0704c = new C0704c(abstractActivityC0657d, null, c1495q, null, z3, z4);
            if (str != null) {
                ((C0098d) c0704c.f1699i.f107g).m416G("setInitialRoute", str, null);
            }
            c0704c.f1693c.m1403a(c0764a2, list);
        } else {
            C0704c c0704c2 = (C0704c) arrayList.get(0);
            if (!c0704c2.f1691a.isAttached()) {
                throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
            }
            long j3 = C0704c.f1689y;
            c0704c = new C0704c(abstractActivityC0657d, c0704c2.f1691a.spawn(c0764a2.f1889c, c0764a2.f1888b, str, list, j3), c1495q, null, z3, z4);
        }
        arrayList.add(c0704c);
        c0704c.f1712v.add(new C0706e(this, c0704c));
        return c0704c;
    }
}
