package W2;

import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import android.os.Bundle;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.InterfaceC1807o;
import androidx.lifecycle.r;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC1807o {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f18197r = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i f18198q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: W2.b$b, reason: collision with other inner class name */
    public static final class C0264b implements f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f18199a;

        public C0264b(f fVar) {
            n.g(fVar, "registry");
            this.f18199a = new LinkedHashSet();
            fVar.c("androidx.savedstate.Restarter", this);
        }

        @Override // W2.f.b
        public Bundle a() {
            Pair[] pairArr;
            Map mapI = O.i();
            if (mapI.isEmpty()) {
                pairArr = new Pair[0];
            } else {
                ArrayList arrayList = new ArrayList(mapI.size());
                for (Map.Entry entry : mapI.entrySet()) {
                    arrayList.add(v.a((String) entry.getKey(), entry.getValue()));
                }
                pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
            }
            Bundle bundleA = p016b1.c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            j.d(j.a(bundleA), "classes_to_restore", AbstractC1199u.U0(this.f18199a));
            return bundleA;
        }

        public final void b(String str) {
            n.g(str, "className");
            this.f18199a.add(str);
        }
    }

    public b(i iVar) {
        n.g(iVar, "owner");
        this.f18198q = iVar;
    }

    private final void a(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(f.a.class);
            n.d(clsAsSubclass);
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    n.d(objNewInstance);
                    ((f.a) objNewInstance).a(this.f18198q);
                } catch (Exception e10) {
                    throw new RuntimeException("Failed to instantiate " + str, e10);
                }
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
            }
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Class " + str + " wasn't found", e12);
        }
    }

    @Override // androidx.lifecycle.InterfaceC1807o
    public void j(r rVar, AbstractC1803k.a aVar) {
        n.g(rVar, "source");
        n.g(aVar, "event");
        if (aVar != AbstractC1803k.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        rVar.y().d(this);
        Bundle bundleA = this.f18198q.j().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        List listE = c.e(c.a(bundleA), "classes_to_restore");
        if (listE == null) {
            throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            a((String) it.next());
        }
    }
}
