package k;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class H implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f4286a;

    public H(I i3) {
        this.f4286a = i3;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        r rVar;
        int action = motionEvent.getAction();
        int x2 = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        I i3 = this.f4286a;
        if (action == 0 && (rVar = i3.f4289A) != null && rVar.isShowing() && x2 >= 0 && x2 < i3.f4289A.getWidth() && y2 >= 0 && y2 < i3.f4289A.getHeight()) {
            i3.w.postDelayed(i3.f4303s, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        i3.w.removeCallbacks(i3.f4303s);
        return false;
    }
}
