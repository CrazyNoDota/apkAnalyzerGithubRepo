package p034I2;

import java.util.concurrent.CancellationException;
import p003A2.AbstractC0011i;

/* JADX INFO: renamed from: I2.S */
/* JADX INFO: loaded from: classes.dex */
public final class C0331S extends CancellationException {

    /* JADX INFO: renamed from: f */
    public final transient C0340a0 f714f;

    public C0331S(String str, Throwable th, C0340a0 c0340a0) {
        super(str);
        this.f714f = c0340a0;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C0331S) {
                C0331S c0331s = (C0331S) obj;
                if (!AbstractC0011i.m22a(c0331s.getMessage(), getMessage()) || !AbstractC0011i.m22a(c0331s.f714f, this.f714f) || !AbstractC0011i.m22a(c0331s.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        AbstractC0011i.m23b(message);
        int iHashCode = (this.f714f.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f714f;
    }
}
