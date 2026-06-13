package io.flutter.view;

import android.view.View;

/* JADX INFO: renamed from: io.flutter.view.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1517l {

    /* JADX INFO: renamed from: a */
    public final View f4253a;

    /* JADX INFO: renamed from: b */
    public final int f4254b;

    public C1517l(View view, int i3) {
        this.f4253a = view;
        this.f4254b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1517l)) {
            return false;
        }
        C1517l c1517l = (C1517l) obj;
        return this.f4254b == c1517l.f4254b && this.f4253a.equals(c1517l.f4253a);
    }

    public final int hashCode() {
        return ((this.f4253a.hashCode() + 31) * 31) + this.f4254b;
    }
}
