package p004B;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: renamed from: B.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0056i {

    /* JADX INFO: renamed from: a */
    public ViewParent f77a;

    /* JADX INFO: renamed from: b */
    public ViewParent f78b;

    /* JADX INFO: renamed from: c */
    public final ViewGroup f79c;

    /* JADX INFO: renamed from: d */
    public boolean f80d;

    /* JADX INFO: renamed from: e */
    public int[] f81e;

    public C0056i(ViewGroup viewGroup) {
        this.f79c = viewGroup;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m206a(float f2, float f3, boolean z3) {
        ViewParent viewParentM210e;
        if (!this.f80d || (viewParentM210e = m210e(0)) == null) {
            return false;
        }
        try {
            return AbstractC0029G.m47a(viewParentM210e, this.f79c, f2, f3, z3);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentM210e + " does not implement interface method onNestedFling", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m207b(float f2, float f3) {
        ViewParent viewParentM210e;
        if (!this.f80d || (viewParentM210e = m210e(0)) == null) {
            return false;
        }
        try {
            return AbstractC0029G.m48b(viewParentM210e, this.f79c, f2, f3);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentM210e + " does not implement interface method onNestedPreFling", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m208c(int i3, int i4, int[] iArr, int[] iArr2, int i5) {
        ViewParent viewParentM210e;
        int i6;
        int i7;
        if (!this.f80d || (viewParentM210e = m210e(i5)) == null) {
            return false;
        }
        if (i3 == 0 && i4 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f79c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i6 = iArr2[0];
            i7 = iArr2[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr == null) {
            if (this.f81e == null) {
                this.f81e = new int[2];
            }
            iArr = this.f81e;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (viewParentM210e instanceof InterfaceC0057j) {
            ((InterfaceC0057j) viewParentM210e).mo217d(i3, i4, iArr, i5);
        } else if (i5 == 0) {
            try {
                AbstractC0029G.m49c(viewParentM210e, viewGroup, i3, i4, iArr);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM210e + " does not implement interface method onNestedPreScroll", e);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i6;
            iArr2[1] = iArr2[1] - i7;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m209d(int i3, int i4, int i5, int i6, int[] iArr, int i7, int[] iArr2) {
        ViewParent viewParentM210e;
        int i8;
        int i9;
        int[] iArr3;
        if (!this.f80d || (viewParentM210e = m210e(i7)) == null) {
            return false;
        }
        if (i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        ViewGroup viewGroup = this.f79c;
        if (iArr != null) {
            viewGroup.getLocationInWindow(iArr);
            i8 = iArr[0];
            i9 = iArr[1];
        } else {
            i8 = 0;
            i9 = 0;
        }
        if (iArr2 == null) {
            if (this.f81e == null) {
                this.f81e = new int[2];
            }
            int[] iArr4 = this.f81e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        if (viewParentM210e instanceof InterfaceC0058k) {
            ((InterfaceC0058k) viewParentM210e).mo219e(viewGroup, i3, i4, i5, i6, i7, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i5;
            iArr3[1] = iArr3[1] + i6;
            if (viewParentM210e instanceof InterfaceC0057j) {
                ((InterfaceC0057j) viewParentM210e).mo215b(viewGroup, i3, i4, i5, i6, i7);
            } else if (i7 == 0) {
                try {
                    AbstractC0029G.m50d(viewParentM210e, viewGroup, i3, i4, i5, i6);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentM210e + " does not implement interface method onNestedScroll", e);
                }
            }
        }
        if (iArr != null) {
            viewGroup.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i8;
            iArr[1] = iArr[1] - i9;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final ViewParent m210e(int i3) {
        if (i3 == 0) {
            return this.f77a;
        }
        if (i3 != 1) {
            return null;
        }
        return this.f78b;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m211f(int i3) {
        return m210e(i3) != null;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m212g(int i3, int i4) {
        boolean zM52f;
        if (m211f(i4)) {
            return true;
        }
        if (this.f80d) {
            ViewGroup viewGroup = this.f79c;
            View view = viewGroup;
            for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                boolean z3 = parent instanceof InterfaceC0057j;
                if (z3) {
                    zM52f = ((InterfaceC0057j) parent).mo218f(view, viewGroup, i3, i4);
                } else if (i4 == 0) {
                    try {
                        zM52f = AbstractC0029G.m52f(parent, view, viewGroup, i3);
                    } catch (AbstractMethodError e) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e);
                        zM52f = false;
                    }
                } else {
                    zM52f = false;
                }
                if (zM52f) {
                    if (i4 == 0) {
                        this.f77a = parent;
                    } else if (i4 == 1) {
                        this.f78b = parent;
                    }
                    if (z3) {
                        ((InterfaceC0057j) parent).mo214a(view, viewGroup, i3, i4);
                    } else if (i4 == 0) {
                        try {
                            AbstractC0029G.m51e(parent, view, viewGroup, i3);
                        } catch (AbstractMethodError e3) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e3);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final void m213h(int i3) {
        ViewParent viewParentM210e = m210e(i3);
        if (viewParentM210e != null) {
            boolean z3 = viewParentM210e instanceof InterfaceC0057j;
            ViewGroup viewGroup = this.f79c;
            if (z3) {
                ((InterfaceC0057j) viewParentM210e).mo216c(viewGroup, i3);
            } else if (i3 == 0) {
                try {
                    AbstractC0029G.m53g(viewParentM210e, viewGroup);
                } catch (AbstractMethodError e) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentM210e + " does not implement interface method onStopNestedScroll", e);
                }
            }
            if (i3 == 0) {
                this.f77a = null;
            } else {
                if (i3 != 1) {
                    return;
                }
                this.f78b = null;
            }
        }
    }
}
