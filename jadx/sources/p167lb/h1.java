package p167lb;

import Na.AbstractC1193n;
import java.lang.reflect.Method;
import p026bb.n;
import p335xb.AbstractC3126f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence a(Class cls) {
        n.d(cls);
        return AbstractC3126f.f(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        n.f(parameterTypes, "getParameterTypes(...)");
        sb2.append(AbstractC1193n.n0(parameterTypes, "", "(", ")", 0, null, g1.f39058q, 24, null));
        Class<?> returnType = method.getReturnType();
        n.f(returnType, "getReturnType(...)");
        sb2.append(AbstractC3126f.f(returnType));
        return sb2.toString();
    }
}
