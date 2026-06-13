package p138m2;

import android.webkit.ConsoleMessage;

/* JADX INFO: renamed from: m2.m */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1869m {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f5231a;

    static {
        int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
        f5231a = iArr;
        try {
            iArr[ConsoleMessage.MessageLevel.TIP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f5231a[ConsoleMessage.MessageLevel.LOG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f5231a[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f5231a[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f5231a[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
