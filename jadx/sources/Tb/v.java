package Tb;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum v {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);


    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f16914J = Ta.a.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f16915r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Set f16916s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Set f16917t;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f16924q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        v[] vVarArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (v vVar : vVarArrValues) {
            if (vVar.f16924q) {
                arrayList.add(vVar);
            }
        }
        f16916s = AbstractC1199u.Y0(arrayList);
        f16917t = AbstractC1193n.V0(values());
    }

    v(boolean z10) {
        this.f16924q = z10;
    }
}
