package C;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f88a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f89b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f90c;

    public a(int i3, j jVar, int i4) {
        this.f88a = i3;
        this.f89b = jVar;
        this.f90c = i4;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f88a);
        this.f89b.f97a.performAction(this.f90c, bundle);
    }
}
