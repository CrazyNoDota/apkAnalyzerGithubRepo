package p095b;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import p075U.C0781e;

/* JADX INFO: renamed from: b.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0994e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractActivityC1001l f2836a;

    public /* synthetic */ C0994e(AbstractActivityC1001l abstractActivityC1001l) {
        this.f2836a = abstractActivityC1001l;
    }

    /* JADX INFO: renamed from: a */
    public final void m2182a() {
        AbstractActivityC1001l abstractActivityC1001l = this.f2836a;
        Bundle bundleM1462a = ((C0781e) abstractActivityC1001l.f2858j.f331c).m1462a("android:support:activity-result");
        if (bundleM1462a != null) {
            C0996g c0996g = abstractActivityC1001l.f2864p;
            c0996g.getClass();
            ArrayList<Integer> integerArrayList = bundleM1462a.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleM1462a.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            c0996g.f2843d = bundleM1462a.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            Bundle bundle = bundleM1462a.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            Bundle bundle2 = c0996g.f2846g;
            bundle2.putAll(bundle);
            for (int i3 = 0; i3 < stringArrayList.size(); i3++) {
                String str = stringArrayList.get(i3);
                HashMap map = c0996g.f2841b;
                boolean zContainsKey = map.containsKey(str);
                HashMap map2 = c0996g.f2840a;
                if (zContainsKey) {
                    Integer num = (Integer) map.remove(str);
                    if (!bundle2.containsKey(str)) {
                        map2.remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i3);
                num2.intValue();
                String str2 = stringArrayList.get(i3);
                map2.put(num2, str2);
                map.put(str2, num2);
            }
        }
    }
}
