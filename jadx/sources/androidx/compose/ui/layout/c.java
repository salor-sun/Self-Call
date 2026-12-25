package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class c extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f21952b = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.ui.layout.c$a$a, reason: collision with other inner class name */
        static final class C0304a extends p026bb.p implements Function2 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ c[] f21953r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0304a(c[] cVarArr) {
                super(2);
                this.f21953r = cVarArr;
            }

            public final Float a(m.a aVar, float f10) {
                return Float.valueOf(t.b(aVar, true, this.f21953r, f10));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
                return a((m.a) obj, ((Number) obj2).floatValue());
            }
        }

        static final class b extends p026bb.p implements Function2 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ c[] f21954r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(c[] cVarArr) {
                super(2);
                this.f21954r = cVarArr;
            }

            public final Float a(m.a aVar, float f10) {
                return Float.valueOf(t.b(aVar, false, this.f21954r, f10));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
                return a((m.a) obj, ((Number) obj2).floatValue());
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(c... cVarArr) {
            return new c(new C0304a(cVarArr), null);
        }

        public final c b(c... cVarArr) {
            return new c(new b(cVarArr), null);
        }

        private a() {
        }
    }

    public /* synthetic */ c(Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2);
    }

    @Override // androidx.compose.ui.layout.s
    public float a(float f10, p170m0.i iVar, p170m0.i iVar2) {
        return Float.intBitsToFloat((int) (iVar2.Y(iVar, Z.e.e((((long) Float.floatToRawIntBits(((int) (iVar.g() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L))) & 4294967295L));
    }

    private c(Function2 function2) {
        super(function2, null);
    }

    public c() {
        this(null);
    }
}
