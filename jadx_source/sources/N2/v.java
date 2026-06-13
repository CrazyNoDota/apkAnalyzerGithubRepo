package N2;

import a.AbstractC0119a;
import p2.AbstractC0635e;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f1274a = 0;

    static {
        Object objL;
        Object objL2;
        Exception exc = new Exception();
        String simpleName = AbstractC0119a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objL = t2.b.class.getCanonicalName();
        } catch (Throwable th) {
            objL = T2.a.l(th);
        }
        if (AbstractC0635e.a(objL) != null) {
            objL = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objL2 = v.class.getCanonicalName();
        } catch (Throwable th2) {
            objL2 = T2.a.l(th2);
        }
        if (AbstractC0635e.a(objL2) != null) {
            objL2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
