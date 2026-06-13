package p005B0;

import android.util.SparseArray;
import java.util.HashMap;
import p003A2.AbstractC0010h;
import p144o0.EnumC1906d;

/* JADX INFO: renamed from: B0.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0074a {

    /* JADX INFO: renamed from: a */
    public static final SparseArray f93a = new SparseArray();

    /* JADX INFO: renamed from: b */
    public static final HashMap f94b;

    static {
        HashMap map = new HashMap();
        f94b = map;
        map.put(EnumC1906d.f5316f, 0);
        map.put(EnumC1906d.f5317g, 1);
        map.put(EnumC1906d.f5318h, 2);
        for (EnumC1906d enumC1906d : map.keySet()) {
            f93a.append(((Integer) f94b.get(enumC1906d)).intValue(), enumC1906d);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m293a(EnumC1906d enumC1906d) {
        Integer num = (Integer) f94b.get(enumC1906d);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC1906d);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1906d m294b(int i3) {
        EnumC1906d enumC1906d = (EnumC1906d) f93a.get(i3);
        if (enumC1906d != null) {
            return enumC1906d;
        }
        throw new IllegalArgumentException(AbstractC0010h.m15j("Unknown Priority for value ", i3));
    }
}
