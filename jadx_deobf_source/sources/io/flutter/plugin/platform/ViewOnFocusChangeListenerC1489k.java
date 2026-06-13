package io.flutter.plugin.platform;

import android.view.View;
import io.flutter.plugin.editing.C1474j;
import p009C0.C0098d;

/* JADX INFO: renamed from: io.flutter.plugin.platform.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC1489k implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4041a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f4042b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC1488j f4043c;

    public /* synthetic */ ViewOnFocusChangeListenerC1489k(InterfaceC1488j interfaceC1488j, int i3, int i4) {
        this.f4041a = i4;
        this.f4043c = interfaceC1488j;
        this.f4042b = i3;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z3) {
        switch (this.f4041a) {
            case 0:
                C1495q c1495q = (C1495q) this.f4043c;
                int i3 = this.f4042b;
                if (!z3) {
                    C1474j c1474j = c1495q.f4078l;
                    if (c1474j != null) {
                        c1474j.m3136b(i3);
                    }
                    break;
                } else {
                    C0098d c0098d = (C0098d) c1495q.f4079m.f5876g;
                    if (c0098d != null) {
                        c0098d.m416G("viewFocused", Integer.valueOf(i3), null);
                        break;
                    }
                }
                break;
            default:
                C1494p c1494p = (C1494p) this.f4043c;
                int i4 = this.f4042b;
                if (!z3) {
                    C1474j c1474j2 = c1494p.f4058k;
                    if (c1474j2 != null) {
                        c1474j2.m3136b(i4);
                    }
                    break;
                } else {
                    C0098d c0098d2 = (C0098d) c1494p.f4059l.f5876g;
                    if (c0098d2 != null) {
                        c0098d2.m416G("viewFocused", Integer.valueOf(i4), null);
                        break;
                    }
                }
                break;
        }
    }
}
