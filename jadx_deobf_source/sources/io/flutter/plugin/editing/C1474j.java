package io.flutter.plugin.editing;

import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import io.flutter.plugin.platform.C1494p;
import io.flutter.plugin.platform.C1495q;
import p004B.C0059l;
import p009C0.C0098d;
import p033I1.C0271C;
import p040K1.C0448c;
import p094a2.C0887m;
import p094a2.C0889o;
import p096b0.C1021n;
import p096b0.C1022o;
import p183z1.C2186g;

/* JADX INFO: renamed from: io.flutter.plugin.editing.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1474j implements InterfaceC1469e {

    /* JADX INFO: renamed from: a */
    public final View f3990a;

    /* JADX INFO: renamed from: b */
    public final InputMethodManager f3991b;

    /* JADX INFO: renamed from: c */
    public final AutofillManager f3992c;

    /* JADX INFO: renamed from: d */
    public final C2186g f3993d;

    /* JADX INFO: renamed from: e */
    public C0059l f3994e = new C0059l(1, 0);

    /* JADX INFO: renamed from: f */
    public C0887m f3995f;

    /* JADX INFO: renamed from: g */
    public SparseArray f3996g;

    /* JADX INFO: renamed from: h */
    public C1470f f3997h;

    /* JADX INFO: renamed from: i */
    public boolean f3998i;

    /* JADX INFO: renamed from: j */
    public InputConnection f3999j;

    /* JADX INFO: renamed from: k */
    public final C1495q f4000k;

    /* JADX INFO: renamed from: l */
    public final C1494p f4001l;

    /* JADX INFO: renamed from: m */
    public Rect f4002m;

    /* JADX INFO: renamed from: n */
    public final ImeSyncDeferringInsetsCallback f4003n;

    /* JADX INFO: renamed from: o */
    public C0889o f4004o;

    /* JADX INFO: renamed from: p */
    public boolean f4005p;

    public C1474j(View view, C2186g c2186g, C0448c c0448c, C1495q c1495q, C1494p c1494p) {
        this.f3990a = view;
        this.f3997h = new C1470f(null, view);
        this.f3991b = (InputMethodManager) view.getContext().getSystemService("input_method");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            this.f3992c = AbstractC1473i.m3111b(view.getContext().getSystemService(AbstractC1473i.m3117h()));
        } else {
            this.f3992c = null;
        }
        if (i3 >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(view);
            this.f4003n = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
            imeSyncDeferringInsetsCallback.setImeVisibilityListener(new C1021n(this));
        }
        this.f3993d = c2186g;
        c2186g.f5877h = new C1022o(5, this);
        ((C0098d) c2186g.f5876g).m416G("TextInputClient.requestExistingInputState", null, null);
        this.f4000k = c1495q;
        c1495q.f4078l = this;
        this.f4001l = c1494p;
        c1494p.f4058k = this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        if (r10 == r0.f2227e) goto L38;
     */
    @Override // io.flutter.plugin.editing.InterfaceC1469e
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo3094a(boolean r17) {
        /*
            Method dump skipped, instruction units count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.editing.C1474j.mo3094a(boolean):void");
    }

    /* JADX INFO: renamed from: b */
    public final void m3136b(int i3) {
        C0059l c0059l = this.f3994e;
        int i4 = c0059l.f83b;
        if ((i4 == 3 || i4 == 4) && c0059l.f84c == i3) {
            this.f3994e = new C0059l(1, 0);
            m3138d();
            View view = this.f3990a;
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            InputMethodManager inputMethodManager = this.f3991b;
            inputMethodManager.hideSoftInputFromWindow(applicationWindowToken, 0);
            inputMethodManager.restartInput(view);
            this.f3998i = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3137c() {
        this.f4000k.f4078l = null;
        this.f4001l.f4058k = null;
        this.f3993d.f5877h = null;
        m3138d();
        this.f3997h.m3103e(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.f4003n;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3138d() {
        AutofillManager autofillManager;
        C0887m c0887m;
        C0271C c0271c;
        if (Build.VERSION.SDK_INT < 26 || (autofillManager = this.f3992c) == null || (c0887m = this.f3995f) == null || (c0271c = c0887m.f2216j) == null || this.f3996g == null) {
            return;
        }
        autofillManager.notifyViewExited(this.f3990a, ((String) c0271c.f546f).hashCode());
    }

    /* JADX INFO: renamed from: e */
    public final void m3139e(C0887m c0887m) {
        C0271C c0271c;
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if (c0887m == null || (c0271c = c0887m.f2216j) == null) {
            this.f3996g = null;
            return;
        }
        SparseArray sparseArray = new SparseArray();
        this.f3996g = sparseArray;
        C0887m[] c0887mArr = c0887m.f2218l;
        if (c0887mArr == null) {
            sparseArray.put(((String) c0271c.f546f).hashCode(), c0887m);
            return;
        }
        for (C0887m c0887m2 : c0887mArr) {
            C0271C c0271c2 = c0887m2.f2216j;
            if (c0271c2 != null) {
                SparseArray sparseArray2 = this.f3996g;
                String str = (String) c0271c2.f546f;
                sparseArray2.put(str.hashCode(), c0887m2);
                this.f3992c.notifyValueChanged(this.f3990a, str.hashCode(), AutofillValue.forText(((C0889o) c0271c2.f548h).f2223a));
            }
        }
    }
}
