package p065e7;

import javax.inject.Provider;
import p008a7.b;
import p008a7.d;
import p079f7.f;
import p121i7.a;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f34624a;

    public g(Provider provider) {
        this.f34624a = provider;
    }

    public static f a(a aVar) {
        return (f) d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(Provider provider) {
        return new g(provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f get() {
        return a((a) this.f34624a.get());
    }
}
