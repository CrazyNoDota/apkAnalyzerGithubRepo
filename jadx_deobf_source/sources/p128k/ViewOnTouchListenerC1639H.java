package p128k;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: k.H */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC1639H implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC1640I f4484a;

    public ViewOnTouchListenerC1639H(AbstractC1640I abstractC1640I) {
        this.f4484a = abstractC1640I;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C1691r c1691r;
        int action = motionEvent.getAction();
        int x2 = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        AbstractC1640I abstractC1640I = this.f4484a;
        if (action == 0 && (c1691r = abstractC1640I.f4487A) != null && c1691r.isShowing() && x2 >= 0 && x2 < abstractC1640I.f4487A.getWidth() && y2 >= 0 && y2 < abstractC1640I.f4487A.getHeight()) {
            abstractC1640I.f4505w.postDelayed(abstractC1640I.f4501s, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        abstractC1640I.f4505w.removeCallbacks(abstractC1640I.f4501s);
        return false;
    }
}
