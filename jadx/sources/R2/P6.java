package R2;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p023b8.AbstractC1939w;

/* JADX INFO: loaded from: classes.dex */
public final class P6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final P6 f14661b = new b().e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f14662c = G1.Y.G0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1939w f14663a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f14664a;

        private void d(List list) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                a(new O6(((Integer) list.get(i10)).intValue()));
            }
        }

        public b a(O6 o10) {
            this.f14664a.add((O6) AbstractC0879a.e(o10));
            return this;
        }

        b b() {
            d(O6.f14642e);
            return this;
        }

        b c() {
            d(O6.f14641d);
            return this;
        }

        public P6 e() {
            return new P6(this.f14664a);
        }

        public b f(int i10) {
            AbstractC0879a.a(i10 != 0);
            for (O6 o10 : this.f14664a) {
                if (o10.f14646a == i10) {
                    this.f14664a.remove(o10);
                    break;
                }
            }
            return this;
        }

        public b() {
            this.f14664a = new HashSet();
        }

        private b(P6 p10) {
            this.f14664a = new HashSet(((P6) AbstractC0879a.e(p10)).f14663a);
        }
    }

    private static boolean d(Collection collection, int i10) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((O6) it.next()).f14646a == i10) {
                return true;
            }
        }
        return false;
    }

    public static P6 e(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f14662c);
        if (parcelableArrayList == null) {
            AbstractC0899v.i("SessionCommands", "Missing commands. Creating an empty SessionCommands");
            return f14661b;
        }
        b bVar = new b();
        for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
            bVar.a(O6.a((Bundle) parcelableArrayList.get(i10)));
        }
        return bVar.e();
    }

    public b a() {
        return new b();
    }

    public boolean b(int i10) {
        AbstractC0879a.b(i10 != 0, "Use contains(Command) for custom command");
        return d(this.f14663a, i10);
    }

    public boolean c(O6 o10) {
        return this.f14663a.contains(AbstractC0879a.e(o10));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof P6) {
            return this.f14663a.equals(((P6) obj).f14663a);
        }
        return false;
    }

    public Bundle f() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        p023b8.Y it = this.f14663a.iterator();
        while (it.hasNext()) {
            arrayList.add(((O6) it.next()).b());
        }
        bundle.putParcelableArrayList(f14662c, arrayList);
        return bundle;
    }

    public int hashCode() {
        return p073f1.c.b(this.f14663a);
    }

    private P6(Collection collection) {
        this.f14663a = AbstractC1939w.y(collection);
    }
}
