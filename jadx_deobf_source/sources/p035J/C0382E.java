package p035J;

import java.io.Serializable;
import p003A2.C0019q;
import p164t2.AbstractC2081b;

/* JADX INFO: renamed from: J.E */
/* JADX INFO: loaded from: classes.dex */
public final class C0382E extends AbstractC2081b {

    /* JADX INFO: renamed from: i */
    public Object f799i;

    /* JADX INFO: renamed from: j */
    public Object f800j;

    /* JADX INFO: renamed from: k */
    public Serializable f801k;

    /* JADX INFO: renamed from: l */
    public C0019q f802l;

    /* JADX INFO: renamed from: m */
    public boolean f803m;

    /* JADX INFO: renamed from: n */
    public int f804n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f805o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0392O f806p;

    /* JADX INFO: renamed from: q */
    public int f807q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0382E(C0392O c0392o, AbstractC2081b abstractC2081b) {
        super(abstractC2081b);
        this.f806p = c0392o;
    }

    @Override // p164t2.AbstractC2081b
    /* JADX INFO: renamed from: l */
    public final Object mo884l(Object obj) {
        this.f805o = obj;
        this.f807q |= Integer.MIN_VALUE;
        return C0392O.m890e(this.f806p, false, this);
    }
}
