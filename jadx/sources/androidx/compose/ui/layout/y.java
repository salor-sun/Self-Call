package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class y extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f22075b = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.ui.layout.y$a$a, reason: collision with other inner class name */
        static final class C0306a extends p026bb.p implements Function2 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ y[] f22076r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0306a(y[] yVarArr) {
                super(2);
                this.f22076r = yVarArr;
            }

            public final Float a(m.a aVar, float f10) {
                return Float.valueOf(t.b(aVar, true, this.f22076r, f10));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
                return a((m.a) obj, ((Number) obj2).floatValue());
            }
        }

        static final class b extends p026bb.p implements Function2 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ y[] f22077r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(y[] yVarArr) {
                super(2);
                this.f22077r = yVarArr;
            }

            public final Float a(m.a aVar, float f10) {
                return Float.valueOf(t.b(aVar, false, this.f22077r, f10));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
                return a((m.a) obj, ((Number) obj2).floatValue());
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final y a(Function2 function2) {
            return new y(function2, null);
        }

        public final y b(y... yVarArr) {
            return a(new C0306a(yVarArr));
        }

        public final y c(y... yVarArr) {
            return a(new b(yVarArr));
        }

        private a() {
        }
    }

    public /* synthetic */ y(Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2);
    }

    @Override // androidx.compose.ui.layout.s
    public float a(float f10, p170m0.i iVar, p170m0.i iVar2) {
        return Float.intBitsToFloat((int) (iVar2.Y(iVar, Z.e.e((((long) Float.floatToRawIntBits(((int) (iVar.g() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32))) >> 32));
    }

    private y(Function2 function2) {
        super(function2, null);
    }

    public y() {
        this(null);
    }
}
