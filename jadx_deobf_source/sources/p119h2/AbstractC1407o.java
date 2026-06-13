package p119h2;

import android.content.ComponentName;
import android.content.Intent;
import p128k.AbstractC1664d0;

/* JADX INFO: renamed from: h2.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1407o {

    /* JADX INFO: renamed from: a */
    public final ComponentName f3709a;

    /* JADX INFO: renamed from: b */
    public boolean f3710b;

    /* JADX INFO: renamed from: c */
    public int f3711c;

    public AbstractC1407o(ComponentName componentName) {
        this.f3709a = componentName;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo3056a(Intent intent);

    /* JADX INFO: renamed from: b */
    public final void m3061b(int i3) {
        if (!this.f3710b) {
            this.f3710b = true;
            this.f3711c = i3;
        } else {
            if (this.f3711c == i3) {
                return;
            }
            StringBuilder sbM3554d = AbstractC1664d0.m3554d(i3, "Given job ID ", " is different than previous ");
            sbM3554d.append(this.f3711c);
            throw new IllegalArgumentException(sbM3554d.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo3057c() {
    }

    /* JADX INFO: renamed from: d */
    public void mo3058d() {
    }

    /* JADX INFO: renamed from: e */
    public void mo3059e() {
    }
}
