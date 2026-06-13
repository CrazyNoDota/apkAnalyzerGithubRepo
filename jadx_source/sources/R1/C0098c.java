package R1;

import android.util.Log;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: renamed from: R1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0098c implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0099d f1480a;

    public C0098c(AbstractActivityC0099d abstractActivityC0099d) {
        this.f1480a = abstractActivityC0099d;
    }

    public final void onBackCancelled() {
        AbstractActivityC0099d abstractActivityC0099d = this.f1480a;
        if (abstractActivityC0099d.m("cancelBackGesture")) {
            g gVar = abstractActivityC0099d.f1483g;
            gVar.c();
            S1.c cVar = gVar.f1491b;
            if (cVar != null) {
                ((C0.d) cVar.f1629j.f970g).G("cancelBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked cancelBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackInvoked() {
        AbstractActivityC0099d abstractActivityC0099d = this.f1480a;
        if (abstractActivityC0099d.m("commitBackGesture")) {
            g gVar = abstractActivityC0099d.f1483g;
            gVar.c();
            S1.c cVar = gVar.f1491b;
            if (cVar != null) {
                ((C0.d) cVar.f1629j.f970g).G("commitBackGesture", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked commitBackGesture() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractActivityC0099d abstractActivityC0099d = this.f1480a;
        if (abstractActivityC0099d.m("updateBackGestureProgress")) {
            g gVar = abstractActivityC0099d.f1483g;
            gVar.c();
            S1.c cVar = gVar.f1491b;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked updateBackGestureProgress() before FlutterFragment was attached to an Activity.");
                return;
            }
            K1.c cVar2 = cVar.f1629j;
            cVar2.getClass();
            ((C0.d) cVar2.f970g).G("updateBackGestureProgress", K1.c.v(backEvent), null);
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractActivityC0099d abstractActivityC0099d = this.f1480a;
        if (abstractActivityC0099d.m("startBackGesture")) {
            g gVar = abstractActivityC0099d.f1483g;
            gVar.c();
            S1.c cVar = gVar.f1491b;
            if (cVar == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked startBackGesture() before FlutterFragment was attached to an Activity.");
                return;
            }
            K1.c cVar2 = cVar.f1629j;
            cVar2.getClass();
            ((C0.d) cVar2.f970g).G("startBackGesture", K1.c.v(backEvent), null);
        }
    }
}
