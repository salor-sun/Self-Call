package p023b8;

import java.util.Comparator;

/* JADX INFO: renamed from: b8.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1930m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC1930m f27257a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC1930m f27258b = new b(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AbstractC1930m f27259c = new b(1);

    /* JADX INFO: renamed from: b8.m$a */
    class a extends AbstractC1930m {
        a() {
            super(null);
        }

        @Override // p023b8.AbstractC1930m
        public AbstractC1930m d(int i10, int i11) {
            return k(Integer.compare(i10, i11));
        }

        @Override // p023b8.AbstractC1930m
        public AbstractC1930m e(long j10, long j11) {
            return k(Long.compare(j10, j11));
        }

        @Override // p023b8.AbstractC1930m
        public AbstractC1930m f(Object obj, Object obj2, Comparator comparator) {
            return k(comparator.compare(obj, obj2));
        }

        @Override // p023b8.AbstractC1930m
        public AbstractC1930m g(boolean z10, boolean z11) {
            return k(Boolean.compare(z10, z11));
        }

        @Override // p023b8.AbstractC1930m
        public AbstractC1930m h(boolean z10, boolean z11) {
            return k(Boolean.compare(z11, z10));
        }

        @Override // p023b8.AbstractC1930m
        public int i() {
            return 0;
        }

        AbstractC1930m k(int i10) {
            if (i10 < 0) {
                return AbstractC1930m.f27258b;
            }
            return i10 > 0 ? AbstractC1930m.f27259c : AbstractC1930m.f27257a;
        }
    }

    /* synthetic */ AbstractC1930m(a aVar) {
        this();
    }

    public static AbstractC1930m j() {
        return f27257a;
    }

    public abstract AbstractC1930m d(int i10, int i11);

    public abstract AbstractC1930m e(long j10, long j11);

    public abstract AbstractC1930m f(Object obj, Object obj2, Comparator comparator);

    public abstract AbstractC1930m g(boolean z10, boolean z11);

    public abstract AbstractC1930m h(boolean z10, boolean z11);

    public abstract int i();

    private AbstractC1930m() {
    }

    /* JADX INFO: renamed from: b8.m$b */
    private static final class b extends AbstractC1930m {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f27260d;

        b(int i10) {
            super(null);
            this.f27260d = i10;
        }

        @Override // p023b8.AbstractC1930m
        public int i() {
            return this.f27260d;
        }

        @Override // p023b8.AbstractC1930m
        public AbstractC1930m d(int i10, int i11) {
            return this;
        }

        @Override // p023b8.AbstractC1930m
        public AbstractC1930m e(long j10, long j11) {
            return this;
        }

        @Override // p023b8.AbstractC1930m
        public AbstractC1930m g(boolean z10, boolean z11) {
            return this;
        }

        @Override // p023b8.AbstractC1930m
        public AbstractC1930m h(boolean z10, boolean z11) {
            return this;
        }

        @Override // p023b8.AbstractC1930m
        public AbstractC1930m f(Object obj, Object obj2, Comparator comparator) {
            return this;
        }
    }
}
