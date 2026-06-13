package p010C1;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p014D1.C0146b;
import p024G0.C0214f;

/* JADX INFO: renamed from: C1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0123k {

    /* JADX INFO: renamed from: b */
    public static final long f186b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c */
    public static final Pattern f187c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d */
    public static C0123k f188d;

    /* JADX INFO: renamed from: a */
    public final C0214f f189a;

    public C0123k(C0214f c0214f) {
        this.f189a = c0214f;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m477a(C0146b c0146b) {
        if (TextUtils.isEmpty(c0146b.f234c)) {
            return true;
        }
        long j3 = c0146b.f237f + c0146b.f236e;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f189a.getClass();
        return j3 < timeUnit.toSeconds(System.currentTimeMillis()) + f186b;
    }
}
