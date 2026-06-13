package t2;

import A2.i;
import A2.r;
import r2.InterfaceC0670d;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends b implements A2.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5413i;

    public f(int i3, InterfaceC0670d interfaceC0670d) {
        super(interfaceC0670d);
        this.f5413i = i3;
    }

    @Override // A2.f
    public final int d() {
        return this.f5413i;
    }

    @Override // t2.b
    public final String toString() {
        if (this.f5408f != null) {
            return super.toString();
        }
        r.f23a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        i.d(string, "renderLambdaToString(...)");
        return string;
    }
}
