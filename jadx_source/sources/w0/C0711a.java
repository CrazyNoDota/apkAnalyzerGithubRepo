package w0;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import r0.o;
import s0.f;
import x0.C0719d;
import y0.InterfaceC0732d;
import z0.InterfaceC0745c;

/* JADX INFO: renamed from: w0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0711a implements InterfaceC0712b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f5477f = Logger.getLogger(o.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0719d f5478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f5479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f5480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0732d f5481d;
    public final InterfaceC0745c e;

    public C0711a(Executor executor, f fVar, C0719d c0719d, InterfaceC0732d interfaceC0732d, InterfaceC0745c interfaceC0745c) {
        this.f5479b = executor;
        this.f5480c = fVar;
        this.f5478a = c0719d;
        this.f5481d = interfaceC0732d;
        this.e = interfaceC0745c;
    }
}
