package h2;

import android.content.ComponentName;
import android.content.Intent;
import k.d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentName f3552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3554c;

    public o(ComponentName componentName) {
        this.f3552a = componentName;
    }

    public abstract void a(Intent intent);

    public final void b(int i3) {
        if (!this.f3553b) {
            this.f3553b = true;
            this.f3554c = i3;
        } else {
            if (this.f3554c == i3) {
                return;
            }
            StringBuilder sbD = d0.d(i3, "Given job ID ", " is different than previous ");
            sbD.append(this.f3554c);
            throw new IllegalArgumentException(sbD.toString());
        }
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }
}
