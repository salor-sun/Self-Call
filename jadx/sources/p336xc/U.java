package p336xc;

import Cc.E;
import Cc.t;

/* JADX INFO: loaded from: classes2.dex */
public abstract class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f45324a = E.f("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final X f45325b = b();

    public static final X a() {
        return f45325b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final X b() {
        if (!f45324a) {
            return T.f45319y;
        }
        G0 g0C = C3134c0.c();
        return (t.c(g0C) || !(g0C instanceof X)) ? T.f45319y : (X) g0C;
    }
}
