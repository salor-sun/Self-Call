package Y6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements p008a7.b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final k f18964a = new k();
    }

    public static k a() {
        return a.f18964a;
    }

    public static Executor b() {
        return (Executor) p008a7.d.c(j.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return b();
    }
}
