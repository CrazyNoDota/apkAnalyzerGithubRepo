package io.flutter.plugins.firebase.core;

import W0.h;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import m1.g;

/* JADX INFO: loaded from: classes.dex */
public interface FlutterFirebasePlugin {
    public static final ExecutorService cachedThreadPool = Executors.newCachedThreadPool();

    h didReinitializeFirebaseCore();

    h getPluginConstantsForFirebaseApp(g gVar);
}
