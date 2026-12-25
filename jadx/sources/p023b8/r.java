package p023b8;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends AbstractC1938v implements Map {

    public static final class a extends AbstractC1938v.a {
        @Override // p023b8.AbstractC1938v.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public r a() {
            return c();
        }

        @Override // p023b8.AbstractC1938v.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public r c() {
            int i10 = this.f27279c;
            if (i10 == 0) {
                return r.q();
            }
            if (this.f27277a != null) {
                if (this.f27280d) {
                    this.f27278b = Arrays.copyOf(this.f27278b, i10 * 2);
                }
                AbstractC1938v.a.i(this.f27278b, this.f27279c, this.f27277a);
            }
            this.f27280d = true;
            return new M(this.f27278b, this.f27279c);
        }

        @Override // p023b8.AbstractC1938v.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a f(Object obj, Object obj2) {
            super.f(obj, obj2);
            return this;
        }

        @Override // p023b8.AbstractC1938v.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public a g(Map.Entry entry) {
            super.g(entry);
            return this;
        }

        @Override // p023b8.AbstractC1938v.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public a h(Iterable iterable) {
            super.h(iterable);
            return this;
        }
    }

    r() {
    }

    public static a n() {
        return new a();
    }

    public static r q() {
        return M.f27141z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p023b8.AbstractC1938v
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final AbstractC1939w g() {
        throw new AssertionError("should never be called");
    }

    public abstract r p();

    @Override // p023b8.AbstractC1938v, java.util.Map
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public AbstractC1939w values() {
        return p().keySet();
    }
}
