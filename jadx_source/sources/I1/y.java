package I1;

import java.util.HashMap;
import k2.C0507h;
import v1.C0706a;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0507h f650a;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        C0706a c0706a = w1.g.f5494a;
        map.put(y.class, C0028c.f593a);
        map2.remove(y.class);
        map.put(J1.e.class, C0027b.f591a);
        map2.remove(J1.e.class);
        map.put(J1.d.class, C0026a.f576a);
        map2.remove(J1.d.class);
        f650a = new C0507h(new HashMap(map), new HashMap(map2), c0706a, 6);
    }
}
