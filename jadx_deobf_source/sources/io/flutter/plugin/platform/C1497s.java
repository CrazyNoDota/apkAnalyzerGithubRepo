package io.flutter.plugin.platform;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import io.flutter.view.C1512g;

/* JADX INFO: renamed from: io.flutter.plugin.platform.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1497s extends FrameLayout {

    /* JADX INFO: renamed from: f */
    public final C1479a f4095f;

    /* JADX INFO: renamed from: g */
    public final View f4096g;

    public C1497s(Context context, C1479a c1479a, View view) {
        super(context);
        this.f4095f = c1479a;
        this.f4096g = view;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C1512g c1512g = this.f4095f.f4022a;
        if (c1512g == null) {
            return false;
        }
        return c1512g.m3224a(this.f4096g, view, accessibilityEvent);
    }
}
