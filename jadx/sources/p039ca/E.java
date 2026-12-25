package p039ca;

import L9.c;
import L9.e;
import L9.l;
import L9.w;
import Na.AbstractC1199u;
import T9.p;
import Za.a;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.Enumerable;
import java.lang.reflect.Field;
import p026bb.n;
import p125ib.d;
import p125ib.g;
import p125ib.j;

/* JADX INFO: loaded from: classes2.dex */
public final class E extends AbstractC1988x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f27838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Enum[] f27839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f27840c;

    public E(d dVar) {
        n.g(dVar, "enumClass");
        this.f27838a = dVar;
        Object[] enumConstants = a.b(dVar).getEnumConstants();
        if (enumConstants == null) {
            throw new IllegalArgumentException("Passed type is not an enum type");
        }
        Enum[] enumArr = (Enum[]) enumConstants;
        if (enumArr.length == 0) {
            throw new IllegalArgumentException("Passed enum type is empty");
        }
        this.f27839b = enumArr;
        g gVarB = l.b(dVar);
        if (gVarB == null) {
            throw new IllegalArgumentException("Cannot convert js value to enum without the primary constructor");
        }
        this.f27840c = gVarB;
        if (Enumerable.class.isAssignableFrom(a.b(dVar))) {
            return;
        }
        p095g9.d.b(e.a(), "Enum '" + dVar + "' should inherit from " + p026bb.E.b(Enumerable.class) + ".", null, 2, null);
    }

    private final Enum g(Object obj, Enum[] enumArr, String str) throws NoSuchFieldException {
        Enum r10;
        Field declaredField = a.b(this.f27838a).getDeclaredField(str);
        if (declaredField == null) {
            throw new IllegalArgumentException(("Cannot find a property for " + str + " parameter").toString());
        }
        declaredField.setAccessible(true);
        Class<?> type = declaredField.getType();
        n.d(type);
        Object objK = k(obj, type);
        int length = enumArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                r10 = null;
                break;
            }
            r10 = enumArr[i10];
            if (n.c(declaredField.get(r10), objK)) {
                break;
            }
            i10++;
        }
        if (r10 != null) {
            return r10;
        }
        throw new IllegalArgumentException(("Couldn't convert '" + obj + "' to " + this.f27838a.A() + " where " + str + " is the enum parameter").toString());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    private final Enum h(String str, Enum[] enumArr) throws T9.d {
        for (Enum r10 : enumArr) {
            if (n.c(r10.name(), str)) {
                if (r10 != null) {
                    return r10;
                }
                throw new T9.d(this.f27838a, enumArr, str);
            }
        }
        r10 = null;
        if (r10 != null) {
            return r10;
        }
        throw new T9.d(this.f27838a, enumArr, str);
    }

    private final Object k(Object obj, Class cls) {
        if (obj instanceof Dynamic) {
            return n.c(cls, String.class) ? ((Dynamic) obj).asString() : Integer.valueOf(((Dynamic) obj).asInt());
        }
        if (n.c(cls, String.class)) {
            n.e(obj, "null cannot be cast to non-null type kotlin.String");
            return (String) obj;
        }
        if (obj instanceof Double) {
            return Integer.valueOf((int) ((Number) obj).doubleValue());
        }
        n.e(obj, "null cannot be cast to non-null type kotlin.Int");
        return (Integer) obj;
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return ExpectedType.INSTANCE.b();
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Enum e(Object obj, c cVar, boolean z10) throws p {
        n.g(obj, "value");
        if (this.f27840c.b().isEmpty()) {
            return h((String) obj, this.f27839b);
        }
        if (this.f27840c.b().size() != 1) {
            throw new p(p026bb.E.b(obj.getClass()), this.f27838a, null, 4, null);
        }
        Enum[] enumArr = this.f27839b;
        String name = ((j) AbstractC1199u.j0(this.f27840c.b())).getName();
        n.d(name);
        return g(obj, enumArr, name);
    }

    @Override // p039ca.AbstractC1988x
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Enum f(Dynamic dynamic, c cVar, boolean z10) throws p, DynamicCastException {
        n.g(dynamic, "value");
        if (this.f27840c.b().isEmpty()) {
            String strAsString = dynamic.asString();
            if (strAsString != null) {
                return h(strAsString, this.f27839b);
            }
            throw new DynamicCastException(p026bb.E.b(String.class));
        }
        if (this.f27840c.b().size() != 1) {
            throw new p(w.a(dynamic.getType()), this.f27838a, null, 4, null);
        }
        Enum[] enumArr = this.f27839b;
        String name = ((j) AbstractC1199u.j0(this.f27840c.b())).getName();
        n.d(name);
        return g(dynamic, enumArr, name);
    }
}
