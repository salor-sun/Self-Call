package p335xb;

import Hb.InterfaceC0914b;
import Hb.r;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends y implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f45265a;

    public z(Method method) {
        n.g(method, "member");
        this.f45265a = method;
    }

    @Override // Hb.r
    public boolean Q() {
        return l() != null;
    }

    @Override // p335xb.y
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Method V() {
        return this.f45265a;
    }

    @Override // Hb.r
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public E e() {
        E.a aVar = E.f45211a;
        Type genericReturnType = V().getGenericReturnType();
        n.f(genericReturnType, "getGenericReturnType(...)");
        return aVar.a(genericReturnType);
    }

    @Override // Hb.z
    public List getTypeParameters() {
        TypeVariable<Method>[] typeParameters = V().getTypeParameters();
        n.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new F(typeVariable));
        }
        return arrayList;
    }

    @Override // Hb.r
    public List k() {
        Type[] genericParameterTypes = V().getGenericParameterTypes();
        n.f(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = V().getParameterAnnotations();
        n.f(parameterAnnotations, "getParameterAnnotations(...)");
        return W(genericParameterTypes, parameterAnnotations, V().isVarArgs());
    }

    @Override // Hb.r
    public InterfaceC0914b l() {
        Object defaultValue = V().getDefaultValue();
        if (defaultValue != null) {
            return AbstractC3128h.f45241b.a(defaultValue, null);
        }
        return null;
    }
}
