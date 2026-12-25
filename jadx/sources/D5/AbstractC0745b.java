package D5;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: D5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0745b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f3487e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f3488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3491d = -1;

    /* JADX INFO: renamed from: D5.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final void b(AbstractC0745b abstractC0745b) {
        p026bb.n.g(abstractC0745b, "child");
        List arrayList = this.f3488a;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.f3488a = arrayList;
        }
        arrayList.add(abstractC0745b);
        abstractC0745b.c(this);
    }

    public void c(AbstractC0745b abstractC0745b) {
        p026bb.n.g(abstractC0745b, "parent");
    }

    public void d(AbstractC0745b abstractC0745b) {
        p026bb.n.g(abstractC0745b, "parent");
    }

    public abstract String e();

    public final String f() {
        String str;
        List list = this.f3488a;
        String strT0 = list != null ? AbstractC1199u.t0(list, " ", null, null, 0, null, null, 62, null) : null;
        String strE = e();
        if (strT0 == null || p308vc.q.i0(strT0)) {
            str = "";
        } else {
            str = " children: " + strT0;
        }
        return strE + str;
    }

    public final void g(AbstractC0745b abstractC0745b) {
        p026bb.n.g(abstractC0745b, "child");
        List list = this.f3488a;
        if (list == null) {
            return;
        }
        abstractC0745b.d(this);
        list.remove(abstractC0745b);
    }

    public void h() {
    }
}
