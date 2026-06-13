package io.flutter.plugin.platform;

import android.view.MotionEvent;

/* JADX INFO: renamed from: io.flutter.plugin.platform.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0399c extends R1.h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0397a f3846l;

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C0397a c0397a = this.f3846l;
        if (c0397a != null) {
            io.flutter.view.g gVar = c0397a.f3844a;
            if (gVar == null ? false : gVar.f(motionEvent, true)) {
                return true;
            }
        }
        return super.onHoverEvent(motionEvent);
    }
}
