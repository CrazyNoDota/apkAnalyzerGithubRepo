package r;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: r.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0658g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f5291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f5292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5294d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f5295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PendingIntent f5296g;

    public C0658g(String str, PendingIntent pendingIntent) {
        IconCompat iconCompatB = IconCompat.b(2131165278);
        Bundle bundle = new Bundle();
        this.f5294d = true;
        this.f5292b = iconCompatB;
        if (iconCompatB.d() == 2) {
            this.e = iconCompatB.c();
        }
        this.f5295f = C0664m.b(str);
        this.f5296g = pendingIntent;
        this.f5291a = bundle;
        this.f5293c = true;
        this.f5294d = true;
    }
}
