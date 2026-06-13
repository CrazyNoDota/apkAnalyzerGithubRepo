package io.flutter.plugin.platform;

import android.view.MotionEvent;
import io.flutter.view.C1512g;
import p066R1.C0661h;

/* JADX INFO: renamed from: io.flutter.plugin.platform.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1481c extends C0661h {

    /* JADX INFO: renamed from: l */
    public C1479a f4024l;

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C1479a c1479a = this.f4024l;
        if (c1479a != null) {
            C1512g c1512g = c1479a.f4022a;
            if (c1512g == null ? false : c1512g.m3228f(motionEvent, true)) {
                return true;
            }
        }
        return super.onHoverEvent(motionEvent);
    }
}
