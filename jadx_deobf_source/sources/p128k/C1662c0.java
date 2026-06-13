package p128k;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: k.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1662c0 extends TouchDelegate {

    /* JADX INFO: renamed from: a */
    public final View f4546a;

    /* JADX INFO: renamed from: b */
    public final Rect f4547b;

    /* JADX INFO: renamed from: c */
    public final Rect f4548c;

    /* JADX INFO: renamed from: d */
    public final Rect f4549d;

    /* JADX INFO: renamed from: e */
    public final int f4550e;

    /* JADX INFO: renamed from: f */
    public boolean f4551f;

    public C1662c0(Rect rect, Rect rect2, View view) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.f4550e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f4547b = rect3;
        Rect rect4 = new Rect();
        this.f4549d = rect4;
        Rect rect5 = new Rect();
        this.f4548c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i3 = -scaledTouchSlop;
        rect4.inset(i3, i3);
        rect5.set(rect2);
        this.f4546a = view;
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        boolean z4;
        int x2 = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z5 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z4 = this.f4551f;
                if (z4 && !this.f4549d.contains(x2, y2)) {
                    z5 = z4;
                    z3 = false;
                }
            } else {
                if (action == 3) {
                    z4 = this.f4551f;
                    this.f4551f = false;
                }
                z3 = true;
                z5 = false;
            }
            z5 = z4;
            z3 = true;
        } else if (this.f4547b.contains(x2, y2)) {
            this.f4551f = true;
            z3 = true;
        } else {
            z3 = true;
            z5 = false;
        }
        if (!z5) {
            return false;
        }
        Rect rect = this.f4548c;
        View view = this.f4546a;
        if (!z3 || rect.contains(x2, y2)) {
            motionEvent.setLocation(x2 - rect.left, y2 - rect.top);
        } else {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
