package p335xb;

import Hb.w;
import Hb.x;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends y implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f45210a;

    public D(Object obj) {
        n.g(obj, "recordComponent");
        this.f45210a = obj;
    }

    @Override // p335xb.y
    public Member V() throws IllegalAccessException, InvocationTargetException {
        Method methodC = C3121a.f45220a.c(this.f45210a);
        if (methodC != null) {
            return methodC;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // Hb.w
    public boolean a() {
        return false;
    }

    @Override // Hb.w
    public x getType() throws IllegalAccessException, InvocationTargetException {
        Class clsD = C3121a.f45220a.d(this.f45210a);
        if (clsD != null) {
            return new s(clsD);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
