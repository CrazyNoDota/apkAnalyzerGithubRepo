package r;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: renamed from: r.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC0656e extends Activity implements androidx.lifecycle.k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.m f5289f = new androidx.lifecycle.m(this);

    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    @Override // android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r12) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.AbstractActivityC0656e.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        A2.i.e(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        A2.i.d(decorView, "window.decorView");
        if (M0.a.k(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i3 = androidx.lifecycle.w.f2587g;
        androidx.lifecycle.u.b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        A2.i.e(bundle, "outState");
        androidx.lifecycle.f fVar = androidx.lifecycle.f.f2546h;
        androidx.lifecycle.m mVar = this.f5289f;
        mVar.d("setCurrentState");
        mVar.f(fVar);
        super.onSaveInstanceState(bundle);
    }
}
