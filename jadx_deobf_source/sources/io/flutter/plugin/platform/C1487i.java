package io.flutter.plugin.platform;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import p066R1.C0654a;
import p082W1.ViewTreeObserverOnGlobalFocusChangeListenerC0814a;

/* JADX INFO: renamed from: io.flutter.plugin.platform.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1487i extends FrameLayout {

    /* JADX INFO: renamed from: f */
    public int f4034f;

    /* JADX INFO: renamed from: g */
    public int f4035g;

    /* JADX INFO: renamed from: h */
    public int f4036h;

    /* JADX INFO: renamed from: i */
    public int f4037i;

    /* JADX INFO: renamed from: j */
    public C0654a f4038j;

    /* JADX INFO: renamed from: k */
    public InterfaceC1486h f4039k;

    /* JADX INFO: renamed from: l */
    public ViewTreeObserverOnGlobalFocusChangeListenerC0814a f4040l;

    public C1487i(Activity activity) {
        super(activity);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        InterfaceC1486h interfaceC1486h = this.f4039k;
        if (interfaceC1486h == null) {
            super.draw(canvas);
            Log.e("PlatformViewWrapper", "Platform view cannot be composed without a RenderTarget.");
            return;
        }
        Surface surface = interfaceC1486h.getSurface();
        if (!surface.isValid()) {
            Log.e("PlatformViewWrapper", "Platform view cannot be composed without a valid RenderTarget surface.");
            return;
        }
        Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
        if (canvasLockHardwareCanvas == null) {
            invalidate();
            return;
        }
        try {
            canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            super.draw(canvasLockHardwareCanvas);
        } finally {
            this.f4039k.scheduleFrame();
            surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
        }
    }

    public ViewTreeObserver.OnGlobalFocusChangeListener getActiveFocusListener() {
        return this.f4040l;
    }

    public int getRenderTargetHeight() {
        InterfaceC1486h interfaceC1486h = this.f4039k;
        if (interfaceC1486h != null) {
            return interfaceC1486h.getHeight();
        }
        return 0;
    }

    public int getRenderTargetWidth() {
        InterfaceC1486h interfaceC1486h = this.f4039k;
        if (interfaceC1486h != null) {
            return interfaceC1486h.getWidth();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        invalidate();
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f4038j == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i3 = this.f4036h;
            this.f4034f = i3;
            int i4 = this.f4037i;
            this.f4035g = i4;
            matrix.postTranslate(i3, i4);
        } else if (action != 2) {
            matrix.postTranslate(this.f4036h, this.f4037i);
        } else {
            matrix.postTranslate(this.f4034f, this.f4035g);
            this.f4034f = this.f4036h;
            this.f4035g = this.f4037i;
        }
        this.f4038j.m1219d(motionEvent, matrix);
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

    public void setLayoutParams(FrameLayout.LayoutParams layoutParams) {
        setLayoutParams((ViewGroup.LayoutParams) layoutParams);
        this.f4036h = layoutParams.leftMargin;
        this.f4037i = layoutParams.topMargin;
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        ViewTreeObserverOnGlobalFocusChangeListenerC0814a viewTreeObserverOnGlobalFocusChangeListenerC0814a;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && (viewTreeObserverOnGlobalFocusChangeListenerC0814a = this.f4040l) != null) {
            this.f4040l = null;
            viewTreeObserver.removeOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC0814a);
        }
        ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
        if (viewTreeObserver2.isAlive() && this.f4040l == null) {
            ViewTreeObserverOnGlobalFocusChangeListenerC0814a viewTreeObserverOnGlobalFocusChangeListenerC0814a2 = new ViewTreeObserverOnGlobalFocusChangeListenerC0814a(this, onFocusChangeListener);
            this.f4040l = viewTreeObserverOnGlobalFocusChangeListenerC0814a2;
            viewTreeObserver2.addOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC0814a2);
        }
    }

    public void setTouchProcessor(C0654a c0654a) {
        this.f4038j = c0654a;
    }
}
