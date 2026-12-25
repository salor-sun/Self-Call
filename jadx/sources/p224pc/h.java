package p224pc;

import Qb.f;
import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p251rb.InterfaceC2951z;
import p308vc.o;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f41539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f41540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection f41541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function1 f41542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f[] f41543e;

    static final class a implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f41544q = new a();

        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void c(InterfaceC2951z interfaceC2951z) {
            n.g(interfaceC2951z, "<this>");
            return null;
        }
    }

    static final class b implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f41545q = new b();

        b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void c(InterfaceC2951z interfaceC2951z) {
            n.g(interfaceC2951z, "<this>");
            return null;
        }
    }

    static final class c implements Function1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f41546q = new c();

        c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void c(InterfaceC2951z interfaceC2951z) {
            n.g(interfaceC2951z, "<this>");
            return null;
        }
    }

    private h(f fVar, o oVar, Collection collection, Function1 function1, f... fVarArr) {
        this.f41539a = fVar;
        this.f41540b = oVar;
        this.f41541c = collection;
        this.f41542d = function1;
        this.f41543e = fVarArr;
    }

    public final g a(InterfaceC2951z interfaceC2951z) {
        n.g(interfaceC2951z, "functionDescriptor");
        for (f fVar : this.f41543e) {
            String strA = fVar.a(interfaceC2951z);
            if (strA != null) {
                return new g.b(strA);
            }
        }
        String str = (String) this.f41542d.c(interfaceC2951z);
        return str != null ? new g.b(str) : g.c.f41538b;
    }

    public final boolean b(InterfaceC2951z interfaceC2951z) {
        n.g(interfaceC2951z, "functionDescriptor");
        if (this.f41539a != null && !n.c(interfaceC2951z.getName(), this.f41539a)) {
            return false;
        }
        if (this.f41540b != null) {
            String strF = interfaceC2951z.getName().f();
            n.f(strF, "asString(...)");
            if (!this.f41540b.d(strF)) {
                return false;
            }
        }
        Collection collection = this.f41541c;
        return collection == null || collection.contains(interfaceC2951z.getName());
    }

    public /* synthetic */ h(f fVar, f[] fVarArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, fVarArr, (i10 & 4) != 0 ? a.f41544q : function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(f fVar, f[] fVarArr, Function1 function1) {
        this(fVar, (o) null, (Collection) null, function1, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
        n.g(fVar, "name");
        n.g(fVarArr, "checks");
        n.g(function1, "additionalChecks");
    }

    public /* synthetic */ h(o oVar, f[] fVarArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar, fVarArr, (i10 & 4) != 0 ? b.f41545q : function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(o oVar, f[] fVarArr, Function1 function1) {
        this((f) null, oVar, (Collection) null, function1, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
        n.g(oVar, "regex");
        n.g(fVarArr, "checks");
        n.g(function1, "additionalChecks");
    }

    public /* synthetic */ h(Collection collection, f[] fVarArr, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(collection, fVarArr, (i10 & 4) != 0 ? c.f41546q : function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(Collection collection, f[] fVarArr, Function1 function1) {
        this((f) null, (o) null, collection, function1, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
        n.g(collection, "nameList");
        n.g(fVarArr, "checks");
        n.g(function1, "additionalChecks");
    }
}
