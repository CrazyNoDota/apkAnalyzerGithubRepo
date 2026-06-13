package A2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements f, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16f;

    public j(int i3) {
        this.f16f = i3;
    }

    @Override // A2.f
    public final int d() {
        return this.f16f;
    }

    public final String toString() {
        r.f23a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        i.d(string, "renderLambdaToString(...)");
        return string;
    }
}
