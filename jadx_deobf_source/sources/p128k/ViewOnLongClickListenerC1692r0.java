package p128k;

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
import p004B.AbstractC0024B;
import p004B.AbstractC0026D;
import p004B.AbstractC0028F;

/* JADX INFO: renamed from: k.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnLongClickListenerC1692r0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: j */
    public static ViewOnLongClickListenerC1692r0 f4654j;

    /* JADX INFO: renamed from: k */
    public static ViewOnLongClickListenerC1692r0 f4655k;

    /* JADX INFO: renamed from: a */
    public final View f4656a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f4657b;

    /* JADX INFO: renamed from: c */
    public final int f4658c;

    /* JADX INFO: renamed from: d */
    public final RunnableC1690q0 f4659d = new RunnableC1690q0(this, 0);

    /* JADX INFO: renamed from: e */
    public final RunnableC1690q0 f4660e = new RunnableC1690q0(this, 1);

    /* JADX INFO: renamed from: f */
    public int f4661f;

    /* JADX INFO: renamed from: g */
    public int f4662g;

    /* JADX INFO: renamed from: h */
    public C1694s0 f4663h;

    /* JADX INFO: renamed from: i */
    public boolean f4664i;

    public ViewOnLongClickListenerC1692r0(View view, CharSequence charSequence) {
        this.f4656a = view;
        this.f4657b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = AbstractC0028F.f30a;
        this.f4658c = Build.VERSION.SDK_INT >= 28 ? AbstractC0026D.m42a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f4661f = Integer.MAX_VALUE;
        this.f4662g = Integer.MAX_VALUE;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* JADX INFO: renamed from: b */
    public static void m3583b(ViewOnLongClickListenerC1692r0 viewOnLongClickListenerC1692r0) {
        ViewOnLongClickListenerC1692r0 viewOnLongClickListenerC1692r02 = f4654j;
        if (viewOnLongClickListenerC1692r02 != null) {
            viewOnLongClickListenerC1692r02.f4656a.removeCallbacks(viewOnLongClickListenerC1692r02.f4659d);
        }
        f4654j = viewOnLongClickListenerC1692r0;
        if (viewOnLongClickListenerC1692r0 != null) {
            viewOnLongClickListenerC1692r0.f4656a.postDelayed(viewOnLongClickListenerC1692r0.f4659d, ViewConfiguration.getLongPressTimeout());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3584a() {
        ViewOnLongClickListenerC1692r0 viewOnLongClickListenerC1692r0 = f4655k;
        View view = this.f4656a;
        if (viewOnLongClickListenerC1692r0 == this) {
            f4655k = null;
            C1694s0 c1694s0 = this.f4663h;
            if (c1694s0 != null) {
                View view2 = (View) c1694s0.f4679g;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) c1694s0.f4678f).getSystemService("window")).removeView(view2);
                }
                this.f4663h = null;
                this.f4661f = Integer.MAX_VALUE;
                this.f4662g = Integer.MAX_VALUE;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f4654j == this) {
            m3583b(null);
        }
        view.removeCallbacks(this.f4660e);
    }

    /* JADX INFO: renamed from: c */
    public final void m3585c(boolean z3) {
        int height;
        int i3;
        String str;
        int i4;
        String str2;
        long longPressTimeout;
        long j3;
        long j4;
        Field field = AbstractC0024B.f28a;
        View view = this.f4656a;
        if (view.isAttachedToWindow()) {
            m3583b(null);
            ViewOnLongClickListenerC1692r0 viewOnLongClickListenerC1692r0 = f4655k;
            if (viewOnLongClickListenerC1692r0 != null) {
                viewOnLongClickListenerC1692r0.m3584a();
            }
            f4655k = this;
            this.f4664i = z3;
            Context context = view.getContext();
            C1694s0 c1694s0 = new C1694s0();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            c1694s0.f4681i = layoutParams;
            c1694s0.f4682j = new Rect();
            c1694s0.f4683k = new int[2];
            c1694s0.f4684l = new int[2];
            c1694s0.f4678f = context;
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
            c1694s0.f4679g = viewInflate;
            c1694s0.f4680h = (TextView) viewInflate.findViewById(R.id.message);
            layoutParams.setTitle(C1694s0.class.getSimpleName());
            layoutParams.packageName = context.getPackageName();
            layoutParams.type = 1002;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
            layoutParams.flags = 24;
            this.f4663h = c1694s0;
            int width = this.f4661f;
            int i5 = this.f4662g;
            boolean z4 = this.f4664i;
            View view2 = (View) c1694s0.f4679g;
            ViewParent parent = view2.getParent();
            Context context2 = (Context) c1694s0.f4678f;
            if (parent != null && view2.getParent() != null) {
                ((WindowManager) context2.getSystemService("window")).removeView(view2);
            }
            ((TextView) c1694s0.f4680h).setText(this.f4657b);
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) c1694s0.f4681i;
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
                Rect rect = (Rect) c1694s0.f4682j;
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
                int[] iArr = (int[]) c1694s0.f4684l;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = (int[]) c1694s0.f4683k;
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
            if (this.f4664i) {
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
            RunnableC1690q0 runnableC1690q0 = this.f4660e;
            view.removeCallbacks(runnableC1690q0);
            view.postDelayed(runnableC1690q0, j4);
        }
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f4663h != null && this.f4664i) {
            return false;
        }
        View view2 = this.f4656a;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.f4661f = Integer.MAX_VALUE;
                this.f4662g = Integer.MAX_VALUE;
                m3584a();
            }
        } else if (view2.isEnabled() && this.f4663h == null) {
            int x2 = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            int iAbs = Math.abs(x2 - this.f4661f);
            int i3 = this.f4658c;
            if (iAbs > i3 || Math.abs(y2 - this.f4662g) > i3) {
                this.f4661f = x2;
                this.f4662g = y2;
                m3583b(this);
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f4661f = view.getWidth() / 2;
        this.f4662g = view.getHeight() / 2;
        m3585c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        m3584a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
