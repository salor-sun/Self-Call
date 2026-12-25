package G5;

import com.facebook.react.bridge.AssertionException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f6382a = new b();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6383a;

        static {
            int[] iArr = new int[G5.a.values().length];
            try {
                iArr[G5.a.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[G5.a.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6383a = iArr;
        }
    }

    private b() {
    }

    public static final void a(String str, G5.a aVar) {
        n.g(str, "name");
        n.g(aVar, "logLevel");
        if (I5.a.f7557f) {
            f6382a.c(str, aVar);
        }
    }

    public static /* synthetic */ void b(String str, G5.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = G5.a.WARNING;
        }
        a(str, aVar);
    }

    private final void c(String str, G5.a aVar) {
        if (I5.a.f7553b) {
            int i10 = a.f6383a[aVar.ordinal()];
            if (i10 == 1) {
                throw new AssertionException(str + " is being executed when app is fully running on the NEW Architecture.");
            }
            if (i10 != 2) {
                throw new Ma.n();
            }
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SOFT_ASSERTIONS, new ReactNoCrashSoftException(str + " is being executed when app is fully running on the NEW Architecture."));
        }
    }
}
