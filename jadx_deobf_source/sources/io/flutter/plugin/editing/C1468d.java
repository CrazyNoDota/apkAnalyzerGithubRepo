package io.flutter.plugin.editing;

import android.text.Editable;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;

/* JADX INFO: renamed from: io.flutter.plugin.editing.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1468d extends BaseInputConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1470f f3965a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1468d(View view, C1470f c1470f) {
        super(view, true);
        this.f3965a = c1470f;
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public final Editable getEditable() {
        return this.f3965a;
    }
}
