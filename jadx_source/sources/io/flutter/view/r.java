package io.flutter.view;

import android.hardware.display.DisplayManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static r e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static p f4072f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FlutterJNI f4074b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4073a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q f4075c = new q(this, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f4076d = new a(this);

    public r(FlutterJNI flutterJNI) {
        this.f4074b = flutterJNI;
    }

    public static r a(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (e == null) {
            e = new r(flutterJNI);
        }
        if (f4072f == null) {
            r rVar = e;
            Objects.requireNonNull(rVar);
            p pVar = new p(rVar, displayManager, 0);
            f4072f = pVar;
            displayManager.registerDisplayListener(pVar, null);
        }
        if (e.f4073a == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            e.f4073a = (long) (1.0E9d / ((double) refreshRate));
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return e;
    }
}
