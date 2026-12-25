package p121i7;

import p008a7.b;
import p008a7.d;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f37712a = new c();
    }

    public static c a() {
        return a.f37712a;
    }

    public static p121i7.a b() {
        return (p121i7.a) d.c(b.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p121i7.a get() {
        return b();
    }
}
