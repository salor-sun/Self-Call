package p079f7;

import java.util.concurrent.Executor;
import javax.inject.Provider;
import p008a7.b;
import p093g7.InterfaceC2420d;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f35578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f35579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f35580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f35581d;

    public w(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f35578a = provider;
        this.f35579b = provider2;
        this.f35580c = provider3;
        this.f35581d = provider4;
    }

    public static w a(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new w(provider, provider2, provider3, provider4);
    }

    public static v c(Executor executor, InterfaceC2420d interfaceC2420d, x xVar, p107h7.b bVar) {
        return new v(executor, interfaceC2420d, xVar, bVar);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((Executor) this.f35578a.get(), (InterfaceC2420d) this.f35579b.get(), (x) this.f35580c.get(), (p107h7.b) this.f35581d.get());
    }
}
