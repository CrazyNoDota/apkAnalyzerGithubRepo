package k;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import j.ViewOnTouchListenerC0401a;

/* JADX INFO: loaded from: classes.dex */
public final class B implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ViewOnTouchListenerC0401a f4263g;

    public /* synthetic */ B(ViewOnTouchListenerC0401a viewOnTouchListenerC0401a, int i3) {
        this.f4262f = i3;
        this.f4263g = viewOnTouchListenerC0401a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4262f) {
            case 0:
                ViewParent parent = this.f4263g.f4080d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                ViewOnTouchListenerC0401a viewOnTouchListenerC0401a = this.f4263g;
                viewOnTouchListenerC0401a.a();
                View view = viewOnTouchListenerC0401a.f4080d;
                if (view.isEnabled() && !view.isLongClickable() && viewOnTouchListenerC0401a.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    viewOnTouchListenerC0401a.f4082g = true;
                    break;
                }
                break;
        }
    }
}
