package p056P;

import android.view.View;
import com.google.crypto.tink.shaded.protobuf.AbstractC1259a;
import com.google.crypto.tink.shaded.protobuf.AbstractC1275i;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import p033I1.C0271C;
import p071T.AbstractC0754t;
import p071T.C0748n;

/* JADX INFO: renamed from: P.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0602b {

    /* JADX INFO: renamed from: a */
    public Object f1397a;

    public AbstractC0602b() {
        this.f1397a = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC0602b m1145c(AbstractC0754t abstractC0754t, int i3) {
        if (i3 == 0) {
            return new C0748n(abstractC0754t, 0);
        }
        if (i3 == 1) {
            return new C0748n(abstractC0754t, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo1146a(C0271C c0271c);

    /* JADX INFO: renamed from: b */
    public abstract AbstractC1259a mo1147b(AbstractC1259a abstractC1259a);

    /* JADX INFO: renamed from: d */
    public abstract String mo1148d();

    /* JADX INFO: renamed from: e */
    public abstract int mo1149e(View view);

    /* JADX INFO: renamed from: f */
    public abstract int mo1150f(View view);

    /* JADX INFO: renamed from: g */
    public abstract int mo1151g();

    /* JADX INFO: renamed from: h */
    public abstract int mo1152h();

    /* JADX INFO: renamed from: i */
    public abstract int mo1153i();

    /* JADX INFO: renamed from: j */
    public Map mo1154j() {
        return Collections.emptyMap();
    }

    /* JADX INFO: renamed from: k */
    public abstract AbstractC1259a mo1155k(AbstractC1275i abstractC1275i);

    /* JADX INFO: renamed from: l */
    public abstract void mo1156l(AbstractC1259a abstractC1259a);

    public AbstractC0602b(Class cls) {
        this.f1397a = cls;
    }
}
