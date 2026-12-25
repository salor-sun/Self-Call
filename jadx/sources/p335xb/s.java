package p335xb;

import Hb.InterfaceC0913a;
import Hb.i;
import Hb.j;
import Na.AbstractC1199u;
import Qb.c;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends E implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f45259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f45260c;

    public s(Type type) {
        i qVar;
        n.g(type, "reflectType");
        this.f45259b = type;
        Type typeU = U();
        if (typeU instanceof Class) {
            qVar = new q((Class) typeU);
        } else if (typeU instanceof TypeVariable) {
            qVar = new F((TypeVariable) typeU);
        } else {
            if (!(typeU instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + typeU.getClass() + "): " + typeU);
            }
            Type rawType = ((ParameterizedType) typeU).getRawType();
            n.e(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            qVar = new q((Class) rawType);
        }
        this.f45260c = qVar;
    }

    @Override // Hb.j
    public List B() {
        List listH = AbstractC3126f.h(U());
        E.a aVar = E.f45211a;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listH, 10));
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.a((Type) it.next()));
        }
        return arrayList;
    }

    @Override // Hb.InterfaceC0916d
    public boolean G() {
        return false;
    }

    @Override // Hb.j
    public String I() {
        return U().toString();
    }

    @Override // Hb.j
    public String L() {
        throw new UnsupportedOperationException("Type not found: " + U());
    }

    @Override // p335xb.E
    public Type U() {
        return this.f45259b;
    }

    @Override // Hb.j
    public i d() {
        return this.f45260c;
    }

    @Override // Hb.InterfaceC0916d
    public Collection getAnnotations() {
        return AbstractC1199u.l();
    }

    @Override // p335xb.E, Hb.InterfaceC0916d
    public InterfaceC0913a h(c cVar) {
        n.g(cVar, "fqName");
        return null;
    }

    @Override // Hb.j
    public boolean v() {
        Type typeU = U();
        if (typeU instanceof Class) {
            TypeVariable[] typeParameters = ((Class) typeU).getTypeParameters();
            n.f(typeParameters, "getTypeParameters(...)");
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }
}
