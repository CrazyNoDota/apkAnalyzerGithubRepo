package B0;

import A2.h;
import android.util.SparseArray;
import java.util.HashMap;
import o0.EnumC0623d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray f86a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f87b;

    static {
        HashMap map = new HashMap();
        f87b = map;
        map.put(EnumC0623d.f5081f, 0);
        map.put(EnumC0623d.f5082g, 1);
        map.put(EnumC0623d.f5083h, 2);
        for (EnumC0623d enumC0623d : map.keySet()) {
            f86a.append(((Integer) f87b.get(enumC0623d)).intValue(), enumC0623d);
        }
    }

    public static int a(EnumC0623d enumC0623d) {
        Integer num = (Integer) f87b.get(enumC0623d);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC0623d);
    }

    public static EnumC0623d b(int i3) {
        EnumC0623d enumC0623d = (EnumC0623d) f86a.get(i3);
        if (enumC0623d != null) {
            return enumC0623d;
        }
        throw new IllegalArgumentException(h.j("Unknown Priority for value ", i3));
    }
}
