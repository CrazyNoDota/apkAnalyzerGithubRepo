package W1;

import R1.C0096a;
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

/* JADX INFO: loaded from: classes.dex */
public final class b extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FlutterMutatorsStack f1922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f1923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1927k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0096a f1928l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint f1929m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f1930n;

    public b(Activity activity, float f2, C0096a c0096a) {
        super(activity, null);
        this.f1923g = f2;
        this.f1928l = c0096a;
        this.f1929m = new Paint();
    }

    private Matrix getPlatformViewMatrix() {
        Matrix matrix = new Matrix(this.f1922f.getFinalMatrix());
        float f2 = this.f1923g;
        matrix.preScale(1.0f / f2, 1.0f / f2);
        matrix.postTranslate(-this.f1924h, -this.f1925i);
        return matrix;
    }

    public final void a() {
        a aVar;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive() || (aVar = this.f1930n) == null) {
            return;
        }
        this.f1930n = null;
        viewTreeObserver.removeOnGlobalFocusChangeListener(aVar);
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
        Iterator<Path> it = this.f1922f.getFinalClippingPaths().iterator();
        while (it.hasNext()) {
            Path path = new Path(it.next());
            path.offset(-this.f1924h, -this.f1925i);
            canvas.clipPath(path);
        }
        int finalOpacity = (int) (this.f1922f.getFinalOpacity() * 255.0f);
        Paint paint = this.f1929m;
        if (paint.getAlpha() != finalOpacity) {
            paint.setAlpha((int) (this.f1922f.getFinalOpacity() * 255.0f));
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
        C0096a c0096a = this.f1928l;
        if (c0096a == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i3 = this.f1924h;
            this.f1926j = i3;
            int i4 = this.f1925i;
            this.f1927k = i4;
            matrix.postTranslate(i3, i4);
        } else if (action != 2) {
            matrix.postTranslate(this.f1924h, this.f1925i);
        } else {
            matrix.postTranslate(this.f1926j, this.f1927k);
            this.f1926j = this.f1924h;
            this.f1927k = this.f1925i;
        }
        c0096a.d(motionEvent, matrix);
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
        a();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && this.f1930n == null) {
            a aVar = new a(onFocusChangeListener, this);
            this.f1930n = aVar;
            viewTreeObserver.addOnGlobalFocusChangeListener(aVar);
        }
    }
}
