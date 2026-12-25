package p065e7;

import android.content.Context;
import javax.inject.Provider;
import p008a7.b;
import p008a7.d;
import p079f7.f;
import p079f7.x;
import p093g7.InterfaceC2420d;
import p121i7.a;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f34625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Provider f34626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Provider f34627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f34628d;

    public i(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f34625a = provider;
        this.f34626b = provider2;
        this.f34627c = provider3;
        this.f34628d = provider4;
    }

    public static i a(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new i(provider, provider2, provider3, provider4);
    }

    public static x c(Context context, InterfaceC2420d interfaceC2420d, f fVar, a aVar) {
        return (x) d.c(h.a(context, interfaceC2420d, fVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.f34625a.get(), (InterfaceC2420d) this.f34626b.get(), (f) this.f34627c.get(), (a) this.f34628d.get());
    }
}
