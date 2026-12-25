package Qb;

import p026bb.n;
import p308vc.o;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f13840a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o f13841b = new o("[^\\p{L}\\p{Digit}]");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f13842c = "$context_receiver";

    private g() {
    }

    public static final f a(int i10) {
        f fVarL = f.l(f13842c + '_' + i10);
        n.f(fVarL, "identifier(...)");
        return fVarL;
    }

    public static final String b(String str) {
        n.g(str, "name");
        return f13841b.e(str, "_");
    }
}
