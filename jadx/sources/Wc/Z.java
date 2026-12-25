package Wc;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
final class Z extends C1571f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Socket f18319o;

    public Z(Socket socket) {
        p026bb.n.g(socket, "socket");
        this.f18319o = socket;
    }

    @Override // Wc.C1571f
    protected void B() {
        try {
            this.f18319o.close();
        } catch (AssertionError e10) {
            if (!K.e(e10)) {
                throw e10;
            }
            L.f18281a.log(Level.WARNING, "Failed to close timed out socket " + this.f18319o, (Throwable) e10);
        } catch (Exception e11) {
            L.f18281a.log(Level.WARNING, "Failed to close timed out socket " + this.f18319o, (Throwable) e11);
        }
    }

    @Override // Wc.C1571f
    protected IOException x(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
