package io.flutter.plugin.platform;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f3864c;

    public /* synthetic */ k(j jVar, int i3, int i4) {
        this.f3862a = i4;
        this.f3864c = jVar;
        this.f3863b = i3;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z3) {
        switch (this.f3862a) {
            case 0:
                q qVar = (q) this.f3864c;
                int i3 = this.f3863b;
                if (!z3) {
                    io.flutter.plugin.editing.j jVar = qVar.f3899l;
                    if (jVar != null) {
                        jVar.b(i3);
                    }
                    break;
                } else {
                    C0.d dVar = (C0.d) qVar.f3900m.f5612g;
                    if (dVar != null) {
                        dVar.G("viewFocused", Integer.valueOf(i3), null);
                        break;
                    }
                }
                break;
            default:
                p pVar = (p) this.f3864c;
                int i4 = this.f3863b;
                if (!z3) {
                    io.flutter.plugin.editing.j jVar2 = pVar.f3879k;
                    if (jVar2 != null) {
                        jVar2.b(i4);
                    }
                    break;
                } else {
                    C0.d dVar2 = (C0.d) pVar.f3880l.f5612g;
                    if (dVar2 != null) {
                        dVar2.G("viewFocused", Integer.valueOf(i4), null);
                        break;
                    }
                }
                break;
        }
    }
}
