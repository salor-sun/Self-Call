package p253s;

/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f42728a = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f42729b = new float[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C2970t f42730c = new C2970t(new int[2], new float[2], new float[][]{new float[2], new float[2]});

    public static final class a implements InterfaceC2969s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final A[] f42731a;

        a(AbstractC2968q abstractC2968q, float f10, float f11) {
            int iB = abstractC2968q.b();
            A[] aArr = new A[iB];
            for (int i10 = 0; i10 < iB; i10++) {
                aArr[i10] = new A(f10, f11, abstractC2968q.a(i10));
            }
            this.f42731a = aArr;
        }

        @Override // p253s.InterfaceC2969s
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public A get(int i10) {
            return this.f42731a[i10];
        }
    }

    public static final class b implements InterfaceC2969s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final A f42732a;

        b(float f10, float f11) {
            this.f42732a = new A(f10, f11, 0.0f, 4, null);
        }

        @Override // p253s.InterfaceC2969s
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public A get(int i10) {
            return this.f42732a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2969s b(AbstractC2968q abstractC2968q, float f10, float f11) {
        return abstractC2968q != null ? new a(abstractC2968q, f10, f11) : new b(f10, f11);
    }
}
