package C1;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f174b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f175c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static k f176d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G0.f f177a;

    public k(G0.f fVar) {
        this.f177a = fVar;
    }

    public final boolean a(D1.b bVar) {
        if (TextUtils.isEmpty(bVar.f219c)) {
            return true;
        }
        long j3 = bVar.f221f + bVar.e;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f177a.getClass();
        return j3 < timeUnit.toSeconds(System.currentTimeMillis()) + f174b;
    }
}
