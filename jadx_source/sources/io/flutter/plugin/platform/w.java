package io.flutter.plugin.platform;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class w implements io.flutter.view.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f3924a;

    public w(x xVar) {
        this.f3924a = xVar;
    }

    @Override // io.flutter.view.n
    public final void onTrimMemory(int i3) {
        if (i3 != 80 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.f3924a.f3930k = true;
    }
}
