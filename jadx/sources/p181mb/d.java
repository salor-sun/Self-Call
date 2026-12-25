package p181mb;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes2.dex */
class d implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f39534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f39535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f39536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f39537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f39538e;

    public d(Class cls, Map map, Lazy lazy, Lazy lazy2, List list) {
        this.f39534a = cls;
        this.f39535b = map;
        this.f39536c = lazy;
        this.f39537d = lazy2;
        this.f39538e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return f.o(this.f39534a, this.f39535b, this.f39536c, this.f39537d, this.f39538e, obj, method, objArr);
    }
}
