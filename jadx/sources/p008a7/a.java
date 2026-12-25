package p008a7;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Provider {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f19949c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Provider f19950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f19951b = f19949c;

    private a(Provider provider) {
        this.f19950a = provider;
    }

    public static Provider a(Provider provider) {
        d.b(provider);
        return provider instanceof a ? provider : new a(provider);
    }

    public static Object b(Object obj, Object obj2) {
        if (obj == f19949c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object obj;
        Object obj2 = this.f19951b;
        Object obj3 = f19949c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f19951b;
                if (obj == obj3) {
                    obj = this.f19950a.get();
                    this.f19951b = b(this.f19951b, obj);
                    this.f19950a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
