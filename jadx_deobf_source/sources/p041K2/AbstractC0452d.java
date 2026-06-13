package p041K2;

import p034I2.InterfaceC0347e;
import p052N2.AbstractC0553a;
import p052N2.C0575w;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: K2.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0452d {

    /* JADX INFO: renamed from: a */
    public static final C0458j f1031a = new C0458j(-1, null, null, 0);

    /* JADX INFO: renamed from: b */
    public static final int f1032b = AbstractC0553a.m1090k("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* JADX INFO: renamed from: c */
    public static final int f1033c = AbstractC0553a.m1090k("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* JADX INFO: renamed from: d */
    public static final C0575w f1034d = new C0575w("BUFFERED");

    /* JADX INFO: renamed from: e */
    public static final C0575w f1035e = new C0575w("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f */
    public static final C0575w f1036f = new C0575w("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g */
    public static final C0575w f1037g = new C0575w("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h */
    public static final C0575w f1038h = new C0575w("POISONED");

    /* JADX INFO: renamed from: i */
    public static final C0575w f1039i = new C0575w("DONE_RCV");

    /* JADX INFO: renamed from: j */
    public static final C0575w f1040j = new C0575w("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k */
    public static final C0575w f1041k = new C0575w("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l */
    public static final C0575w f1042l = new C0575w("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m */
    public static final C0575w f1043m = new C0575w("SUSPEND");

    /* JADX INFO: renamed from: n */
    public static final C0575w f1044n = new C0575w("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o */
    public static final C0575w f1045o = new C0575w("FAILED");

    /* JADX INFO: renamed from: p */
    public static final C0575w f1046p = new C0575w("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q */
    public static final C0575w f1047q = new C0575w("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r */
    public static final C0575w f1048r = new C0575w("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s */
    public static final C0575w f1049s = new C0575w("NO_CLOSE_CAUSE");

    /* JADX INFO: renamed from: a */
    public static final boolean m956a(InterfaceC0347e interfaceC0347e, Object obj, InterfaceC2199l interfaceC2199l) {
        C0575w c0575wMo844k = interfaceC0347e.mo844k(obj, interfaceC2199l);
        if (c0575wMo844k == null) {
            return false;
        }
        interfaceC0347e.mo845o(c0575wMo844k);
        return true;
    }
}
