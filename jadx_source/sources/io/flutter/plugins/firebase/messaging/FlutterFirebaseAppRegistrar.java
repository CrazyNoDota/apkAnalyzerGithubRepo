package io.flutter.plugins.firebase.messaging;

import a.AbstractC0119a;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Collections;
import java.util.List;
import p1.C0630a;

/* JADX INFO: loaded from: classes.dex */
public class FlutterFirebaseAppRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0630a> getComponents() {
        return Collections.singletonList(AbstractC0119a.l("flutter-fire-fcm", "14.7.10"));
    }
}
