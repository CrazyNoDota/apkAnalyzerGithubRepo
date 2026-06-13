package p066R1;

import android.util.Log;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p009C0.C0098d;
import p040K1.C0448c;
import p069S1.C0704c;

/* JADX INFO: renamed from: R1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0656c implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractActivityC0657d f1544a;

    public C0656c(AbstractActivityC0657d abstractActivityC0657d) {
        this.f1544a = abstractActivityC0657d;
    }

    public final void onBackCancelled() {
        AbstractActivityC0657d abstractActivityC0657d = this.f1544a;
        if (abstractActivityC0657d.m1229m("cancelBackGesture")) {
            C0660g c0660g = abstractActivityC0657d.f1547g;
            c0660g.m1233c();
            C0704c c0704c = c0660g.f1555b;
            if (c0704c != null) {
                ((C0098d) c0704c.f1700j.f1015g).m416G("cancelBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked cancelBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackInvoked() {
        AbstractActivityC0657d abstractActivityC0657d = this.f1544a;
        if (abstractActivityC0657d.m1229m("commitBackGesture")) {
            C0660g c0660g = abstractActivityC0657d.f1547g;
            c0660g.m1233c();
            C0704c c0704c = c0660g.f1555b;
            if (c0704c != null) {
                ((C0098d) c0704c.f1700j.f1015g).m416G("commitBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked commitBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractActivityC0657d abstractActivityC0657d = this.f1544a;
        if (abstractActivityC0657d.m1229m("updateBackGestureProgress")) {
            C0660g c0660g = abstractActivityC0657d.f1547g;
            c0660g.m1233c();
            C0704c c0704c = c0660g.f1555b;
            if (c0704c == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked updateBackGestureProgress() before FlutterFragment was attached to an Activity.");
                return;
            }
            C0448c c0448c = c0704c.f1700j;
            c0448c.getClass();
            ((C0098d) c0448c.f1015g).m416G("updateBackGestureProgress", C0448c.m916v(backEvent), null);
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractActivityC0657d abstractActivityC0657d = this.f1544a;
        if (abstractActivityC0657d.m1229m("startBackGesture")) {
            C0660g c0660g = abstractActivityC0657d.f1547g;
            c0660g.m1233c();
            C0704c c0704c = c0660g.f1555b;
            if (c0704c == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked startBackGesture() before FlutterFragment was attached to an Activity.");
                return;
            }
            C0448c c0448c = c0704c.f1700j;
            c0448c.getClass();
            ((C0098d) c0448c.f1015g).m416G("startBackGesture", C0448c.m916v(backEvent), null);
        }
    }
}
