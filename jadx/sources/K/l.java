package K;

import Na.AbstractC1193n;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class l extends c implements J.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f8061s = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f8062t = 8;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final l f8063u = new l(new Object[0]);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object[] f8064r;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l a() {
            return l.f8063u;
        }

        private a() {
        }
    }

    public l(Object[] objArr) {
        this.f8064r = objArr;
        N.a.a(objArr.length <= 32);
    }

    private final Object[] r(int i10) {
        return new Object[i10];
    }

    @Override // J.e
    public J.e D(Function1 function1) {
        Object[] objArrCopyOf = this.f8064r;
        int size = size();
        int size2 = size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size2; i10++) {
            Object obj = this.f8064r[i10];
            if (((Boolean) function1.c(obj)).booleanValue()) {
                if (!z10) {
                    Object[] objArr = this.f8064r;
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    p026bb.n.f(objArrCopyOf, "copyOf(...)");
                    z10 = true;
                    size = i10;
                }
            } else if (z10) {
                objArrCopyOf[size] = obj;
                size++;
            }
        }
        if (size == size()) {
            return this;
        }
        return size == 0 ? f8063u : new l(AbstractC1193n.s(objArrCopyOf, 0, size));
    }

    @Override // java.util.Collection, java.util.List, J.e
    public J.e add(Object obj) {
        if (size() >= 32) {
            return new f(this.f8064r, n.c(obj), size() + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f8064r, size() + 1);
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[size()] = obj;
        return new l(objArrCopyOf);
    }

    @Override // K.c, java.util.Collection, java.util.List, J.e
    public J.e addAll(Collection collection) {
        if (size() + collection.size() > 32) {
            J.e.a aVarBuilder = builder();
            aVarBuilder.addAll(collection);
            return aVarBuilder.build();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f8064r, size() + collection.size());
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[size] = it.next();
            size++;
        }
        return new l(objArrCopyOf);
    }

    @Override // Na.AbstractC1181b
    public int b() {
        return this.f8064r.length;
    }

    @Override // J.e
    public J.e.a builder() {
        return new h(this, null, this.f8064r, 0);
    }

    @Override // Na.AbstractC1183d, java.util.List
    public Object get(int i10) {
        N.d.a(i10, size());
        return this.f8064r[i10];
    }

    @Override // Na.AbstractC1183d, java.util.List
    public int indexOf(Object obj) {
        return AbstractC1193n.d0(this.f8064r, obj);
    }

    @Override // J.e
    public J.e l(int i10) {
        N.d.a(i10, size());
        if (size() == 1) {
            return f8063u;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f8064r, size() - 1);
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        AbstractC1193n.l(this.f8064r, objArrCopyOf, i10, i10 + 1, size());
        return new l(objArrCopyOf);
    }

    @Override // Na.AbstractC1183d, java.util.List
    public int lastIndexOf(Object obj) {
        return AbstractC1193n.q0(this.f8064r, obj);
    }

    @Override // Na.AbstractC1183d, java.util.List
    public ListIterator listIterator(int i10) {
        N.d.b(i10, size());
        return new d(this.f8064r, i10, size());
    }

    @Override // Na.AbstractC1183d, java.util.List, J.e
    public J.e set(int i10, Object obj) {
        N.d.a(i10, size());
        Object[] objArr = this.f8064r;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = obj;
        return new l(objArrCopyOf);
    }

    @Override // java.util.List, J.e
    public J.e add(int i10, Object obj) {
        N.d.b(i10, size());
        if (i10 == size()) {
            return add(obj);
        }
        if (size() < 32) {
            Object[] objArrR = r(size() + 1);
            AbstractC1193n.q(this.f8064r, objArrR, 0, 0, i10, 6, null);
            AbstractC1193n.l(this.f8064r, objArrR, i10 + 1, i10, size());
            objArrR[i10] = obj;
            return new l(objArrR);
        }
        Object[] objArr = this.f8064r;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        AbstractC1193n.l(this.f8064r, objArrCopyOf, i10 + 1, i10, size() - 1);
        objArrCopyOf[i10] = obj;
        return new f(objArrCopyOf, n.c(this.f8064r[31]), size() + 1, 0);
    }
}
