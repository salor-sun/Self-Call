package p181mb;

import Ma.g;
import Na.AbstractC1199u;
import Na.O;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p335xb.AbstractC3126f;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f39516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f39517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EnumC0522a f39518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f39519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f39520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f39521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f39522g;

    /* JADX INFO: renamed from: mb.a$a, reason: collision with other inner class name */
    public enum EnumC0522a {
        CALL_BY_NAME,
        POSITIONAL_CALL;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f39526t = Ta.a.a(a());
    }

    public enum b {
        JAVA,
        KOTLIN;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f39530t = Ta.a.a(a());
    }

    public a(Class cls, List list, EnumC0522a enumC0522a, b bVar, List list2) {
        n.g(cls, "jClass");
        n.g(list, "parameterNames");
        n.g(enumC0522a, "callMode");
        n.g(bVar, "origin");
        n.g(list2, "methods");
        this.f39516a = cls;
        this.f39517b = list;
        this.f39518c = enumC0522a;
        this.f39519d = list2;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Method) it.next()).getGenericReturnType());
        }
        this.f39520e = arrayList;
        List list3 = this.f39519d;
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            n.d(returnType);
            Class<?> clsK = AbstractC3126f.k(returnType);
            if (clsK != null) {
                returnType = clsK;
            }
            arrayList2.add(returnType);
        }
        this.f39521f = arrayList2;
        List list4 = this.f39519d;
        ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(list4, 10));
        Iterator it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Method) it3.next()).getDefaultValue());
        }
        this.f39522g = arrayList3;
        if (this.f39518c == EnumC0522a.POSITIONAL_CALL && bVar == b.JAVA && !AbstractC1199u.C0(this.f39517b, "value").isEmpty()) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    @Override // p181mb.h
    public List a() {
        return this.f39520e;
    }

    @Override // p181mb.h
    public /* bridge */ /* synthetic */ Member b() {
        return (Member) f();
    }

    @Override // p181mb.h
    public boolean c() {
        return h.a.b(this);
    }

    public void d(Object[] objArr) {
        h.a.a(this, objArr);
    }

    @Override // p181mb.h
    public Type e() {
        return this.f39516a;
    }

    public Void f() {
        return null;
    }

    @Override // p181mb.h
    public Object t(Object[] objArr) {
        n.g(objArr, "args");
        d(objArr);
        ArrayList arrayList = new ArrayList(objArr.length);
        int length = objArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            Object obj = objArr[i10];
            int i12 = i11 + 1;
            Object objQ = (obj == null && this.f39518c == EnumC0522a.CALL_BY_NAME) ? this.f39522g.get(i11) : f.q(obj, (Class) this.f39521f.get(i11));
            if (objQ == null) {
                f.p(i11, (String) this.f39517b.get(i11), (Class) this.f39521f.get(i11));
                throw new g();
            }
            arrayList.add(objQ);
            i10++;
            i11 = i12;
        }
        return f.g(this.f39516a, O.r(AbstractC1199u.c1(this.f39517b, arrayList)), this.f39519d);
    }

    public /* synthetic */ a(Class cls, List list, EnumC0522a enumC0522a, b bVar, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 16) != 0) {
            list2 = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                list2.add(cls.getDeclaredMethod((String) it.next(), null));
            }
        }
        this(cls, list, enumC0522a, bVar, list2);
    }
}
