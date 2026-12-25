package p059e1;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f34385a = new e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f34386b = new e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f34387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f34388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f34389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f34390f;

    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f34391b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f34392a;

        private a(boolean z10) {
            this.f34392a = z10;
        }

        @Override // e1.n.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int iA = n.a(Character.getDirectionality(charSequence.charAt(i10)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                    } else if (!this.f34392a) {
                        return 1;
                    }
                    i10++;
                    z10 = z10;
                } else if (this.f34392a) {
                    return 0;
                }
                z10 = true;
                i10++;
                z10 = z10;
            }
            if (z10) {
                return this.f34392a ? 1 : 0;
            }
            return 2;
        }
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f34393a = new b();

        private b() {
        }

        @Override // e1.n.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int iB = 2;
            while (i10 < i12 && iB == 2) {
                iB = n.b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return iB;
        }
    }

    private interface c {
        int a(CharSequence charSequence, int i10, int i11);
    }

    private static abstract class d implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f34394a;

        d(c cVar) {
            this.f34394a = cVar;
        }

        private boolean b(CharSequence charSequence, int i10, int i11) {
            int iA = this.f34394a.a(charSequence, i10, i11);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }

        protected abstract boolean a();

        @Override // p059e1.m
        public boolean isRtl(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            }
            return this.f34394a == null ? a() : b(charSequence, i10, i11);
        }
    }

    private static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f34395b;

        e(c cVar, boolean z10) {
            super(cVar);
            this.f34395b = z10;
        }

        @Override // e1.n.d
        protected boolean a() {
            return this.f34395b;
        }
    }

    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f34396b = new f();

        f() {
            super(null);
        }

        @Override // e1.n.d
        protected boolean a() {
            return o.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f34393a;
        f34387c = new e(bVar, false);
        f34388d = new e(bVar, true);
        f34389e = new e(a.f34391b, false);
        f34390f = f.f34396b;
    }

    static int a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
