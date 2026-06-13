package io.flutter.plugin.platform;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e implements View.OnSystemUiVisibilityChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f3849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f3850b;

    public e(f fVar, View view) {
        this.f3850b = fVar;
        this.f3849a = view;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(final int i3) {
        this.f3849a.post(new Runnable() { // from class: io.flutter.plugin.platform.d
            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3 & 4;
                f fVar = this.f3847f.f3850b;
                if (i4 == 0) {
                    z1.g gVar = fVar.f3852b;
                    gVar.getClass();
                    ((C0.d) gVar.f5612g).G("SystemChrome.systemUIChange", Arrays.asList(Boolean.TRUE), null);
                    return;
                }
                z1.g gVar2 = fVar.f3852b;
                gVar2.getClass();
                ((C0.d) gVar2.f5612g).G("SystemChrome.systemUIChange", Arrays.asList(Boolean.FALSE), null);
            }
        });
    }
}
