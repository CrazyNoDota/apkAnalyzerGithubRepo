package io.flutter.plugin.platform;

import android.app.Activity;
import android.hardware.display.VirtualDisplay;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final y f3834i = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SingleViewPresentation f3835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Activity f3836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0397a f3837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3838d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f3839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f3840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VirtualDisplay f3841h;

    public C(Activity activity, C0397a c0397a, VirtualDisplay virtualDisplay, g gVar, h hVar, l lVar, int i3) {
        this.f3836b = activity;
        this.f3837c = c0397a;
        this.f3839f = hVar;
        this.f3840g = lVar;
        this.e = i3;
        this.f3841h = virtualDisplay;
        this.f3838d = activity.getResources().getDisplayMetrics().densityDpi;
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(activity, this.f3841h.getDisplay(), gVar, c0397a, i3, lVar);
        this.f3835a = singleViewPresentation;
        singleViewPresentation.show();
    }

    public final View a() {
        SingleViewPresentation singleViewPresentation = this.f3835a;
        if (singleViewPresentation == null) {
            return null;
        }
        return singleViewPresentation.getView().getView();
    }
}
