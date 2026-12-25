package p023b8;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p009a8.l;
import p009a8.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class E {

    class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f27134a;

        a(int i10) {
            this.f27134a = i10;
        }

        @Override // b8.E.e
        Map c() {
            return L.c(this.f27134a);
        }
    }

    class b extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f27135a;

        b(Comparator comparator) {
            this.f27135a = comparator;
        }

        @Override // b8.E.e
        Map c() {
            return new TreeMap(this.f27135a);
        }
    }

    private static final class c implements q, Serializable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f27136q;

        c(int i10) {
            this.f27136q = AbstractC1925h.b(i10, "expectedValuesPerKey");
        }

        @Override // p009a8.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List get() {
            return new ArrayList(this.f27136q);
        }
    }

    public static abstract class d extends E {
        d() {
            super(null);
        }

        public abstract InterfaceC1942z e();
    }

    public static abstract class e {

        class a extends d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f27137a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e f27138b;

            a(e eVar, int i10) {
                this.f27137a = i10;
                this.f27138b = eVar;
            }

            @Override // b8.E.d
            public InterfaceC1942z e() {
                return F.b(this.f27138b.c(), new c(this.f27137a));
            }
        }

        e() {
        }

        public d a() {
            return b(2);
        }

        public d b(int i10) {
            AbstractC1925h.b(i10, "expectedValuesPerKey");
            return new a(this, i10);
        }

        abstract Map c();
    }

    /* synthetic */ E(a aVar) {
        this();
    }

    public static e a() {
        return b(8);
    }

    public static e b(int i10) {
        AbstractC1925h.b(i10, "expectedKeys");
        return new a(i10);
    }

    public static e c() {
        return d(K.c());
    }

    public static e d(Comparator comparator) {
        l.j(comparator);
        return new b(comparator);
    }

    private E() {
    }
}
