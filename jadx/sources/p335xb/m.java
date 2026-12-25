package p335xb;

import Hb.f;
import Na.AbstractC1199u;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends E implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f45245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E f45246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Collection f45247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f45248e;

    public m(Type type) {
        E eA;
        n.g(type, "reflectType");
        this.f45245b = type;
        Type typeU = U();
        if (!(typeU instanceof GenericArrayType)) {
            if (typeU instanceof Class) {
                Class cls = (Class) typeU;
                if (cls.isArray()) {
                    E.a aVar = E.f45211a;
                    Class<?> componentType = cls.getComponentType();
                    n.f(componentType, "getComponentType(...)");
                    eA = aVar.a(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + U().getClass() + "): " + U());
        }
        E.a aVar2 = E.f45211a;
        Type genericComponentType = ((GenericArrayType) typeU).getGenericComponentType();
        n.f(genericComponentType, "getGenericComponentType(...)");
        eA = aVar2.a(genericComponentType);
        this.f45246c = eA;
        this.f45247d = AbstractC1199u.l();
    }

    @Override // Hb.InterfaceC0916d
    public boolean G() {
        return this.f45248e;
    }

    @Override // p335xb.E
    protected Type U() {
        return this.f45245b;
    }

    @Override // Hb.f
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public E j() {
        return this.f45246c;
    }

    @Override // Hb.InterfaceC0916d
    public Collection getAnnotations() {
        return this.f45247d;
    }
}
