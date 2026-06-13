package io.flutter.plugin.editing;

import B.C0011l;
import I1.C;
import a2.C0134m;
import a2.C0136o;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import b0.n;
import b0.o;
import io.flutter.plugin.platform.p;
import io.flutter.plugin.platform.q;

/* JADX INFO: loaded from: classes.dex */
public final class j implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InputMethodManager f3815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f3816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z1.g f3817d;
    public C0011l e = new C0011l(1, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0134m f3818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SparseArray f3819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f3820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InputConnection f3822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f3823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p f3824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f3825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ImeSyncDeferringInsetsCallback f3826n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0136o f3827o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3828p;

    public j(View view, z1.g gVar, K1.c cVar, q qVar, p pVar) {
        this.f3814a = view;
        this.f3820h = new f(null, view);
        this.f3815b = (InputMethodManager) view.getContext().getSystemService("input_method");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            this.f3816c = i.b(view.getContext().getSystemService(i.h()));
        } else {
            this.f3816c = null;
        }
        if (i3 >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(view);
            this.f3826n = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
            imeSyncDeferringInsetsCallback.setImeVisibilityListener(new n(this));
        }
        this.f3817d = gVar;
        gVar.f5613h = new o(5, this);
        ((C0.d) gVar.f5612g).G("TextInputClient.requestExistingInputState", null, null);
        this.f3823k = qVar;
        qVar.f3899l = this;
        this.f3824l = pVar;
        pVar.f3879k = this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        if (r10 == r0.e) goto L38;
     */
    @Override // io.flutter.plugin.editing.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r17) {
        /*
            Method dump skipped, instruction units count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.editing.j.a(boolean):void");
    }

    public final void b(int i3) {
        C0011l c0011l = this.e;
        int i4 = c0011l.f77b;
        if ((i4 == 3 || i4 == 4) && c0011l.f78c == i3) {
            this.e = new C0011l(1, 0);
            d();
            View view = this.f3814a;
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            InputMethodManager inputMethodManager = this.f3815b;
            inputMethodManager.hideSoftInputFromWindow(applicationWindowToken, 0);
            inputMethodManager.restartInput(view);
            this.f3821i = false;
        }
    }

    public final void c() {
        this.f3823k.f3899l = null;
        this.f3824l.f3879k = null;
        this.f3817d.f5613h = null;
        d();
        this.f3820h.e(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.f3826n;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    public final void d() {
        AutofillManager autofillManager;
        C0134m c0134m;
        C c3;
        if (Build.VERSION.SDK_INT < 26 || (autofillManager = this.f3816c) == null || (c0134m = this.f3818f) == null || (c3 = c0134m.f2112j) == null || this.f3819g == null) {
            return;
        }
        autofillManager.notifyViewExited(this.f3814a, ((String) c3.f512f).hashCode());
    }

    public final void e(C0134m c0134m) {
        C c3;
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if (c0134m == null || (c3 = c0134m.f2112j) == null) {
            this.f3819g = null;
            return;
        }
        SparseArray sparseArray = new SparseArray();
        this.f3819g = sparseArray;
        C0134m[] c0134mArr = c0134m.f2114l;
        if (c0134mArr == null) {
            sparseArray.put(((String) c3.f512f).hashCode(), c0134m);
            return;
        }
        for (C0134m c0134m2 : c0134mArr) {
            C c4 = c0134m2.f2112j;
            if (c4 != null) {
                SparseArray sparseArray2 = this.f3819g;
                String str = (String) c4.f512f;
                sparseArray2.put(str.hashCode(), c0134m2);
                this.f3816c.notifyValueChanged(this.f3814a, str.hashCode(), AutofillValue.forText(((C0136o) c4.f514h).f2119a));
            }
        }
    }
}
