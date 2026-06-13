package io.flutter.view;

import android.hardware.display.DisplayManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Objects;

/* JADX INFO: renamed from: io.flutter.view.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1523r {

    /* JADX INFO: renamed from: e */
    public static C1523r f4260e;

    /* JADX INFO: renamed from: f */
    public static C1521p f4261f;

    /* JADX INFO: renamed from: b */
    public final FlutterJNI f4263b;

    /* JADX INFO: renamed from: a */
    public long f4262a = -1;

    /* JADX INFO: renamed from: c */
    public ChoreographerFrameCallbackC1522q f4264c = new ChoreographerFrameCallbackC1522q(this, 0);

    /* JADX INFO: renamed from: d */
    public final C1506a f4265d = new C1506a(this);

    public C1523r(FlutterJNI flutterJNI) {
        this.f4263b = flutterJNI;
    }

    /* JADX INFO: renamed from: a */
    public static C1523r m3238a(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (f4260e == null) {
            f4260e = new C1523r(flutterJNI);
        }
        if (f4261f == null) {
            C1523r c1523r = f4260e;
            Objects.requireNonNull(c1523r);
            C1521p c1521p = new C1521p(c1523r, displayManager, 0);
            f4261f = c1521p;
            displayManager.registerDisplayListener(c1521p, null);
        }
        if (f4260e.f4262a == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            f4260e.f4262a = (long) (1.0E9d / ((double) refreshRate));
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return f4260e;
    }
}
