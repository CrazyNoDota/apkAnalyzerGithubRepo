package k;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends TouchDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f4345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f4346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f4347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f4348d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4349f;

    public c0(Rect rect, Rect rect2, View view) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f4346b = rect3;
        Rect rect4 = new Rect();
        this.f4348d = rect4;
        Rect rect5 = new Rect();
        this.f4347c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i3 = -scaledTouchSlop;
        rect4.inset(i3, i3);
        rect5.set(rect2);
        this.f4345a = view;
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
                z4 = this.f4349f;
                if (z4 && !this.f4348d.contains(x2, y2)) {
                    z5 = z4;
                    z3 = false;
                }
            } else {
                if (action == 3) {
                    z4 = this.f4349f;
                    this.f4349f = false;
                }
                z3 = true;
                z5 = false;
            }
            z5 = z4;
            z3 = true;
        } else if (this.f4346b.contains(x2, y2)) {
            this.f4349f = true;
            z3 = true;
        } else {
            z3 = true;
            z5 = false;
        }
        if (!z5) {
            return false;
        }
        Rect rect = this.f4347c;
        View view = this.f4345a;
        if (!z3 || rect.contains(x2, y2)) {
            motionEvent.setLocation(x2 - rect.left, y2 - rect.top);
        } else {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
