package p052N2;

import p074T2.AbstractC0776a;
import p091a.AbstractC0872a;
import p150p2.AbstractC1946e;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: N2.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0574v {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f1326a = 0;

    static {
        Object objM1445l;
        Object objM1445l2;
        Exception exc = new Exception();
        String simpleName = AbstractC0872a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objM1445l = AbstractC2081b.class.getCanonicalName();
        } catch (Throwable th) {
            objM1445l = AbstractC0776a.m1445l(th);
        }
        if (AbstractC1946e.m3807a(objM1445l) != null) {
            objM1445l = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objM1445l2 = AbstractC0574v.class.getCanonicalName();
        } catch (Throwable th2) {
            objM1445l2 = AbstractC0776a.m1445l(th2);
        }
        if (AbstractC1946e.m3807a(objM1445l2) != null) {
            objM1445l2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
