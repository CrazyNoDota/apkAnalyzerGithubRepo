package p128k;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import p124j.ViewOnTouchListenerC1524a;

/* JADX INFO: renamed from: k.B */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1633B implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f4460f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ViewOnTouchListenerC1524a f4461g;

    public /* synthetic */ RunnableC1633B(ViewOnTouchListenerC1524a viewOnTouchListenerC1524a, int i3) {
        this.f4460f = i3;
        this.f4461g = viewOnTouchListenerC1524a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4460f) {
            case 0:
                ViewParent parent = this.f4461g.f4269d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                ViewOnTouchListenerC1524a viewOnTouchListenerC1524a = this.f4461g;
                viewOnTouchListenerC1524a.m3239a();
                View view = viewOnTouchListenerC1524a.f4269d;
                if (view.isEnabled() && !view.isLongClickable() && viewOnTouchListenerC1524a.m3241c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    viewOnTouchListenerC1524a.f4272g = true;
                    break;
                }
                break;
        }
    }
}
