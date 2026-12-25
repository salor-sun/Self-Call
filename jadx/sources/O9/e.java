package O9;

import Na.O;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p125ib.j;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    private final a e(Class cls) {
        try {
            final Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return new a() { // from class: O9.c
                @Override // O9.a
                public final Object a() {
                    return e.f(declaredConstructor);
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object f(Constructor constructor) {
        return constructor.newInstance(null);
    }

    private final a g(p125ib.d dVar) {
        Iterator it = dVar.i().iterator();
        boolean z10 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                break;
            }
            Object next = it.next();
            List listB = ((p125ib.g) next).b();
            if (listB == null || !listB.isEmpty()) {
                Iterator it2 = listB.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!((j) it2.next()).C()) {
                        }
                    }
                }
            }
            if (!z10) {
                z10 = true;
                obj = next;
            }
            obj = null;
            break;
        }
        final p125ib.g gVar = (p125ib.g) obj;
        if (gVar == null) {
            return null;
        }
        return new a() { // from class: O9.d
            @Override // O9.a
            public final Object a() {
                return e.h(gVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h(p125ib.g gVar) {
        return gVar.u(O.i());
    }

    private final a i(Class cls) {
        final i iVarD = i.f12355a.d(cls);
        return new a() { // from class: O9.b
            @Override // O9.a
            public final Object a() {
                return e.j(iVarD);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object j(i iVar) {
        return iVar.a();
    }

    public final a d(p125ib.d dVar) {
        n.g(dVar, "clazz");
        a aVarE = e(Za.a.b(dVar));
        return (aVarE == null && (aVarE = g(dVar)) == null) ? i(Za.a.b(dVar)) : aVarE;
    }
}
