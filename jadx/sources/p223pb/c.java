package p223pb;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public enum c {
    Function,
    SuspendFunction,
    KFunction,
    KSuspendFunction,
    UNKNOWN;


    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f41506x = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f41499q = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(f fVar) {
            n.g(fVar, "functionTypeKind");
            if (n.c(fVar, f.a.f41513f)) {
                return c.Function;
            }
            if (n.c(fVar, f.d.f41516f)) {
                return c.SuspendFunction;
            }
            if (n.c(fVar, f.b.f41514f)) {
                return c.KFunction;
            }
            return n.c(fVar, f.c.f41515f) ? c.KSuspendFunction : c.UNKNOWN;
        }

        private a() {
        }
    }
}
