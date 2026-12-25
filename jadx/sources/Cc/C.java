package Cc;

/* JADX INFO: loaded from: classes2.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final StackTraceElement f2602a = new p000a.a().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2604c;

    static {
        Object objB;
        Object objB2;
        try {
            Ma.q.a aVar = Ma.q.f10928r;
            objB = Ma.q.b(Sa.a.class.getCanonicalName());
        } catch (Throwable th) {
            Ma.q.a aVar2 = Ma.q.f10928r;
            objB = Ma.q.b(Ma.r.a(th));
        }
        if (Ma.q.d(objB) != null) {
            objB = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f2603b = (String) objB;
        try {
            objB2 = Ma.q.b(C.class.getCanonicalName());
        } catch (Throwable th2) {
            Ma.q.a aVar3 = Ma.q.f10928r;
            objB2 = Ma.q.b(Ma.r.a(th2));
        }
        if (Ma.q.d(objB2) != null) {
            objB2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f2604c = (String) objB2;
    }

    public static final Throwable a(Throwable th) {
        return th;
    }
}
