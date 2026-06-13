package a2;

import android.util.DisplayMetrics;

/* JADX INFO: renamed from: a2.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0132k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f2099c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayMetrics f2101b;

    public C0132k(DisplayMetrics displayMetrics) {
        int i3 = f2099c;
        f2099c = i3 + 1;
        this.f2100a = i3;
        this.f2101b = displayMetrics;
    }
}
