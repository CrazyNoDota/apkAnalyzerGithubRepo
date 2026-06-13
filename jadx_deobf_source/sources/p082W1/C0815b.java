package p082W1;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import java.util.Iterator;
import p066R1.C0654a;

/* JADX INFO: renamed from: W1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0815b extends FrameLayout {

    /* JADX INFO: renamed from: f */
    public FlutterMutatorsStack f2013f;

    /* JADX INFO: renamed from: g */
    public final float f2014g;

    /* JADX INFO: renamed from: h */
    public int f2015h;

    /* JADX INFO: renamed from: i */
    public int f2016i;

    /* JADX INFO: renamed from: j */
    public int f2017j;

    /* JADX INFO: renamed from: k */
    public int f2018k;

    /* JADX INFO: renamed from: l */
    public final C0654a f2019l;

    /* JADX INFO: renamed from: m */
    public final Paint f2020m;

    /* JADX INFO: renamed from: n */
    public ViewTreeObserverOnGlobalFocusChangeListenerC0814a f2021n;

    public C0815b(Activity activity, float f2, C0654a c0654a) {
        super(activity, null);
        this.f2014g = f2;
        this.f2019l = c0654a;
        this.f2020m = new Paint();
    }

    private Matrix getPlatformViewMatrix() {
        Matrix matrix = new Matrix(this.f2013f.getFinalMatrix());
        float f2 = this.f2014g;
        matrix.preScale(1.0f / f2, 1.0f / f2);
        matrix.postTranslate(-this.f2015h, -this.f2016i);
        return matrix;
    }

    /* JADX INFO: renamed from: a */
    public final void m1510a() {
        ViewTreeObserverOnGlobalFocusChangeListenerC0814a viewTreeObserverOnGlobalFocusChangeListenerC0814a;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive() || (viewTreeObserverOnGlobalFocusChangeListenerC0814a = this.f2021n) == null) {
            return;
        }
        this.f2021n = null;
        viewTreeObserver.removeOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC0814a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.concat(getPlatformViewMatrix());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        Iterator<Path> it = this.f2013f.getFinalClippingPaths().iterator();
        while (it.hasNext()) {
            Path path = new Path(it.next());
            path.offset(-this.f2015h, -this.f2016i);
            canvas.clipPath(path);
        }
        int finalOpacity = (int) (this.f2013f.getFinalOpacity() * 255.0f);
        Paint paint = this.f2020m;
        if (paint.getAlpha() != finalOpacity) {
            paint.setAlpha((int) (this.f2013f.getFinalOpacity() * 255.0f));
            setLayerType(2, paint);
        }
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0654a c0654a = this.f2019l;
        if (c0654a == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i3 = this.f2015h;
            this.f2017j = i3;
            int i4 = this.f2016i;
            this.f2018k = i4;
            matrix.postTranslate(i3, i4);
        } else if (action != 2) {
            matrix.postTranslate(this.f2015h, this.f2016i);
        } else {
            matrix.postTranslate(this.f2017j, this.f2018k);
            this.f2017j = this.f2015h;
            this.f2018k = this.f2016i;
        }
        c0654a.m1219d(motionEvent, matrix);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getImportantForAccessibility() != 4) {
            return super.requestSendAccessibilityEvent(view, accessibilityEvent);
        }
        return false;
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        m1510a();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && this.f2021n == null) {
            ViewTreeObserverOnGlobalFocusChangeListenerC0814a viewTreeObserverOnGlobalFocusChangeListenerC0814a = new ViewTreeObserverOnGlobalFocusChangeListenerC0814a(onFocusChangeListener, this);
            this.f2021n = viewTreeObserverOnGlobalFocusChangeListenerC0814a;
            viewTreeObserver.addOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC0814a);
        }
    }
}
