package androidx.profileinstaller;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p033I1.RunnableC0300m;
import p064R.AbstractC0641i;
import p080W.InterfaceC0796b;
import p180y1.C2169d;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC0796b {
    @Override // p080W.InterfaceC0796b
    /* JADX INFO: renamed from: a */
    public final List mo1484a() {
        return Collections.emptyList();
    }

    @Override // p080W.InterfaceC0796b
    /* JADX INFO: renamed from: b */
    public final Object mo1485b(Context context) {
        AbstractC0641i.m1206a(new RunnableC0300m(this, 3, context.getApplicationContext()));
        return new C2169d(5);
    }
}
