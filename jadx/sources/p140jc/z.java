package p140jc;

import Na.AbstractC1199u;
import Wb.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1954l;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.AbstractC2538h0;
import p126ic.C2561y;
import p126ic.L;
import p126ic.M0;
import p126ic.Q;
import p126ic.S;
import p126ic.r0;

/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f38439a = new z();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    private static final class a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f38440q = new c("START", 0);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f38441r = new C0500a("ACCEPT_NULL", 1);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f38442s = new d("UNKNOWN", 2);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f38443t = new b("NOT_NULL", 3);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ a[] f38444u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f38445v;

        /* JADX INFO: renamed from: jc.z$a$a, reason: collision with other inner class name */
        static final class C0500a extends a {
            C0500a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // jc.z.a
            public a f(M0 m10) {
                n.g(m10, "nextType");
                return g(m10);
            }
        }

        static final class b extends a {
            b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // jc.z.a
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public b f(M0 m10) {
                n.g(m10, "nextType");
                return this;
            }
        }

        static final class c extends a {
            c(String str, int i10) {
                super(str, i10, null);
            }

            @Override // jc.z.a
            public a f(M0 m10) {
                n.g(m10, "nextType");
                return g(m10);
            }
        }

        static final class d extends a {
            d(String str, int i10) {
                super(str, i10, null);
            }

            @Override // jc.z.a
            public a f(M0 m10) {
                n.g(m10, "nextType");
                a aVarG = g(m10);
                return aVarG == a.f38441r ? this : aVarG;
            }
        }

        static {
            a[] aVarArrA = a();
            f38444u = aVarArrA;
            f38445v = Ta.a.a(aVarArrA);
        }

        public /* synthetic */ a(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10);
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f38440q, f38441r, f38442s, f38443t};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f38444u.clone();
        }

        public abstract a f(M0 m10);

        protected final a g(M0 m10) {
            n.g(m10, "<this>");
            if (m10.V0()) {
                return f38441r;
            }
            if (m10 instanceof C2561y) {
                ((C2561y) m10).g1();
            }
            return r.f38433a.a(m10) ? f38443t : f38442s;
        }

        private a(String str, int i10) {
            super(str, i10);
        }
    }

    /* synthetic */ class b extends AbstractC1954l implements Function2 {
        b(Object obj) {
            super(2, obj, z.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Boolean w(S s10, S s11) {
            n.g(s10, "p0");
            n.g(s11, "p1");
            return Boolean.valueOf(((z) this.f27342r).g(s10, s11));
        }
    }

    /* synthetic */ class c extends AbstractC1954l implements Function2 {
        c(Object obj) {
            super(2, obj, q.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Boolean w(S s10, S s11) {
            n.g(s10, "p0");
            n.g(s11, "p1");
            return Boolean.valueOf(((q) this.f27342r).b(s10, s11));
        }
    }

    private z() {
    }

    private final Collection c(Collection collection, Function2 function2) {
        ArrayList<AbstractC2530d0> arrayList = new ArrayList(collection);
        Iterator it = arrayList.iterator();
        n.f(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) it.next();
            if (!arrayList.isEmpty()) {
                for (AbstractC2530d0 abstractC2530d1 : arrayList) {
                    if (abstractC2530d1 != abstractC2530d0) {
                        n.d(abstractC2530d1);
                        n.d(abstractC2530d0);
                        if (((Boolean) function2.w(abstractC2530d1, abstractC2530d0)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private final AbstractC2530d0 e(Set set) {
        if (set.size() == 1) {
            return (AbstractC2530d0) AbstractC1199u.H0(set);
        }
        new y(set);
        Set set2 = set;
        Collection collectionC = c(set2, new b(this));
        collectionC.isEmpty();
        AbstractC2530d0 abstractC2530d0B = q.f18265f.b(collectionC);
        if (abstractC2530d0B != null) {
            return abstractC2530d0B;
        }
        Collection collectionC2 = c(collectionC, new c(p.f38427b.a()));
        collectionC2.isEmpty();
        return collectionC2.size() < 2 ? (AbstractC2530d0) AbstractC1199u.H0(collectionC2) : new Q(set2).g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(Set set) {
        return "This collections cannot be empty! input types: " + AbstractC1199u.t0(set, null, null, null, 0, null, null, 63, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g(S s10, S s11) {
        q qVarA = p.f38427b.a();
        return qVarA.c(s10, s11) && !qVarA.c(s11, s10);
    }

    public final AbstractC2530d0 d(List list) {
        n.g(list, "types");
        list.size();
        ArrayList<AbstractC2530d0> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) it.next();
            if (abstractC2530d0.U0() instanceof Q) {
                Collection collectionM = abstractC2530d0.U0().m();
                n.f(collectionM, "getSupertypes(...)");
                Collection<S> collection = collectionM;
                ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(collection, 10));
                for (S s10 : collection) {
                    n.d(s10);
                    AbstractC2530d0 abstractC2530d0D = L.d(s10);
                    if (abstractC2530d0.V0()) {
                        abstractC2530d0D = abstractC2530d0D.Y0(true);
                    }
                    arrayList2.add(abstractC2530d0D);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(abstractC2530d0);
            }
        }
        a aVarF = a.f38440q;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            aVarF = aVarF.f((M0) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (AbstractC2530d0 abstractC2530d0I : arrayList) {
            if (aVarF == a.f38443t) {
                if (abstractC2530d0I instanceof i) {
                    abstractC2530d0I = AbstractC2538h0.k((i) abstractC2530d0I);
                }
                abstractC2530d0I = AbstractC2538h0.i(abstractC2530d0I, false, 1, null);
            }
            linkedHashSet.add(abstractC2530d0I);
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((AbstractC2530d0) it3.next()).T0());
        }
        Iterator it4 = arrayList3.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it4.next();
        while (it4.hasNext()) {
            next = ((r0) next).x((r0) it4.next());
        }
        return e(linkedHashSet).a1((r0) next);
    }
}
