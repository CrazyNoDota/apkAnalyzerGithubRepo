package io.flutter.plugin.platform;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.Display;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: renamed from: io.flutter.plugin.platform.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1498t extends ContextWrapper {

    /* JADX INFO: renamed from: a */
    public final InputMethodManager f4097a;

    public C1498t(Context context, InputMethodManager inputMethodManager) {
        super(context);
        this.f4097a = inputMethodManager == null ? (InputMethodManager) context.getSystemService("input_method") : inputMethodManager;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createDisplayContext(Display display) {
        return new C1498t(super.createDisplayContext(display), this.f4097a);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return "input_method".equals(str) ? this.f4097a : super.getSystemService(str);
    }
}
