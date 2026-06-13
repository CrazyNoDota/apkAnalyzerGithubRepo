package io.flutter.plugin.platform;

import android.app.Presentation;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
class SingleViewPresentation extends Presentation {
    private static final String TAG = "PlatformViewsController";
    private final C1479a accessibilityEventsDelegate;
    private FrameLayout container;
    private final View.OnFocusChangeListener focusChangeListener;
    private final Context outerContext;
    private C1497s rootView;
    private boolean startFocused;
    private final C1500v state;
    private int viewId;

    public SingleViewPresentation(Context context, Display display, InterfaceC1485g interfaceC1485g, C1479a c1479a, int i3, View.OnFocusChangeListener onFocusChangeListener) {
        super(new C1498t(context, null), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = c1479a;
        this.viewId = i3;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        C1500v c1500v = new C1500v();
        this.state = c1500v;
        c1500v.f4101a = interfaceC1485g;
        getWindow().setFlags(8, 8);
        getWindow().setType(2030);
    }

    public C1500v detachState() {
        FrameLayout frameLayout = this.container;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        C1497s c1497s = this.rootView;
        if (c1497s != null) {
            c1497s.removeAllViews();
        }
        return this.state;
    }

    public InterfaceC1485g getView() {
        return this.state.f4101a;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        C1500v c1500v = this.state;
        if (c1500v.f4103c == null) {
            c1500v.f4103c = new C1496r(getContext());
        }
        if (this.state.f4102b == null) {
            WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
            C1500v c1500v2 = this.state;
            c1500v2.f4102b = new WindowManagerC1478D(windowManager, c1500v2.f4103c);
        }
        this.container = new FrameLayout(getContext());
        C1499u c1499u = new C1499u(getContext(), this.state.f4102b, this.outerContext);
        View view = this.state.f4101a.getView();
        if (view.getContext() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) view.getContext()).setBaseContext(c1499u);
        } else {
            Log.w(TAG, "Unexpected platform view context for view ID " + this.viewId + "; some functionality may not work correctly. When constructing a platform view in the factory, ensure that the view returned from PlatformViewFactory#create returns the provided context from getContext(). If you are unable to associate the view with that context, consider using Hybrid Composition instead.");
        }
        this.container.addView(view);
        C1497s c1497s = new C1497s(getContext(), this.accessibilityEventsDelegate, view);
        this.rootView = c1497s;
        c1497s.addView(this.container);
        this.rootView.addView(this.state.f4103c);
        view.setOnFocusChangeListener(this.focusChangeListener);
        this.rootView.setFocusableInTouchMode(true);
        if (this.startFocused) {
            view.requestFocus();
        } else {
            this.rootView.requestFocus();
        }
        setContentView(this.rootView);
    }

    public SingleViewPresentation(Context context, Display display, C1479a c1479a, C1500v c1500v, View.OnFocusChangeListener onFocusChangeListener, boolean z3) {
        super(new C1498t(context, null), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = c1479a;
        this.state = c1500v;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        getWindow().setFlags(8, 8);
        this.startFocused = z3;
    }
}
