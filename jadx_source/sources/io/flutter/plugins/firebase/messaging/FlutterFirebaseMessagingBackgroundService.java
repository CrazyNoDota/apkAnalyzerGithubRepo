package io.flutter.plugins.firebase.messaging;

import C0.d;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class FlutterFirebaseMessagingBackgroundService extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final List f3933m = Collections.synchronizedList(new LinkedList());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static d f3934n;

    @Override // io.flutter.plugins.firebase.messaging.a, android.app.Service
    public final void onCreate() {
        super.onCreate();
        if (f3934n == null) {
            f3934n = new d(26);
        }
        d dVar = f3934n;
        if (((AtomicBoolean) dVar.f116h).get()) {
            return;
        }
        long j3 = M0.a.e.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).getLong("callback_handle", 0L);
        if (j3 != 0) {
            dVar.R(j3, null);
        }
    }
}
