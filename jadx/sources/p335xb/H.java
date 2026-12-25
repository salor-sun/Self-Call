package p335xb;

import Hb.C;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class H extends E implements C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WildcardType f45217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection f45218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f45219d;

    public H(WildcardType wildcardType) {
        n.g(wildcardType, "reflectType");
        this.f45217b = wildcardType;
        this.f45218c = AbstractC1199u.l();
    }

    @Override // Hb.InterfaceC0916d
    public boolean G() {
        return this.f45219d;
    }

    @Override // Hb.C
    public boolean P() {
        Type[] upperBounds = U().getUpperBounds();
        n.f(upperBounds, "getUpperBounds(...)");
        return !n.c(AbstractC1193n.S(upperBounds), Object.class);
    }

    @Override // Hb.C
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public E y() {
        Type[] upperBounds = U().getUpperBounds();
        Type[] lowerBounds = U().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + U());
        }
        if (lowerBounds.length == 1) {
            E.a aVar = E.f45211a;
            n.d(lowerBounds);
            Object objV0 = AbstractC1193n.v0(lowerBounds);
            n.f(objV0, "single(...)");
            return aVar.a((Type) objV0);
        }
        if (upperBounds.length == 1) {
            n.d(upperBounds);
            Type type = (Type) AbstractC1193n.v0(upperBounds);
            if (!n.c(type, Object.class)) {
                E.a aVar2 = E.f45211a;
                n.d(type);
                return aVar2.a(type);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p335xb.E
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public WildcardType U() {
        return this.f45217b;
    }

    @Override // Hb.InterfaceC0916d
    public Collection getAnnotations() {
        return this.f45218c;
    }
}
