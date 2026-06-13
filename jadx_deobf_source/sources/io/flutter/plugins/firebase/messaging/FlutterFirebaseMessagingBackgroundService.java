package io.flutter.plugins.firebase.messaging;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p009C0.C0098d;
import p046M0.AbstractC0511a;

/* JADX INFO: loaded from: classes.dex */
public class FlutterFirebaseMessagingBackgroundService extends AbstractServiceC1505a {

    /* JADX INFO: renamed from: m */
    public static final List f4113m = Collections.synchronizedList(new LinkedList());

    /* JADX INFO: renamed from: n */
    public static C0098d f4114n;

    @Override // io.flutter.plugins.firebase.messaging.AbstractServiceC1505a, android.app.Service
    public final void onCreate() {
        super.onCreate();
        if (f4114n == null) {
            f4114n = new C0098d(26);
        }
        C0098d c0098d = f4114n;
        if (((AtomicBoolean) c0098d.f125h).get()) {
            return;
        }
        long j3 = AbstractC0511a.f1193e.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).getLong("callback_handle", 0L);
        if (j3 != 0) {
            c0098d.m425R(j3, null);
        }
    }
}
