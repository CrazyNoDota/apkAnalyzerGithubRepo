package androidx.profileinstaller;

import I1.RunnableC0038m;
import R.i;
import W.b;
import android.content.Context;
import java.util.Collections;
import java.util.List;
import y1.d;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // W.b
    public final List a() {
        return Collections.emptyList();
    }

    @Override // W.b
    public final Object b(Context context) {
        i.a(new RunnableC0038m(this, 3, context.getApplicationContext()));
        return new d(5);
    }
}
