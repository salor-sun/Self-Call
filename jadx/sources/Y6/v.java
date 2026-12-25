package Y6;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements p008a7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f18981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f18982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f18983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f18984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f18985e;

    public v(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f18981a = provider;
        this.f18982b = provider2;
        this.f18983c = provider3;
        this.f18984d = provider4;
        this.f18985e = provider5;
    }

    public static v a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new v(provider, provider2, provider3, provider4, provider5);
    }

    public static t c(p121i7.a aVar, p121i7.a aVar2, p065e7.e eVar, p079f7.r rVar, p079f7.v vVar) {
        return new t(aVar, aVar2, eVar, rVar, vVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((p121i7.a) this.f18981a.get(), (p121i7.a) this.f18982b.get(), (p065e7.e) this.f18983c.get(), (p079f7.r) this.f18984d.get(), (p079f7.v) this.f18985e.get());
    }
}
