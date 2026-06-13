package p170v1;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import p163t1.InterfaceC2078f;
import p163t1.InterfaceC2079g;

/* JADX INFO: renamed from: v1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2113c implements InterfaceC2078f {

    /* JADX INFO: renamed from: a */
    public static final SimpleDateFormat f5718a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        f5718a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // p163t1.InterfaceC2073a
    /* JADX INFO: renamed from: a */
    public final void mo742a(Object obj, Object obj2) {
        ((InterfaceC2079g) obj2).mo3919a(f5718a.format((Date) obj));
    }
}
