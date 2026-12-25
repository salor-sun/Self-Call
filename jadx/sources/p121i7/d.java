package p121i7;

import p008a7.b;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f37713a = new d();
    }

    public static d a() {
        return a.f37713a;
    }

    public static p121i7.a c() {
        return (p121i7.a) p008a7.d.c(b.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p121i7.a get() {
        return c();
    }
}
