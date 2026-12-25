package p181mb;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f39555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f39556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type f39557c;

    public static final class a extends k implements g {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f39558d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Method method, Object obj) {
            super(method, AbstractC1199u.l(), null);
            n.g(method, "unboxMethod");
            this.f39558d = obj;
        }

        @Override // p181mb.h
        public Object t(Object[] objArr) {
            n.g(objArr, "args");
            f(objArr);
            return d(this.f39558d, objArr);
        }
    }

    public static final class b extends k {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Method method) {
            super(method, AbstractC1199u.e(method.getDeclaringClass()), null);
            n.g(method, "unboxMethod");
        }

        @Override // p181mb.h
        public Object t(Object[] objArr) {
            n.g(objArr, "args");
            f(objArr);
            Object obj = objArr[0];
            i.d dVar = i.f39540e;
            return d(obj, objArr.length <= 1 ? new Object[0] : AbstractC1193n.s(objArr, 1, objArr.length));
        }
    }

    public /* synthetic */ k(Method method, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(method, list);
    }

    @Override // p181mb.h
    public final List a() {
        return this.f39556b;
    }

    @Override // p181mb.h
    public boolean c() {
        return h.a.b(this);
    }

    protected final Object d(Object obj, Object[] objArr) {
        n.g(objArr, "args");
        return this.f39555a.invoke(obj, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // p181mb.h
    public final Type e() {
        return this.f39557c;
    }

    public void f(Object[] objArr) {
        h.a.a(this, objArr);
    }

    @Override // p181mb.h
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Method b() {
        return null;
    }

    private k(Method method, List list) {
        this.f39555a = method;
        this.f39556b = list;
        Class<?> returnType = method.getReturnType();
        n.f(returnType, "getReturnType(...)");
        this.f39557c = returnType;
    }
}
