package io.flutter.view;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f4065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4066b;

    public l(View view, int i3) {
        this.f4065a = view;
        this.f4066b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f4066b == lVar.f4066b && this.f4065a.equals(lVar.f4065a);
    }

    public final int hashCode() {
        return ((this.f4065a.hashCode() + 31) * 31) + this.f4066b;
    }
}
