package io.flutter.plugin.platform;

import android.app.Activity;
import android.hardware.display.VirtualDisplay;
import android.view.View;

/* JADX INFO: renamed from: io.flutter.plugin.platform.C */
/* JADX INFO: loaded from: classes.dex */
public final class C1477C {

    /* JADX INFO: renamed from: i */
    public static final C1503y f4011i = new C1503y();

    /* JADX INFO: renamed from: a */
    public SingleViewPresentation f4012a;

    /* JADX INFO: renamed from: b */
    public final Activity f4013b;

    /* JADX INFO: renamed from: c */
    public final C1479a f4014c;

    /* JADX INFO: renamed from: d */
    public final int f4015d;

    /* JADX INFO: renamed from: e */
    public final int f4016e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1486h f4017f;

    /* JADX INFO: renamed from: g */
    public final ViewOnFocusChangeListenerC1490l f4018g;

    /* JADX INFO: renamed from: h */
    public VirtualDisplay f4019h;

    public C1477C(Activity activity, C1479a c1479a, VirtualDisplay virtualDisplay, InterfaceC1485g interfaceC1485g, InterfaceC1486h interfaceC1486h, ViewOnFocusChangeListenerC1490l viewOnFocusChangeListenerC1490l, int i3) {
        this.f4013b = activity;
        this.f4014c = c1479a;
        this.f4017f = interfaceC1486h;
        this.f4018g = viewOnFocusChangeListenerC1490l;
        this.f4016e = i3;
        this.f4019h = virtualDisplay;
        this.f4015d = activity.getResources().getDisplayMetrics().densityDpi;
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(activity, this.f4019h.getDisplay(), interfaceC1485g, c1479a, i3, viewOnFocusChangeListenerC1490l);
        this.f4012a = singleViewPresentation;
        singleViewPresentation.show();
    }

    /* JADX INFO: renamed from: a */
    public final View m3141a() {
        SingleViewPresentation singleViewPresentation = this.f4012a;
        if (singleViewPresentation == null) {
            return null;
        }
        return singleViewPresentation.getView().getView();
    }
}
