package io.flutter.plugin.platform;

import android.view.Surface;

/* JADX INFO: renamed from: io.flutter.plugin.platform.h */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1486h {
    /* JADX INFO: renamed from: b */
    long mo1398b();

    /* JADX INFO: renamed from: e */
    void mo1400e(int i3, int i4);

    int getHeight();

    Surface getSurface();

    int getWidth();

    void release();

    default void scheduleFrame() {
    }
}
