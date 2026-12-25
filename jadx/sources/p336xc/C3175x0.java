package p336xc;

import java.util.concurrent.CancellationException;
import p026bb.n;

/* JADX INFO: renamed from: xc.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3175x0 extends CancellationException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final transient InterfaceC3173w0 f45396q;

    public C3175x0(String str, Throwable th, InterfaceC3173w0 interfaceC3173w0) {
        super(str);
        this.f45396q = interfaceC3173w0;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3175x0)) {
            return false;
        }
        C3175x0 c3175x0 = (C3175x0) obj;
        return n.c(c3175x0.getMessage(), getMessage()) && n.c(c3175x0.f45396q, this.f45396q) && n.c(c3175x0.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        n.d(message);
        int iHashCode = ((message.hashCode() * 31) + this.f45396q.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.f45396q;
    }
}
