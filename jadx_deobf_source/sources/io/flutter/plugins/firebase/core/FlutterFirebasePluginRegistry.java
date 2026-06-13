package io.flutter.plugins.firebase.core;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import p046M0.AbstractC0511a;
import p081W0.AbstractC0804h;
import p081W0.C0805i;
import p115g2.RunnableC1380d;
import p115g2.RunnableC1381e;
import p137m1.C1825g;

/* JADX INFO: loaded from: classes.dex */
public class FlutterFirebasePluginRegistry {
    private static final Map<String, FlutterFirebasePlugin> registeredPlugins = new WeakHashMap();

    public static AbstractC0804h didReinitializeFirebaseCore() {
        C0805i c0805i = new C0805i();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1380d(c0805i, 0));
        return c0805i.f1990a;
    }

    public static AbstractC0804h getPluginConstantsForFirebaseApp(C1825g c1825g) {
        C0805i c0805i = new C0805i();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1381e(c1825g, c0805i, 0));
        return c0805i.f1990a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$didReinitializeFirebaseCore$1(C0805i c0805i) {
        try {
            Iterator<Map.Entry<String, FlutterFirebasePlugin>> it = registeredPlugins.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC0511a.m1024b(it.next().getValue().didReinitializeFirebaseCore());
            }
            c0805i.m1495b(null);
        } catch (Exception e) {
            c0805i.m1494a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getPluginConstantsForFirebaseApp$0(C1825g c1825g, C0805i c0805i) {
        try {
            Map<String, FlutterFirebasePlugin> map = registeredPlugins;
            HashMap map2 = new HashMap(map.size());
            for (Map.Entry<String, FlutterFirebasePlugin> entry : map.entrySet()) {
                map2.put(entry.getKey(), AbstractC0511a.m1024b(entry.getValue().getPluginConstantsForFirebaseApp(c1825g)));
            }
            c0805i.m1495b(map2);
        } catch (Exception e) {
            c0805i.m1494a(e);
        }
    }

    public static void registerPlugin(String str, FlutterFirebasePlugin flutterFirebasePlugin) {
        registeredPlugins.put(str, flutterFirebasePlugin);
    }
}
