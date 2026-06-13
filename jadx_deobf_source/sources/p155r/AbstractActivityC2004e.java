package p155r;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.AbstractC0984u;
import androidx.lifecycle.C0976m;
import androidx.lifecycle.EnumC0969f;
import androidx.lifecycle.FragmentC0986w;
import androidx.lifecycle.InterfaceC0974k;
import p003A2.AbstractC0011i;
import p046M0.AbstractC0511a;

/* JADX INFO: renamed from: r.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC2004e extends Activity implements InterfaceC0974k {

    /* JADX INFO: renamed from: f */
    public final C0976m f5536f = new C0976m(this);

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
        throw new UnsupportedOperationException("Method not decompiled: p155r.AbstractActivityC2004e.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        AbstractC0011i.m26e(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        AbstractC0011i.m25d(decorView, "window.decorView");
        if (AbstractC0511a.m1028k(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i3 = FragmentC0986w.f2714g;
        AbstractC0984u.m2134b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        AbstractC0011i.m26e(bundle, "outState");
        EnumC0969f enumC0969f = EnumC0969f.f2671h;
        C0976m c0976m = this.f5536f;
        c0976m.m2121d("setCurrentState");
        c0976m.m2123f(enumC0969f);
        super.onSaveInstanceState(bundle);
    }
}
