package io.flutter.plugins.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Collections;
import java.util.List;
import p091a.AbstractC0872a;
import p149p1.C1925a;

/* JADX INFO: loaded from: classes.dex */
public class FlutterFirebaseAppRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1925a> getComponents() {
        return Collections.singletonList(AbstractC0872a.m1660l("flutter-fire-fcm", "14.7.10"));
    }
}
