package p294uc;

import Na.AbstractC1199u;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1954l;
import p026bb.n;
import p308vc.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v extends t {

    public static final class a implements Iterable, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ i f44123q;

        public a(i iVar) {
            this.f44123q = iVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f44123q.iterator();
        }
    }

    static final /* synthetic */ class b extends AbstractC1954l implements Function1 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final b f44124z = new b();

        b() {
            super(1, i.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final Iterator c(i iVar) {
            n.g(iVar, "p0");
            return iVar.iterator();
        }
    }

    public static i A(i iVar) {
        n.g(iVar, "<this>");
        i iVarZ = z(iVar, new Function1() { // from class: uc.u
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(v.B(obj));
            }
        });
        n.e(iVarZ, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return iVarZ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(Object obj) {
        return obj == null;
    }

    public static Object C(i iVar) {
        n.g(iVar, "<this>");
        Iterator it = iVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static i D(i iVar, Function1 function1) {
        n.g(iVar, "<this>");
        n.g(function1, "transform");
        return new g(iVar, function1, b.f44124z);
    }

    public static int E(i iVar, Object obj) {
        n.g(iVar, "<this>");
        int i10 = 0;
        for (Object obj2 : iVar) {
            if (i10 < 0) {
                AbstractC1199u.v();
            }
            if (n.c(obj, obj2)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final Appendable F(i iVar, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1) throws IOException {
        n.g(iVar, "<this>");
        n.g(appendable, "buffer");
        n.g(charSequence, "separator");
        n.g(charSequence2, "prefix");
        n.g(charSequence3, "postfix");
        n.g(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i11 = 0;
        for (Object obj : iVar) {
            i11++;
            if (i11 > 1) {
                appendable.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            q.a(appendable, obj, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String G(i iVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1) {
        n.g(iVar, "<this>");
        n.g(charSequence, "separator");
        n.g(charSequence2, "prefix");
        n.g(charSequence3, "postfix");
        n.g(charSequence4, "truncated");
        return ((StringBuilder) F(iVar, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, function1)).toString();
    }

    public static /* synthetic */ String H(i iVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function2 = function1;
        return G(iVar, charSequence, charSequence2, charSequence3, i10, charSequence5, function2);
    }

    public static Object I(i iVar) {
        n.g(iVar, "<this>");
        Iterator it = iVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static i J(i iVar, Function1 function1) {
        n.g(iVar, "<this>");
        n.g(function1, "transform");
        return new x(iVar, function1);
    }

    public static i K(i iVar, Function1 function1) {
        n.g(iVar, "<this>");
        n.g(function1, "transform");
        return A(new x(iVar, function1));
    }

    public static i L(i iVar, Iterable iterable) {
        n.g(iVar, "<this>");
        n.g(iterable, "elements");
        return s.j(s.s(iVar, AbstractC1199u.Z(iterable)));
    }

    public static i M(i iVar, Object obj) {
        n.g(iVar, "<this>");
        return s.j(s.s(iVar, s.r(obj)));
    }

    public static i N(i iVar, i iVar2) {
        n.g(iVar, "<this>");
        n.g(iVar2, "elements");
        return s.j(s.s(iVar, iVar2));
    }

    public static long O(i iVar) {
        n.g(iVar, "<this>");
        Iterator it = iVar.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += ((Number) it.next()).longValue();
        }
        return jLongValue;
    }

    public static i P(i iVar, Function1 function1) {
        n.g(iVar, "<this>");
        n.g(function1, "predicate");
        return new w(iVar, function1);
    }

    public static Collection Q(i iVar, Collection collection) {
        n.g(iVar, "<this>");
        n.g(collection, "destination");
        Iterator it = iVar.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public static List R(i iVar) {
        n.g(iVar, "<this>");
        Iterator it = iVar.iterator();
        if (!it.hasNext()) {
            return AbstractC1199u.l();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC1199u.e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static List S(i iVar) {
        n.g(iVar, "<this>");
        return (List) Q(iVar, new ArrayList());
    }

    public static Iterable u(i iVar) {
        n.g(iVar, "<this>");
        return new a(iVar);
    }

    public static int v(i iVar) {
        n.g(iVar, "<this>");
        Iterator it = iVar.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
            if (i10 < 0) {
                AbstractC1199u.u();
            }
        }
        return i10;
    }

    public static i w(i iVar, int i10) {
        n.g(iVar, "<this>");
        if (i10 >= 0) {
            if (i10 == 0) {
                return iVar;
            }
            return iVar instanceof c ? ((c) iVar).a(i10) : new p294uc.b(iVar, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static i x(i iVar, Function1 function1) {
        n.g(iVar, "<this>");
        n.g(function1, "predicate");
        return new d(iVar, function1);
    }

    public static i y(i iVar, Function1 function1) {
        n.g(iVar, "<this>");
        n.g(function1, "predicate");
        return new f(iVar, true, function1);
    }

    public static i z(i iVar, Function1 function1) {
        n.g(iVar, "<this>");
        n.g(function1, "predicate");
        return new f(iVar, false, function1);
    }
}
