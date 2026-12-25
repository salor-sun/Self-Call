package Nc;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f11754a = new f();

    private f() {
    }

    public static final boolean b(String str) {
        n.g(str, "method");
        return (n.c(str, "GET") || n.c(str, "HEAD")) ? false : true;
    }

    public static final boolean e(String str) {
        n.g(str, "method");
        return n.c(str, "POST") || n.c(str, "PUT") || n.c(str, "PATCH") || n.c(str, "PROPPATCH") || n.c(str, "REPORT");
    }

    public final boolean a(String str) {
        n.g(str, "method");
        return n.c(str, "POST") || n.c(str, "PATCH") || n.c(str, "PUT") || n.c(str, "DELETE") || n.c(str, "MOVE");
    }

    public final boolean c(String str) {
        n.g(str, "method");
        return !n.c(str, "PROPFIND");
    }

    public final boolean d(String str) {
        n.g(str, "method");
        return n.c(str, "PROPFIND");
    }
}
