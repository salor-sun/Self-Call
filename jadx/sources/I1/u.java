package I1;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class u extends k {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final n f7473r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f7474s;

    public u(n nVar, int i10, int i11) {
        super(b(i10, i11));
        this.f7473r = nVar;
        this.f7474s = i11;
    }

    private static int b(int i10, int i11) {
        if (i10 == 2000 && i11 == 1) {
            return 2001;
        }
        return i10;
    }

    public static u c(IOException iOException, n nVar, int i10) {
        int i11;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i11 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i11 = 1004;
        } else {
            i11 = (message == null || !p009a8.b.e(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i11 == 2007 ? new t(iOException, nVar) : new u(iOException, nVar, i11, i10);
    }

    public u(String str, n nVar, int i10, int i11) {
        super(str, b(i10, i11));
        this.f7473r = nVar;
        this.f7474s = i11;
    }

    public u(IOException iOException, n nVar, int i10, int i11) {
        super(iOException, b(i10, i11));
        this.f7473r = nVar;
        this.f7474s = i11;
    }

    public u(String str, IOException iOException, n nVar, int i10, int i11) {
        super(str, iOException, b(i10, i11));
        this.f7473r = nVar;
        this.f7474s = i11;
    }
}
