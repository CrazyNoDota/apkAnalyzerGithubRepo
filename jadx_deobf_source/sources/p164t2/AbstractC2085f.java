package p164t2;

import p003A2.AbstractC0011i;
import p003A2.AbstractC0020r;
import p003A2.InterfaceC0008f;
import p157r2.InterfaceC2042d;

/* JADX INFO: renamed from: t2.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2085f extends AbstractC2081b implements InterfaceC0008f {

    /* JADX INFO: renamed from: i */
    public final int f5666i;

    public AbstractC2085f(int i3, InterfaceC2042d interfaceC2042d) {
        super(interfaceC2042d);
        this.f5666i = i3;
    }

    @Override // p003A2.InterfaceC0008f
    /* JADX INFO: renamed from: d */
    public final int mo5d() {
        return this.f5666i;
    }

    @Override // p164t2.AbstractC2081b
    public final String toString() {
        if (this.f5661f != null) {
            return super.toString();
        }
        AbstractC0020r.f23a.getClass();
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        AbstractC0011i.m25d(string, "renderLambdaToString(...)");
        return string;
    }
}
