package p321wb;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import p026bb.AbstractC1945c;
import p026bb.n;
import p335xb.AbstractC3126f;

/* JADX INFO: loaded from: classes2.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f45089a = new m();

    private m() {
    }

    public final String a(Constructor constructor) {
        n.g(constructor, "constructor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Iterator itA = AbstractC1945c.a(constructor.getParameterTypes());
        while (itA.hasNext()) {
            Class cls = (Class) itA.next();
            n.d(cls);
            sb2.append(AbstractC3126f.f(cls));
        }
        sb2.append(")V");
        String string = sb2.toString();
        n.f(string, "toString(...)");
        return string;
    }

    public final String b(Field field) {
        n.g(field, "field");
        Class<?> type = field.getType();
        n.f(type, "getType(...)");
        return AbstractC3126f.f(type);
    }

    public final String c(Method method) {
        n.g(method, "method");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Iterator itA = AbstractC1945c.a(method.getParameterTypes());
        while (itA.hasNext()) {
            Class cls = (Class) itA.next();
            n.d(cls);
            sb2.append(AbstractC3126f.f(cls));
        }
        sb2.append(")");
        Class<?> returnType = method.getReturnType();
        n.f(returnType, "getReturnType(...)");
        sb2.append(AbstractC3126f.f(returnType));
        String string = sb2.toString();
        n.f(string, "toString(...)");
        return string;
    }
}
