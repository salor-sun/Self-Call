package Wc;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f18281a = Logger.getLogger("okio.Okio");

    public static final Y b(File file) {
        p026bb.n.g(file, "<this>");
        return K.h(new FileOutputStream(file, true));
    }

    public static final boolean c(AssertionError assertionError) {
        p026bb.n.g(assertionError, "<this>");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? p308vc.q.T(message, "getsockname failed", false, 2, null) : false) {
                return true;
            }
        }
        return false;
    }

    public static final Y d(File file, boolean z10) {
        p026bb.n.g(file, "<this>");
        return K.h(new FileOutputStream(file, z10));
    }

    public static final Y e(OutputStream outputStream) {
        p026bb.n.g(outputStream, "<this>");
        return new P(outputStream, new b0());
    }

    public static final Y f(Socket socket) throws IOException {
        p026bb.n.g(socket, "<this>");
        Z z10 = new Z(socket);
        OutputStream outputStream = socket.getOutputStream();
        p026bb.n.f(outputStream, "getOutputStream(...)");
        return z10.z(new P(outputStream, z10));
    }

    public static /* synthetic */ Y g(File file, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return K.g(file, z10);
    }

    public static final a0 h(File file) {
        p026bb.n.g(file, "<this>");
        return new C1586v(new FileInputStream(file), b0.f18324e);
    }

    public static final a0 i(InputStream inputStream) {
        p026bb.n.g(inputStream, "<this>");
        return new C1586v(inputStream, new b0());
    }

    public static final a0 j(Socket socket) throws IOException {
        p026bb.n.g(socket, "<this>");
        Z z10 = new Z(socket);
        InputStream inputStream = socket.getInputStream();
        p026bb.n.f(inputStream, "getInputStream(...)");
        return z10.A(new C1586v(inputStream, z10));
    }
}
