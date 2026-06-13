package androidx.lifecycle;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
import p003A2.AbstractC0011i;
import p049N.C0541d;
import p075U.C0781e;
import p075U.InterfaceC0780d;
import p150p2.C1947f;

/* JADX INFO: renamed from: androidx.lifecycle.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0988y implements InterfaceC0780d {

    /* JADX INFO: renamed from: a */
    public final C0781e f2719a;

    /* JADX INFO: renamed from: b */
    public boolean f2720b;

    /* JADX INFO: renamed from: c */
    public Bundle f2721c;

    /* JADX INFO: renamed from: d */
    public final C1947f f2722d;

    public C0988y(C0781e c0781e, InterfaceC0963B interfaceC0963B) {
        AbstractC0011i.m26e(c0781e, "savedStateRegistry");
        this.f2719a = c0781e;
        this.f2722d = new C1947f(new C0541d(2, interfaceC0963B));
    }

    @Override // p075U.InterfaceC0780d
    /* JADX INFO: renamed from: a */
    public final Bundle mo1461a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f2721c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        Iterator it = ((C0989z) this.f2722d.m3808a()).f2725c.entrySet().iterator();
        if (!it.hasNext()) {
            this.f2720b = false;
            return bundle;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getValue().getClass();
        throw new ClassCastException();
    }
}
