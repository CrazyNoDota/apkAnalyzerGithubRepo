package k;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kz.oigroup.sapar.R;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static r0 f4445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static r0 f4446k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f4447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f4448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f4450d = new q0(this, 0);
    public final q0 e = new q0(this, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s0 f4453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4454i;

    public r0(View view, CharSequence charSequence) {
        this.f4447a = view;
        this.f4448b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = B.F.f30a;
        this.f4449c = Build.VERSION.SDK_INT >= 28 ? B.D.a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f4451f = Integer.MAX_VALUE;
        this.f4452g = Integer.MAX_VALUE;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(r0 r0Var) {
        r0 r0Var2 = f4445j;
        if (r0Var2 != null) {
            r0Var2.f4447a.removeCallbacks(r0Var2.f4450d);
        }
        f4445j = r0Var;
        if (r0Var != null) {
            r0Var.f4447a.postDelayed(r0Var.f4450d, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        r0 r0Var = f4446k;
        View view = this.f4447a;
        if (r0Var == this) {
            f4446k = null;
            s0 s0Var = this.f4453h;
            if (s0Var != null) {
                View view2 = (View) s0Var.f4468g;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) s0Var.f4467f).getSystemService("window")).removeView(view2);
                }
                this.f4453h = null;
                this.f4451f = Integer.MAX_VALUE;
                this.f4452g = Integer.MAX_VALUE;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f4445j == this) {
            b(null);
        }
        view.removeCallbacks(this.e);
    }

    public final void c(boolean z3) {
        int height;
        int i3;
        String str;
        int i4;
        String str2;
        long longPressTimeout;
        long j3;
        long j4;
        Field field = B.B.f28a;
        View view = this.f4447a;
        if (view.isAttachedToWindow()) {
            b(null);
            r0 r0Var = f4446k;
            if (r0Var != null) {
                r0Var.a();
            }
            f4446k = this;
            this.f4454i = z3;
            Context context = view.getContext();
            s0 s0Var = new s0();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            s0Var.f4470i = layoutParams;
            s0Var.f4471j = new Rect();
            s0Var.f4472k = new int[2];
            s0Var.f4473l = new int[2];
            s0Var.f4467f = context;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
            s0Var.f4468g = viewInflate;
            s0Var.f4469h = (TextView) viewInflate.findViewById(R.id.message);
            layoutParams.setTitle(s0.class.getSimpleName());
            layoutParams.packageName = context.getPackageName();
            layoutParams.type = 1002;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
            layoutParams.flags = 24;
            this.f4453h = s0Var;
            int width = this.f4451f;
            int i5 = this.f4452g;
            boolean z4 = this.f4454i;
            View view2 = (View) s0Var.f4468g;
            ViewParent parent = view2.getParent();
            Context context2 = (Context) s0Var.f4467f;
            if (parent != null && view2.getParent() != null) {
                ((WindowManager) context2.getSystemService("window")).removeView(view2);
            }
            ((TextView) s0Var.f4469h).setText(this.f4448b);
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) s0Var.f4470i;
            layoutParams2.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context2.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i5 + dimensionPixelOffset2;
                i3 = i5 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i3 = 0;
            }
            layoutParams2.gravity = 49;
            int dimensionPixelOffset3 = context2.getResources().getDimensionPixelOffset(z4 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams3 = rootView.getLayoutParams();
            if (!(layoutParams3 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams3).type != 2) {
                Context context3 = view.getContext();
                while (true) {
                    if (!(context3 instanceof ContextWrapper)) {
                        break;
                    }
                    if (context3 instanceof Activity) {
                        rootView = ((Activity) context3).getWindow().getDecorView();
                        break;
                    }
                    context3 = ((ContextWrapper) context3).getBaseContext();
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                str2 = "window";
            } else {
                Rect rect = (Rect) s0Var.f4471j;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    str = "window";
                    i4 = 0;
                } else {
                    Resources resources = context2.getResources();
                    str = "window";
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i4 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = (int[]) s0Var.f4473l;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = (int[]) s0Var.f4472k;
                view.getLocationOnScreen(iArr2);
                int i6 = iArr2[i4] - iArr[i4];
                iArr2[i4] = i6;
                iArr2[1] = iArr2[1] - iArr[1];
                layoutParams2.x = (i6 + width) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, i4);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i7 = iArr2[1];
                int i8 = ((i3 + i7) - dimensionPixelOffset3) - measuredHeight;
                int i9 = i7 + height + dimensionPixelOffset3;
                if (z4) {
                    if (i8 >= 0) {
                        layoutParams2.y = i8;
                    } else {
                        layoutParams2.y = i9;
                    }
                } else if (measuredHeight + i9 <= rect.height()) {
                    layoutParams2.y = i9;
                } else {
                    layoutParams2.y = i8;
                }
                str2 = str;
            }
            ((WindowManager) context2.getSystemService(str2)).addView(view2, layoutParams2);
            view.addOnAttachStateChangeListener(this);
            if (this.f4454i) {
                j4 = 2500;
            } else {
                if ((view.getWindowSystemUiVisibility() & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j3 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j3 = 15000;
                }
                j4 = j3 - longPressTimeout;
            }
            q0 q0Var = this.e;
            view.removeCallbacks(q0Var);
            view.postDelayed(q0Var, j4);
        }
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f4453h != null && this.f4454i) {
            return false;
        }
        View view2 = this.f4447a;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.f4451f = Integer.MAX_VALUE;
                this.f4452g = Integer.MAX_VALUE;
                a();
            }
        } else if (view2.isEnabled() && this.f4453h == null) {
            int x2 = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            int iAbs = Math.abs(x2 - this.f4451f);
            int i3 = this.f4449c;
            if (iAbs > i3 || Math.abs(y2 - this.f4452g) > i3) {
                this.f4451f = x2;
                this.f4452g = y2;
                b(this);
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f4451f = view.getWidth() / 2;
        this.f4452g = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
