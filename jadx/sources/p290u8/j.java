package p290u8;

import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f43547a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Function1 f43548b;

    private j() {
    }

    public final void a(String str) {
        n.g(str, "reason");
        try {
            Function1 function1 = f43548b;
            if (function1 != null) {
                function1.c(str);
            }
        } catch (Throwable unused) {
        }
    }

    public final void b(Function1 function1) {
        f43548b = function1;
    }
}
