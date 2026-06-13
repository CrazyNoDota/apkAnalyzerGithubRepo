package io.flutter.plugins.firebase.core;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p081W0.AbstractC0804h;
import p137m1.C1825g;

/* JADX INFO: loaded from: classes.dex */
public interface FlutterFirebasePlugin {
    public static final ExecutorService cachedThreadPool = Executors.newCachedThreadPool();

    AbstractC0804h didReinitializeFirebaseCore();

    AbstractC0804h getPluginConstantsForFirebaseApp(C1825g c1825g);
}
