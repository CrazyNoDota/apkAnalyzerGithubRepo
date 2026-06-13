package io.flutter.plugin.platform;

import android.view.View;
import java.util.Arrays;
import p009C0.C0098d;
import p183z1.C2186g;

/* JADX INFO: renamed from: io.flutter.plugin.platform.e */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnSystemUiVisibilityChangeListenerC1483e implements View.OnSystemUiVisibilityChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f4027a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1484f f4028b;

    public ViewOnSystemUiVisibilityChangeListenerC1483e(C1484f c1484f, View view) {
        this.f4028b = c1484f;
        this.f4027a = view;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(final int i3) {
        this.f4027a.post(new Runnable() { // from class: io.flutter.plugin.platform.d
            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3 & 4;
                C1484f c1484f = this.f4025f.f4028b;
                if (i4 == 0) {
                    C2186g c2186g = c1484f.f4030b;
                    c2186g.getClass();
                    ((C0098d) c2186g.f5876g).m416G("SystemChrome.systemUIChange", Arrays.asList(Boolean.TRUE), null);
                    return;
                }
                C2186g c2186g2 = c1484f.f4030b;
                c2186g2.getClass();
                ((C0098d) c2186g2.f5876g).m416G("SystemChrome.systemUIChange", Arrays.asList(Boolean.FALSE), null);
            }
        });
    }
}
