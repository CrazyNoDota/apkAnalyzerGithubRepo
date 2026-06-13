package io.flutter.plugin.platform;

import android.os.Build;
import io.flutter.view.InterfaceC1519n;

/* JADX INFO: renamed from: io.flutter.plugin.platform.w */
/* JADX INFO: loaded from: classes.dex */
public final class C1501w implements InterfaceC1519n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1502x f4104a;

    public C1501w(C1502x c1502x) {
        this.f4104a = c1502x;
    }

    @Override // io.flutter.view.InterfaceC1519n
    public final void onTrimMemory(int i3) {
        if (i3 != 80 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.f4104a.f4110k = true;
    }
}
