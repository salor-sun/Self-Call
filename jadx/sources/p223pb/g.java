package p223pb;

import Na.AbstractC1199u;
import Qb.c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f41517c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final g f41518d = new g(AbstractC1199u.o(f.a.f41513f, f.d.f41516f, f.b.f41514f, f.c.f41515f));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f41519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f41520b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a() {
            return g.f41518d;
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f41521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f41522b;

        public b(f fVar, int i10) {
            n.g(fVar, "kind");
            this.f41521a = fVar;
            this.f41522b = i10;
        }

        public final f a() {
            return this.f41521a;
        }

        public final int b() {
            return this.f41522b;
        }

        public final f c() {
            return this.f41521a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return n.c(this.f41521a, bVar.f41521a) && this.f41522b == bVar.f41522b;
        }

        public int hashCode() {
            return (this.f41521a.hashCode() * 31) + Integer.hashCode(this.f41522b);
        }

        public String toString() {
            return "KindWithArity(kind=" + this.f41521a + ", arity=" + this.f41522b + ')';
        }
    }

    public g(List list) {
        n.g(list, "kinds");
        this.f41519a = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            c cVarB = ((f) obj).b();
            Object arrayList = linkedHashMap.get(cVarB);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cVarB, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f41520b = linkedHashMap;
    }

    private final Integer d(String str) {
        if (str.length() == 0) {
            return null;
        }
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int iCharAt = str.charAt(i11) - '0';
            if (iCharAt < 0 || iCharAt >= 10) {
                return null;
            }
            i10 = (i10 * 10) + iCharAt;
        }
        return Integer.valueOf(i10);
    }

    public final f b(c cVar, String str) {
        n.g(cVar, "packageFqName");
        n.g(str, "className");
        b bVarC = c(cVar, str);
        if (bVarC != null) {
            return bVarC.c();
        }
        return null;
    }

    public final b c(c cVar, String str) {
        n.g(cVar, "packageFqName");
        n.g(str, "className");
        List<f> list = (List) this.f41520b.get(cVar);
        if (list == null) {
            return null;
        }
        for (f fVar : list) {
            if (q.N(str, fVar.a(), false, 2, null)) {
                String strSubstring = str.substring(fVar.a().length());
                n.f(strSubstring, "substring(...)");
                Integer numD = d(strSubstring);
                if (numD != null) {
                    return new b(fVar, numD.intValue());
                }
            }
        }
        return null;
    }
}
