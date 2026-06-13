package p052N2;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import p003A2.AbstractC0011i;
import p026G2.AbstractC0238c;
import p026G2.C0236a;
import p026G2.C0240e;
import p038J2.C0439b;

/* JADX INFO: renamed from: N2.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0558f {

    /* JADX INFO: renamed from: a */
    public static final List f1294a;

    static {
        try {
            Iterator it = Arrays.asList(new C0439b()).iterator();
            AbstractC0011i.m26e(it, "<this>");
            f1294a = AbstractC0238c.m658N(new C0236a(new C0240e(it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
