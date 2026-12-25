package p065e7;

import Z6.e;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import p008a7.b;
import p079f7.x;
import p093g7.InterfaceC2420d;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f34619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f34620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f34621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f34622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f34623e;

    public d(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f34619a = provider;
        this.f34620b = provider2;
        this.f34621c = provider3;
        this.f34622d = provider4;
        this.f34623e = provider5;
    }

    public static d a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new d(provider, provider2, provider3, provider4, provider5);
    }

    public static c c(Executor executor, e eVar, x xVar, InterfaceC2420d interfaceC2420d, p107h7.b bVar) {
        return new c(executor, eVar, xVar, interfaceC2420d, bVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Executor) this.f34619a.get(), (e) this.f34620b.get(), (x) this.f34621c.get(), (InterfaceC2420d) this.f34622d.get(), (p107h7.b) this.f34623e.get());
    }
}
