package io.flutter.plugin.platform;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class s extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0397a f3915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f3916g;

    public s(Context context, C0397a c0397a, View view) {
        super(context);
        this.f3915f = c0397a;
        this.f3916g = view;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        io.flutter.view.g gVar = this.f3915f.f3844a;
        if (gVar == null) {
            return false;
        }
        return gVar.a(this.f3916g, view, accessibilityEvent);
    }
}
