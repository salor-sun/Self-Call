package p125ib;

import Ma.o;
import Na.AbstractC1199u;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class s implements TypeVariable, Type {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final o f37763q;

    public s(o oVar) {
        n.g(oVar, "typeParameter");
        this.f37763q = oVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) obj;
        return n.c(getName(), typeVariable.getName()) && n.c(getGenericDeclaration(), typeVariable.getGenericDeclaration());
    }

    @Override // java.lang.reflect.TypeVariable
    public Type[] getBounds() {
        List upperBounds = this.f37763q.getUpperBounds();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(upperBounds, 10));
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(t.c((n) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public GenericDeclaration getGenericDeclaration() {
        throw new o("An operation is not implemented: " + ("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f37763q));
    }

    @Override // java.lang.reflect.TypeVariable
    public String getName() {
        return this.f37763q.getName();
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        return getName();
    }

    public int hashCode() {
        return getName().hashCode() ^ getGenericDeclaration().hashCode();
    }

    public String toString() {
        return getTypeName();
    }
}
