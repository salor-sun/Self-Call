package Q;

import G.S0;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1949g;

/* JADX INFO: loaded from: classes.dex */
public final class F implements Parcelable, V, List, RandomAccess, p040cb.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private X f13128q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f13127r = new b(null);
    public static final Parcelable.Creator<F> CREATOR = new a();

    public static final class a implements Parcelable.ClassLoaderCreator {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object d(Parcel parcel, ClassLoader classLoader, int i10) {
            return parcel.readValue(classLoader);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public F createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public F createFromParcel(final Parcel parcel, final ClassLoader classLoader) {
            if (classLoader == null) {
                classLoader = a.class.getClassLoader();
            }
            return G.a(parcel.readInt(), new Function1() { // from class: Q.E
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return F.a.d(parcel, classLoader, ((Integer) obj).intValue());
                }
            });
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public F[] newArray(int i10) {
            return new F[i10];
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public F(J.e eVar) {
        this.f13128q = G.l(this, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J(int i10, Collection collection, List list) {
        return list.addAll(i10, collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q(Collection collection, List list) {
        return list.retainAll(collection);
    }

    public int N() {
        return G.g(this).i().size();
    }

    public Object O(int i10) {
        int iJ;
        J.e eVarI;
        AbstractC1231l abstractC1231lC;
        boolean zF;
        Object obj = get(i10);
        do {
            synchronized (G.f13129a) {
                X x10 = x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                P p10 = (P) AbstractC1241w.K((P) x10);
                iJ = p10.j();
                eVarI = p10.i();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(eVarI);
            J.e eVarL = eVarI.l(i10);
            if (p026bb.n.c(eVarL, eVarI)) {
                return obj;
            }
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            P p11 = (P) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zF = G.f((P) AbstractC1241w.p0(p11, this, abstractC1231lC), iJ, eVarL, true);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        } while (!zF);
        return obj;
    }

    public final void P(int i10, int i11) {
        int iJ;
        J.e eVarI;
        AbstractC1231l abstractC1231lC;
        boolean zF;
        do {
            synchronized (G.f13129a) {
                X x10 = x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                P p10 = (P) AbstractC1241w.K((P) x10);
                iJ = p10.j();
                eVarI = p10.i();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(eVarI);
            J.e.a aVarBuilder = eVarI.builder();
            aVarBuilder.subList(i10, i11).clear();
            J.e eVarBuild = aVarBuilder.build();
            if (p026bb.n.c(eVarBuild, eVarI)) {
                return;
            }
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            P p11 = (P) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zF = G.f((P) AbstractC1241w.p0(p11, this, abstractC1231lC), iJ, eVarBuild, true);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        } while (!zF);
    }

    public final int R(Collection collection, int i10, int i11) {
        int iJ;
        J.e eVarI;
        AbstractC1231l abstractC1231lC;
        boolean zF;
        int size = size();
        do {
            synchronized (G.f13129a) {
                X x10 = x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                P p10 = (P) AbstractC1241w.K((P) x10);
                iJ = p10.j();
                eVarI = p10.i();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(eVarI);
            J.e.a aVarBuilder = eVarI.builder();
            aVarBuilder.subList(i10, i11).retainAll(collection);
            J.e eVarBuild = aVarBuilder.build();
            if (p026bb.n.c(eVarBuild, eVarI)) {
                break;
            }
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            P p11 = (P) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zF = G.f((P) AbstractC1241w.p0(p11, this, abstractC1231lC), iJ, eVarBuild, true);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        } while (!zF);
        return size - size();
    }

    public final List S() {
        return G.g(this).i();
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        int iJ;
        J.e eVarI;
        AbstractC1231l abstractC1231lC;
        boolean zF;
        do {
            synchronized (G.f13129a) {
                X x10 = x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                P p10 = (P) AbstractC1241w.K((P) x10);
                iJ = p10.j();
                eVarI = p10.i();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(eVarI);
            J.e eVarAdd = eVarI.add(obj);
            if (p026bb.n.c(eVarAdd, eVarI)) {
                return false;
            }
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            P p11 = (P) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zF = G.f((P) AbstractC1241w.p0(p11, this, abstractC1231lC), iJ, eVarAdd, true);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List
    public boolean addAll(final int i10, final Collection collection) {
        return G.k(this, new Function1() { // from class: Q.D
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(F.J(i10, collection, (List) obj));
            }
        });
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        AbstractC1231l abstractC1231lC;
        X x10 = x();
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
        P p10 = (P) x10;
        synchronized (AbstractC1241w.O()) {
            abstractC1231lC = AbstractC1231l.f13229e.c();
            P p11 = (P) AbstractC1241w.p0(p10, this, abstractC1231lC);
            synchronized (G.f13129a) {
                p11.l(J.a.b());
                p11.m(p11.j() + 1);
                p11.n(p11.k() + 1);
            }
        }
        AbstractC1241w.X(abstractC1231lC, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return G.g(this).i().contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        return G.g(this).i().containsAll(collection);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public Object get(int i10) {
        return G.g(this).i().get(i10);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return G.g(this).i().indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return G.g(this).i().isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return G.g(this).i().lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new O(this, 0);
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i10) {
        return O(i10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        int iJ;
        J.e eVarI;
        AbstractC1231l abstractC1231lC;
        boolean zF;
        do {
            synchronized (G.f13129a) {
                X x10 = x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                P p10 = (P) AbstractC1241w.K((P) x10);
                iJ = p10.j();
                eVarI = p10.i();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(eVarI);
            J.e eVarRemoveAll = eVarI.removeAll(collection);
            if (p026bb.n.c(eVarRemoveAll, eVarI)) {
                return false;
            }
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            P p11 = (P) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zF = G.f((P) AbstractC1241w.p0(p11, this, abstractC1231lC), iJ, eVarRemoveAll, true);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(final Collection collection) {
        return G.k(this, new Function1() { // from class: Q.C
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(F.Q(collection, (List) obj));
            }
        });
    }

    @Override // java.util.List
    public Object set(int i10, Object obj) {
        int iJ;
        J.e eVarI;
        AbstractC1231l abstractC1231lC;
        boolean zF;
        Object obj2 = get(i10);
        do {
            synchronized (G.f13129a) {
                X x10 = x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                P p10 = (P) AbstractC1241w.K((P) x10);
                iJ = p10.j();
                eVarI = p10.i();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(eVarI);
            J.e eVar = eVarI.set(i10, obj);
            if (p026bb.n.c(eVar, eVarI)) {
                return obj2;
            }
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            P p11 = (P) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zF = G.f((P) AbstractC1241w.p0(p11, this, abstractC1231lC), iJ, eVar, false);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        } while (!zF);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return N();
    }

    @Override // java.util.List
    public List subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= size())) {
            S0.a("fromIndex or toIndex are out of bounds");
        }
        return new Y(this, i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return AbstractC1949g.a(this);
    }

    public String toString() {
        X x10 = x();
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((P) AbstractC1241w.K((P) x10)).i() + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        List listS = S();
        int size = listS.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeValue(listS.get(i11));
        }
    }

    @Override // Q.V
    public X x() {
        return this.f13128q;
    }

    @Override // Q.V
    public void z(X x10) {
        x10.g(x());
        p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        this.f13128q = (P) x10;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        int iJ;
        J.e eVarI;
        AbstractC1231l abstractC1231lC;
        boolean zF;
        do {
            synchronized (G.f13129a) {
                X x10 = x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                P p10 = (P) AbstractC1241w.K((P) x10);
                iJ = p10.j();
                eVarI = p10.i();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(eVarI);
            J.e eVarAddAll = eVarI.addAll(collection);
            if (p026bb.n.c(eVarAddAll, eVarI)) {
                return false;
            }
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            P p11 = (P) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zF = G.f((P) AbstractC1241w.p0(p11, this, abstractC1231lC), iJ, eVarAddAll, true);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List
    public ListIterator listIterator(int i10) {
        return new O(this, i10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int iJ;
        J.e eVarI;
        AbstractC1231l abstractC1231lC;
        boolean zF;
        do {
            synchronized (G.f13129a) {
                X x10 = x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                P p10 = (P) AbstractC1241w.K((P) x10);
                iJ = p10.j();
                eVarI = p10.i();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(eVarI);
            J.e eVarRemove = eVarI.remove(obj);
            if (p026bb.n.c(eVarRemove, eVarI)) {
                return false;
            }
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            P p11 = (P) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zF = G.f((P) AbstractC1241w.p0(p11, this, abstractC1231lC), iJ, eVarRemove, true);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        } while (!zF);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return AbstractC1949g.b(this, objArr);
    }

    public F() {
        this(J.a.b());
    }

    @Override // java.util.List
    public void add(int i10, Object obj) {
        int iJ;
        J.e eVarI;
        AbstractC1231l abstractC1231lC;
        boolean zF;
        do {
            synchronized (G.f13129a) {
                X x10 = x();
                p026bb.n.e(x10, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                P p10 = (P) AbstractC1241w.K((P) x10);
                iJ = p10.j();
                eVarI = p10.i();
                Ma.D d10 = Ma.D.f10906a;
            }
            p026bb.n.d(eVarI);
            J.e eVarAdd = eVarI.add(i10, obj);
            if (p026bb.n.c(eVarAdd, eVarI)) {
                return;
            }
            X x11 = x();
            p026bb.n.e(x11, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            P p11 = (P) x11;
            synchronized (AbstractC1241w.O()) {
                abstractC1231lC = AbstractC1231l.f13229e.c();
                zF = G.f((P) AbstractC1241w.p0(p11, this, abstractC1231lC), iJ, eVarAdd, true);
            }
            AbstractC1241w.X(abstractC1231lC, this);
        } while (!zF);
    }
}
