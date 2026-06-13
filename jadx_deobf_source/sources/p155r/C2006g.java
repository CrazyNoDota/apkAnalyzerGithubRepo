package p155r;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: r.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2006g {

    /* JADX INFO: renamed from: a */
    public final Bundle f5538a;

    /* JADX INFO: renamed from: b */
    public IconCompat f5539b;

    /* JADX INFO: renamed from: c */
    public final boolean f5540c;

    /* JADX INFO: renamed from: d */
    public final boolean f5541d;

    /* JADX INFO: renamed from: e */
    public final int f5542e;

    /* JADX INFO: renamed from: f */
    public final CharSequence f5543f;

    /* JADX INFO: renamed from: g */
    public final PendingIntent f5544g;

    public C2006g(String str, PendingIntent pendingIntent) {
        IconCompat iconCompatM1776b = IconCompat.m1776b(2131165278);
        Bundle bundle = new Bundle();
        this.f5541d = true;
        this.f5539b = iconCompatM1776b;
        if (iconCompatM1776b.m1778d() == 2) {
            this.f5542e = iconCompatM1776b.m1777c();
        }
        this.f5543f = C2012m.m3846b(str);
        this.f5544g = pendingIntent;
        this.f5538a = bundle;
        this.f5540c = true;
        this.f5541d = true;
    }
}
