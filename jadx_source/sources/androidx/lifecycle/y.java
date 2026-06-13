package androidx.lifecycle;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
import p2.C0636f;

/* JADX INFO: loaded from: classes.dex */
public final class y implements U.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U.e f2592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f2594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0636f f2595d;

    public y(U.e eVar, B b3) {
        A2.i.e(eVar, "savedStateRegistry");
        this.f2592a = eVar;
        this.f2595d = new C0636f(new N.d(2, b3));
    }

    @Override // U.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f2594c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        Iterator it = ((z) this.f2595d.a()).f2598c.entrySet().iterator();
        if (!it.hasNext()) {
            this.f2593b = false;
            return bundle;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getValue().getClass();
        throw new ClassCastException();
    }
}
