package p008C;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: C.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0077a extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    public final int f95a;

    /* JADX INFO: renamed from: b */
    public final C0086j f96b;

    /* JADX INFO: renamed from: c */
    public final int f97c;

    public C0077a(int i3, C0086j c0086j, int i4) {
        this.f95a = i3;
        this.f96b = c0086j;
        this.f97c = i4;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f95a);
        this.f96b.f105a.performAction(this.f97c, bundle);
    }
}
