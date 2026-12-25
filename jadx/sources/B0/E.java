package B0;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0689h f937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f941e;

    public /* synthetic */ E(AbstractC0689h abstractC0689h, r rVar, int i10, int i11, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0689h, rVar, i10, i11, obj);
    }

    public static /* synthetic */ E b(E e10, AbstractC0689h abstractC0689h, r rVar, int i10, int i11, Object obj, int i12, Object obj2) {
        if ((i12 & 1) != 0) {
            abstractC0689h = e10.f937a;
        }
        if ((i12 & 2) != 0) {
            rVar = e10.f938b;
        }
        if ((i12 & 4) != 0) {
            i10 = e10.f939c;
        }
        if ((i12 & 8) != 0) {
            i11 = e10.f940d;
        }
        if ((i12 & 16) != 0) {
            obj = e10.f941e;
        }
        Object obj3 = obj;
        int i13 = i10;
        return e10.a(abstractC0689h, rVar, i13, i11, obj3);
    }

    public final E a(AbstractC0689h abstractC0689h, r rVar, int i10, int i11, Object obj) {
        return new E(abstractC0689h, rVar, i10, i11, obj, null);
    }

    public final AbstractC0689h c() {
        return this.f937a;
    }

    public final int d() {
        return this.f939c;
    }

    public final r e() {
        return this.f938b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return p026bb.n.c(this.f937a, e10.f937a) && p026bb.n.c(this.f938b, e10.f938b) && p.f(this.f939c, e10.f939c) && q.e(this.f940d, e10.f940d) && p026bb.n.c(this.f941e, e10.f941e);
    }

    public int hashCode() {
        AbstractC0689h abstractC0689h = this.f937a;
        int iHashCode = (((((((abstractC0689h == null ? 0 : abstractC0689h.hashCode()) * 31) + this.f938b.hashCode()) * 31) + p.g(this.f939c)) * 31) + q.f(this.f940d)) * 31;
        Object obj = this.f941e;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "TypefaceRequest(fontFamily=" + this.f937a + ", fontWeight=" + this.f938b + ", fontStyle=" + ((Object) p.h(this.f939c)) + ", fontSynthesis=" + ((Object) q.g(this.f940d)) + ", resourceLoaderCacheKey=" + this.f941e + ')';
    }

    private E(AbstractC0689h abstractC0689h, r rVar, int i10, int i11, Object obj) {
        this.f937a = abstractC0689h;
        this.f938b = rVar;
        this.f939c = i10;
        this.f940d = i11;
        this.f941e = obj;
    }
}
