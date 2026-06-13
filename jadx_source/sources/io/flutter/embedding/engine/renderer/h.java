package io.flutter.embedding.engine.renderer;

import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FlutterJNI f3744g;

    public h(long j3, FlutterJNI flutterJNI) {
        this.f3743f = j3;
        this.f3744g = flutterJNI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterJNI flutterJNI = this.f3744g;
        if (flutterJNI.isAttached()) {
            flutterJNI.unregisterTexture(this.f3743f);
        }
    }
}
