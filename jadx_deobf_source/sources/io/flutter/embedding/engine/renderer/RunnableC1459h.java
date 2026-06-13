package io.flutter.embedding.engine.renderer;

import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: renamed from: io.flutter.embedding.engine.renderer.h */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1459h implements Runnable {

    /* JADX INFO: renamed from: f */
    public final long f3914f;

    /* JADX INFO: renamed from: g */
    public final FlutterJNI f3915g;

    public RunnableC1459h(long j3, FlutterJNI flutterJNI) {
        this.f3914f = j3;
        this.f3915g = flutterJNI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterJNI flutterJNI = this.f3915g;
        if (flutterJNI.isAttached()) {
            flutterJNI.unregisterTexture(this.f3914f);
        }
    }
}
