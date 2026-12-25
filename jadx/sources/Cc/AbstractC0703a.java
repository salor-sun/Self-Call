package Cc;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: Cc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0703a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final D f2617a = new D("CLOSED");

    public static final AbstractC0704b b(AbstractC0704b abstractC0704b) {
        while (true) {
            Object objG = abstractC0704b.g();
            if (objG == f2617a) {
                return abstractC0704b;
            }
            AbstractC0704b abstractC0704b2 = (AbstractC0704b) objG;
            if (abstractC0704b2 != null) {
                abstractC0704b = abstractC0704b2;
            } else if (abstractC0704b.m()) {
                return abstractC0704b;
            }
        }
    }

    public static final Object c(A a10, long j10, Function2 function2) {
        while (true) {
            if (a10.f2601c >= j10 && !a10.k()) {
                return B.a(a10);
            }
            Object objG = a10.g();
            if (objG == f2617a) {
                return B.a(f2617a);
            }
            A a11 = (A) ((AbstractC0704b) objG);
            if (a11 == null) {
                a11 = (A) function2.w(Long.valueOf(a10.f2601c + 1), a10);
                if (a10.o(a11)) {
                    if (a10.k()) {
                        a10.n();
                    }
                }
            }
            a10 = a11;
        }
    }
}
