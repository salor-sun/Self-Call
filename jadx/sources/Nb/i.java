package Nb;

import Lb.x;
import Na.AbstractC1199u;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f11744b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i f11745c = new i(AbstractC1199u.l());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11746a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final i a(x xVar) {
            n.g(xVar, "table");
            if (xVar.v() == 0) {
                return b();
            }
            List listW = xVar.w();
            n.f(listW, "getRequirementList(...)");
            return new i(listW, null);
        }

        public final i b() {
            return i.f11745c;
        }

        private a() {
        }
    }

    public /* synthetic */ i(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    private i(List list) {
        this.f11746a = list;
    }
}
