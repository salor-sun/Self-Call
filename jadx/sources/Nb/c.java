package Nb;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends Nb.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f11735h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f11736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f11737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f11738k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f11739g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        c cVar = new c(2, 1, 0);
        f11736i = cVar;
        f11737j = cVar.m();
        f11738k = new c(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int[] iArr, boolean z10) {
        super(Arrays.copyOf(iArr, iArr.length));
        n.g(iArr, "versionArray");
        this.f11739g = z10;
    }

    private final boolean i(c cVar) {
        if ((a() == 1 && b() == 0) || a() == 0) {
            return false;
        }
        return !l(cVar);
    }

    private final boolean l(c cVar) {
        if (a() > cVar.a()) {
            return true;
        }
        return a() >= cVar.a() && b() > cVar.b();
    }

    public final boolean h(c cVar) {
        n.g(cVar, "metadataVersionFromLanguageVersion");
        return i(cVar.k(this.f11739g));
    }

    public final boolean j() {
        return this.f11739g;
    }

    public final c k(boolean z10) {
        c cVar = z10 ? f11736i : f11737j;
        return cVar.l(this) ? cVar : this;
    }

    public final c m() {
        return (a() == 1 && b() == 9) ? new c(2, 0, 0) : new c(a(), b() + 1, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(int... iArr) {
        this(iArr, false);
        n.g(iArr, "numbers");
    }
}
