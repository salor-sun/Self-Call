package p218p6;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public enum x {
    START("topTouchStart"),
    END("topTouchEnd"),
    MOVE("topTouchMove"),
    CANCEL("topTouchCancel");


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f41182q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f41181x = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f41175r = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(x xVar) {
            n.g(xVar, "type");
            return xVar.f();
        }

        private a() {
        }
    }

    x(String str) {
        this.f41182q = str;
    }

    public final String f() {
        return this.f41182q;
    }
}
