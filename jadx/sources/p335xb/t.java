package p335xb;

import Hb.k;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends y implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Constructor f45261a;

    public t(Constructor constructor) {
        n.g(constructor, "member");
        this.f45261a = constructor;
    }

    @Override // p335xb.y
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Constructor V() {
        return this.f45261a;
    }

    @Override // Hb.z
    public List getTypeParameters() {
        TypeVariable[] typeParameters = V().getTypeParameters();
        n.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new F(typeVariable));
        }
        return arrayList;
    }

    @Override // Hb.k
    public List k() {
        Type[] genericParameterTypes = V().getGenericParameterTypes();
        n.d(genericParameterTypes);
        if (genericParameterTypes.length == 0) {
            return AbstractC1199u.l();
        }
        Class declaringClass = V().getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            genericParameterTypes = (Type[]) AbstractC1193n.s(genericParameterTypes, 1, genericParameterTypes.length);
        }
        Annotation[][] parameterAnnotations = V().getParameterAnnotations();
        if (parameterAnnotations.length < genericParameterTypes.length) {
            throw new IllegalStateException("Illegal generic signature: " + V());
        }
        if (parameterAnnotations.length > genericParameterTypes.length) {
            n.d(parameterAnnotations);
            parameterAnnotations = (Annotation[][]) AbstractC1193n.s(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
        }
        n.d(genericParameterTypes);
        n.d(parameterAnnotations);
        return W(genericParameterTypes, parameterAnnotations, V().isVarArgs());
    }
}
