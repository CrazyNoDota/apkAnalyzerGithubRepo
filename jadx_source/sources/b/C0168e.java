package b;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: b.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0168e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0175l f2704a;

    public /* synthetic */ C0168e(AbstractActivityC0175l abstractActivityC0175l) {
        this.f2704a = abstractActivityC0175l;
    }

    public final void a() {
        AbstractActivityC0175l abstractActivityC0175l = this.f2704a;
        Bundle bundleA = ((U.e) abstractActivityC0175l.f2725j.f309c).a("android:support:activity-result");
        if (bundleA != null) {
            C0170g c0170g = abstractActivityC0175l.f2731p;
            c0170g.getClass();
            ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            c0170g.f2711d = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            Bundle bundle = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            Bundle bundle2 = c0170g.f2713g;
            bundle2.putAll(bundle);
            for (int i3 = 0; i3 < stringArrayList.size(); i3++) {
                String str = stringArrayList.get(i3);
                HashMap map = c0170g.f2709b;
                boolean zContainsKey = map.containsKey(str);
                HashMap map2 = c0170g.f2708a;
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
