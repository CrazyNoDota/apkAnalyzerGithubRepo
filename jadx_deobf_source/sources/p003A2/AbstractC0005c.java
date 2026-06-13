package p003A2;

import java.io.Serializable;
import p022F2.InterfaceC0190a;

/* JADX INFO: renamed from: A2.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0005c implements InterfaceC0190a, Serializable {

    /* JADX INFO: renamed from: f */
    public transient InterfaceC0190a f3f;

    /* JADX INFO: renamed from: g */
    public final Object f4g;

    /* JADX INFO: renamed from: h */
    public final Class f5h;

    /* JADX INFO: renamed from: i */
    public final String f6i;

    /* JADX INFO: renamed from: j */
    public final String f7j;

    /* JADX INFO: renamed from: k */
    public final boolean f8k;

    public AbstractC0005c(Object obj, Class cls, String str, String str2, boolean z3) {
        this.f4g = obj;
        this.f5h = cls;
        this.f6i = str;
        this.f7j = str2;
        this.f8k = z3;
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC0190a mo1b();

    /* JADX INFO: renamed from: c */
    public final InterfaceC0006d m2c() {
        Class cls = this.f5h;
        if (!this.f8k) {
            return AbstractC0020r.m34a(cls);
        }
        AbstractC0020r.f23a.getClass();
        return new C0013k(cls);
    }
}
