package Wc;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: Wc.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1567b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1567b f18322a = new C1567b();

    private C1567b() {
    }

    public final InterfaceC1574i a(Y y10) {
        p026bb.n.g(y10, "sink");
        return K.c(y10);
    }

    public final InterfaceC1575j b(a0 a0Var) {
        p026bb.n.g(a0Var, "source");
        return K.d(a0Var);
    }

    public final Y c(File file) {
        p026bb.n.g(file, "file");
        return L.g(file, false, 1, null);
    }

    public final Y d(OutputStream outputStream) {
        p026bb.n.g(outputStream, "outputStream");
        return K.h(outputStream);
    }

    public final a0 e(InputStream inputStream) {
        p026bb.n.g(inputStream, "inputStream");
        return K.l(inputStream);
    }
}
