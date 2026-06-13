package io.flutter.view;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public interface TextureRegistry$SurfaceProducer {
    Surface getForcedNewSurface();

    int getHeight();

    Surface getSurface();

    int getWidth();

    boolean handlesCropAndRotation();

    /* JADX INFO: renamed from: id */
    /* synthetic */ long mo3081id();

    /* synthetic */ void release();

    void scheduleFrame();

    void setCallback(InterfaceC1520o interfaceC1520o);

    void setSize(int i3, int i4);
}
