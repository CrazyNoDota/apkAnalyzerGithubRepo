package io.flutter.plugins.firebase.messaging;

import androidx.lifecycle.p;
import com.google.firebase.messaging.FirebaseMessagingService;

/* JADX INFO: loaded from: classes.dex */
public class FlutterFirebaseMessagingService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void c(String str) {
        if (p.f2568m == null) {
            p.f2568m = new p();
        }
        p.f2568m.d(str);
    }
}
