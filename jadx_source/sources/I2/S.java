package I2;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class S extends CancellationException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient a0 f674f;

    public S(String str, Throwable th, a0 a0Var) {
        super(str);
        this.f674f = a0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof S) {
                S s3 = (S) obj;
                if (!A2.i.a(s3.getMessage(), getMessage()) || !A2.i.a(s3.f674f, this.f674f) || !A2.i.a(s3.getCause(), getCause())) {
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
        A2.i.b(message);
        int iHashCode = (this.f674f.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f674f;
    }
}
