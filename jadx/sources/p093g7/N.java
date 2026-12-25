package p093g7;

import javax.inject.Provider;
import p008a7.b;
import p121i7.a;

/* JADX INFO: loaded from: classes2.dex */
public final class N implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f35878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f35879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f35880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f35881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f35882e;

    public N(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f35878a = provider;
        this.f35879b = provider2;
        this.f35880c = provider3;
        this.f35881d = provider4;
        this.f35882e = provider5;
    }

    public static N a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new N(provider, provider2, provider3, provider4, provider5);
    }

    public static M c(a aVar, a aVar2, Object obj, Object obj2, Provider provider) {
        return new M(aVar, aVar2, (AbstractC2421e) obj, (U) obj2, provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public M get() {
        return c((a) this.f35878a.get(), (a) this.f35879b.get(), this.f35880c.get(), this.f35881d.get(), this.f35882e);
    }
}
