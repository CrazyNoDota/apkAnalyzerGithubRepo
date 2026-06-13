package K2;

import I2.InterfaceC0049e;
import N2.AbstractC0095a;
import N2.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f986a = new j(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f987b = AbstractC0095a.k("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f988c = AbstractC0095a.k("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f989d = new w("BUFFERED");
    public static final w e = new w("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w f990f = new w("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final w f991g = new w("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final w f992h = new w("POISONED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final w f993i = new w("DONE_RCV");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final w f994j = new w("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final w f995k = new w("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final w f996l = new w("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final w f997m = new w("SUSPEND");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final w f998n = new w("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final w f999o = new w("FAILED");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final w f1000p = new w("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final w f1001q = new w("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final w f1002r = new w("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final w f1003s = new w("NO_CLOSE_CAUSE");

    public static final boolean a(InterfaceC0049e interfaceC0049e, Object obj, z2.l lVar) {
        w wVarK = interfaceC0049e.k(obj, lVar);
        if (wVarK == null) {
            return false;
        }
        interfaceC0049e.o(wVarK);
        return true;
    }
}
