package p119i5;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public enum f {
    LOW,
    MEDIUM,
    HIGH;


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f37665v = Ta.a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f37660q = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(f fVar, f fVar2) {
            n.g(fVar, "priority1");
            n.g(fVar2, "priority2");
            return fVar.ordinal() > fVar2.ordinal() ? fVar : fVar2;
        }

        private a() {
        }
    }

    public static final f f(f fVar, f fVar2) {
        return f37660q.a(fVar, fVar2);
    }
}
