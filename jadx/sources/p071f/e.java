package p071f;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.InterfaceC1807o;
import androidx.lifecycle.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.J;
import p026bb.n;
import p026bb.p;
import p294uc.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f35128h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f35129a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f35130b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f35131c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f35132d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient Map f35133e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f35134f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f35135g = new Bundle();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p071f.b f35136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p085g.a f35137b;

        public a(p071f.b bVar, p085g.a aVar) {
            n.g(bVar, "callback");
            n.g(aVar, "contract");
            this.f35136a = bVar;
            this.f35137b = aVar;
        }

        public final p071f.b a() {
            return this.f35136a;
        }

        public final p085g.a b() {
            return this.f35137b;
        }
    }

    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC1803k f35138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f35139b;

        public c(AbstractC1803k abstractC1803k) {
            n.g(abstractC1803k, "lifecycle");
            this.f35138a = abstractC1803k;
            this.f35139b = new ArrayList();
        }

        public final void a(InterfaceC1807o interfaceC1807o) {
            n.g(interfaceC1807o, "observer");
            this.f35138a.a(interfaceC1807o);
            this.f35139b.add(interfaceC1807o);
        }

        public final void b() {
            Iterator it = this.f35139b.iterator();
            while (it.hasNext()) {
                this.f35138a.d((InterfaceC1807o) it.next());
            }
            this.f35139b.clear();
        }
    }

    static final class d extends p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final d f35140r = new d();

        d() {
            super(0);
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(p083fb.c.f35583q.b(2147418112) + 65536);
        }
    }

    /* JADX INFO: renamed from: f.e$e, reason: collision with other inner class name */
    public static final class C0464e extends p071f.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f35142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p085g.a f35143c;

        C0464e(String str, p085g.a aVar) {
            this.f35142b = str;
            this.f35143c = aVar;
        }

        @Override // p071f.c
        public void b(Object obj, U0.e eVar) throws Exception {
            Object obj2 = e.this.f35130b.get(this.f35142b);
            p085g.a aVar = this.f35143c;
            if (obj2 != null) {
                int iIntValue = ((Number) obj2).intValue();
                e.this.f35132d.add(this.f35142b);
                try {
                    e.this.i(iIntValue, this.f35143c, obj, eVar);
                    return;
                } catch (Exception e10) {
                    e.this.f35132d.remove(this.f35142b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // p071f.c
        public void c() {
            e.this.p(this.f35142b);
        }
    }

    public static final class f extends p071f.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f35145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p085g.a f35146c;

        f(String str, p085g.a aVar) {
            this.f35145b = str;
            this.f35146c = aVar;
        }

        @Override // p071f.c
        public void b(Object obj, U0.e eVar) throws Exception {
            Object obj2 = e.this.f35130b.get(this.f35145b);
            p085g.a aVar = this.f35146c;
            if (obj2 != null) {
                int iIntValue = ((Number) obj2).intValue();
                e.this.f35132d.add(this.f35145b);
                try {
                    e.this.i(iIntValue, this.f35146c, obj, eVar);
                    return;
                } catch (Exception e10) {
                    e.this.f35132d.remove(this.f35145b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // p071f.c
        public void c() {
            e.this.p(this.f35145b);
        }
    }

    private final void d(int i10, String str) {
        this.f35129a.put(Integer.valueOf(i10), str);
        this.f35130b.put(str, Integer.valueOf(i10));
    }

    private final void g(String str, int i10, Intent intent, a aVar) {
        if ((aVar != null ? aVar.a() : null) == null || !this.f35132d.contains(str)) {
            this.f35134f.remove(str);
            this.f35135g.putParcelable(str, new p071f.a(i10, intent));
        } else {
            aVar.a().a(aVar.b().c(i10, intent));
            this.f35132d.remove(str);
        }
    }

    private final int h() {
        for (Number number : l.n(d.f35140r)) {
            if (!this.f35129a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(e eVar, String str, p071f.b bVar, p085g.a aVar, r rVar, AbstractC1803k.a aVar2) {
        n.g(rVar, "<anonymous parameter 0>");
        n.g(aVar2, "event");
        if (AbstractC1803k.a.ON_START != aVar2) {
            if (AbstractC1803k.a.ON_STOP == aVar2) {
                eVar.f35133e.remove(str);
                return;
            } else {
                if (AbstractC1803k.a.ON_DESTROY == aVar2) {
                    eVar.p(str);
                    return;
                }
                return;
            }
        }
        eVar.f35133e.put(str, new a(bVar, aVar));
        if (eVar.f35134f.containsKey(str)) {
            Object obj = eVar.f35134f.get(str);
            eVar.f35134f.remove(str);
            bVar.a(obj);
        }
        p071f.a aVar3 = (p071f.a) p016b1.b.a(eVar.f35135g, str, p071f.a.class);
        if (aVar3 != null) {
            eVar.f35135g.remove(str);
            bVar.a(aVar.c(aVar3.b(), aVar3.a()));
        }
    }

    private final void o(String str) {
        if (((Integer) this.f35130b.get(str)) != null) {
            return;
        }
        d(h(), str);
    }

    public final boolean e(int i10, int i11, Intent intent) {
        String str = (String) this.f35129a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        g(str, i11, intent, (a) this.f35133e.get(str));
        return true;
    }

    public final boolean f(int i10, Object obj) {
        String str = (String) this.f35129a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        a aVar = (a) this.f35133e.get(str);
        if ((aVar != null ? aVar.a() : null) == null) {
            this.f35135g.remove(str);
            this.f35134f.put(str, obj);
            return true;
        }
        p071f.b bVarA = aVar.a();
        n.e(bVarA, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (!this.f35132d.remove(str)) {
            return true;
        }
        bVarA.a(obj);
        return true;
    }

    public abstract void i(int i10, p085g.a aVar, Object obj, U0.e eVar);

    public final void j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.f35132d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f35135g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = stringArrayList.get(i10);
            if (this.f35130b.containsKey(str)) {
                Integer num = (Integer) this.f35130b.remove(str);
                if (!this.f35135g.containsKey(str)) {
                    J.c(this.f35129a).remove(num);
                }
            }
            Integer num2 = integerArrayList.get(i10);
            n.f(num2, "rcs[i]");
            int iIntValue = num2.intValue();
            String str2 = stringArrayList.get(i10);
            n.f(str2, "keys[i]");
            d(iIntValue, str2);
        }
    }

    public final void k(Bundle bundle) {
        n.g(bundle, "outState");
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f35130b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f35130b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f35132d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f35135g));
    }

    public final p071f.c l(final String str, r rVar, final p085g.a aVar, final p071f.b bVar) {
        n.g(str, "key");
        n.g(rVar, "lifecycleOwner");
        n.g(aVar, "contract");
        n.g(bVar, "callback");
        AbstractC1803k abstractC1803kY = rVar.y();
        if (abstractC1803kY.b().f(AbstractC1803k.b.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + rVar + " is attempting to register while current state is " + abstractC1803kY.b() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        o(str);
        c cVar = (c) this.f35131c.get(str);
        if (cVar == null) {
            cVar = new c(abstractC1803kY);
        }
        cVar.a(new InterfaceC1807o() { // from class: f.d
            @Override // androidx.lifecycle.InterfaceC1807o
            public final void j(r rVar2, AbstractC1803k.a aVar2) {
                e.n(this.f35124q, str, bVar, aVar, rVar2, aVar2);
            }
        });
        this.f35131c.put(str, cVar);
        return new C0464e(str, aVar);
    }

    public final p071f.c m(String str, p085g.a aVar, p071f.b bVar) {
        n.g(str, "key");
        n.g(aVar, "contract");
        n.g(bVar, "callback");
        o(str);
        this.f35133e.put(str, new a(bVar, aVar));
        if (this.f35134f.containsKey(str)) {
            Object obj = this.f35134f.get(str);
            this.f35134f.remove(str);
            bVar.a(obj);
        }
        p071f.a aVar2 = (p071f.a) p016b1.b.a(this.f35135g, str, p071f.a.class);
        if (aVar2 != null) {
            this.f35135g.remove(str);
            bVar.a(aVar.c(aVar2.b(), aVar2.a()));
        }
        return new f(str, aVar);
    }

    public final void p(String str) {
        Integer num;
        n.g(str, "key");
        if (!this.f35132d.contains(str) && (num = (Integer) this.f35130b.remove(str)) != null) {
            this.f35129a.remove(num);
        }
        this.f35133e.remove(str);
        if (this.f35134f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f35134f.get(str));
            this.f35134f.remove(str);
        }
        if (this.f35135g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((p071f.a) p016b1.b.a(this.f35135g, str, p071f.a.class)));
            this.f35135g.remove(str);
        }
        c cVar = (c) this.f35131c.get(str);
        if (cVar != null) {
            cVar.b();
            this.f35131c.remove(str);
        }
    }
}
