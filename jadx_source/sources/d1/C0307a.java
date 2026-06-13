package d1;

import X0.f;
import android.content.Context;
import android.preference.PreferenceManager;
import k.s0;

/* JADX INFO: renamed from: d1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0307a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f3322b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f3323a;

    public C0307a(s0 s0Var) {
        Context context = (Context) s0Var.f4467f;
        String str = (String) s0Var.f4468g;
        String str2 = (String) s0Var.f4469h;
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            applicationContext.getSharedPreferences(str2, 0).edit();
        }
        this.f3323a = (f) s0Var.f4473l;
    }
}
