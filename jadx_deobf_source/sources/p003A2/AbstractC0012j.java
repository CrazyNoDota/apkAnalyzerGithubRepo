package p003A2;

import java.io.Serializable;

/* JADX INFO: renamed from: A2.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0012j implements InterfaceC0008f, Serializable {

    /* JADX INFO: renamed from: f */
    public final int f16f;

    public AbstractC0012j(int i3) {
        this.f16f = i3;
    }

    @Override // p003A2.InterfaceC0008f
    /* JADX INFO: renamed from: d */
    public final int mo5d() {
        return this.f16f;
    }

    public final String toString() {
        AbstractC0020r.f23a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        AbstractC0011i.m25d(string, "renderLambdaToString(...)");
        return string;
    }
}
