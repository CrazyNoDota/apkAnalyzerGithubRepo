package P;

import I1.C;
import T.C0115n;
import T.t;
import android.view.View;
import com.google.crypto.tink.shaded.protobuf.AbstractC0272a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0280i;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1343a;

    public b() {
        this.f1343a = new LinkedHashMap();
    }

    public static b c(t tVar, int i3) {
        if (i3 == 0) {
            return new C0115n(tVar, 0);
        }
        if (i3 == 1) {
            return new C0115n(tVar, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract void a(C c3);

    public abstract AbstractC0272a b(AbstractC0272a abstractC0272a);

    public abstract String d();

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public Map j() {
        return Collections.emptyMap();
    }

    public abstract AbstractC0272a k(AbstractC0280i abstractC0280i);

    public abstract void l(AbstractC0272a abstractC0272a);

    public b(Class cls) {
        this.f1343a = cls;
    }
}
