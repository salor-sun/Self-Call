package N9;

import Ma.D;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import androidx.lifecycle.AbstractC1803k;
import androidx.lifecycle.InterfaceC1807o;
import androidx.lifecycle.r;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Y9.b f11618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Random f11619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f11620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f11621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f11622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f11623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f11624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f11625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Bundle f11626i;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f11627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p071f.b f11628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final N9.d f11629c;

        public a(e eVar, p071f.b bVar, N9.d dVar) {
            p026bb.n.g(eVar, "fallbackCallback");
            p026bb.n.g(dVar, "contract");
            this.f11627a = eVar;
            this.f11628b = bVar;
            this.f11629c = dVar;
        }

        public final N9.d a() {
            return this.f11629c;
        }

        public final e b() {
            return this.f11627a;
        }

        public final p071f.b c() {
            return this.f11628b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return p026bb.n.c(this.f11627a, aVar.f11627a) && p026bb.n.c(this.f11628b, aVar.f11628b) && p026bb.n.c(this.f11629c, aVar.f11629c);
        }

        public int hashCode() {
            int iHashCode = this.f11627a.hashCode() * 31;
            p071f.b bVar = this.f11628b;
            return ((iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31) + this.f11629c.hashCode();
        }

        public String toString() {
            return "CallbacksAndContract(fallbackCallback=" + this.f11627a + ", mainCallback=" + this.f11628b + ", contract=" + this.f11629c + ")";
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC1803k f11630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList f11631b;

        public b(AbstractC1803k abstractC1803k) {
            p026bb.n.g(abstractC1803k, "lifecycle");
            this.f11630a = abstractC1803k;
            this.f11631b = new ArrayList();
        }

        public final void a(InterfaceC1807o interfaceC1807o) {
            p026bb.n.g(interfaceC1807o, "observer");
            this.f11630a.a(interfaceC1807o);
            this.f11631b.add(interfaceC1807o);
        }

        public final void b() {
            Iterator it = this.f11631b.iterator();
            while (it.hasNext()) {
                this.f11630a.d((InterfaceC1807o) it.next());
            }
            this.f11631b.clear();
        }

        public final AbstractC1803k c() {
            return this.f11630a;
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11632a;

        static {
            int[] iArr = new int[AbstractC1803k.a.values().length];
            try {
                iArr[AbstractC1803k.a.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC1803k.a.ON_DESTROY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f11632a = iArr;
        }
    }

    public static final class d extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final N9.d f11633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ N9.d f11634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f11635c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f11636d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f11637e;

        d(N9.d dVar, k kVar, String str, e eVar) {
            this.f11634b = dVar;
            this.f11635c = kVar;
            this.f11636d = str;
            this.f11637e = eVar;
            this.f11633a = dVar;
        }

        @Override // N9.f
        public void b(Serializable serializable, p071f.b bVar) throws Exception {
            p026bb.n.g(serializable, "input");
            p026bb.n.g(bVar, "callback");
            Integer num = (Integer) this.f11635c.f11621d.get(this.f11636d);
            if (num == null) {
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f11634b + " and input " + serializable + ". You must ensure the ActivityResultLauncher is registered before calling launch()");
            }
            int iIntValue = num.intValue();
            this.f11635c.f11624g.put(this.f11636d, new a(this.f11637e, bVar, this.f11634b));
            this.f11635c.f11625h.put(this.f11636d, serializable);
            this.f11635c.f11623f.add(this.f11636d);
            try {
                this.f11635c.k(iIntValue, this.f11634b, serializable);
            } catch (Exception e10) {
                this.f11635c.f11623f.remove(this.f11636d);
                throw e10;
            }
        }
    }

    public k(Y9.b bVar) {
        p026bb.n.g(bVar, "currentActivityProvider");
        this.f11618a = bVar;
        this.f11619b = new Random();
        this.f11620c = new HashMap();
        this.f11621d = new HashMap();
        this.f11622e = new HashMap();
        this.f11623f = new ArrayList();
        this.f11624g = new HashMap();
        this.f11625h = new HashMap();
        this.f11626i = new Bundle();
    }

    private final void h(String str, int i10, Intent intent, a aVar) {
        AbstractC1803k abstractC1803kC;
        b bVar = (b) this.f11622e.get(str);
        AbstractC1803k.b bVarB = (bVar == null || (abstractC1803kC = bVar.c()) == null) ? null : abstractC1803kC.b();
        if ((aVar != null ? aVar.c() : null) != null && this.f11623f.contains(str)) {
            Object obj = this.f11625h.get(str);
            p026bb.n.e(obj, "null cannot be cast to non-null type I of expo.modules.kotlin.activityresult.AppContextActivityResultRegistry.doDispatch");
            aVar.c().a(aVar.a().a((Serializable) obj, i10, intent));
            this.f11623f.remove(str);
            return;
        }
        if (bVarB == null || !bVarB.f(AbstractC1803k.b.STARTED) || aVar == null || !this.f11623f.contains(str)) {
            this.f11626i.putParcelable(str, new p071f.a(i10, intent));
            return;
        }
        Object obj2 = this.f11625h.get(str);
        p026bb.n.e(obj2, "null cannot be cast to non-null type I of expo.modules.kotlin.activityresult.AppContextActivityResultRegistry.doDispatch");
        Serializable serializable = (Serializable) obj2;
        aVar.b().a(serializable, aVar.a().a(serializable, i10, intent));
        this.f11623f.remove(str);
    }

    private final int i() {
        int iNextInt = this.f11619b.nextInt(2147418112);
        while (true) {
            int i10 = iNextInt + 65536;
            if (!this.f11620c.containsKey(Integer.valueOf(i10))) {
                return i10;
            }
            iNextInt = this.f11619b.nextInt(2147418112);
        }
    }

    private final androidx.appcompat.app.c j() {
        Activity activityA = this.f11618a.a();
        androidx.appcompat.app.c cVar = activityA instanceof androidx.appcompat.app.c ? (androidx.appcompat.app.c) activityA : null;
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalArgumentException("Current Activity is not available at the moment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(k kVar, int i10, IntentSender.SendIntentException sendIntentException) {
        kVar.g(i10, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(k kVar, String str, r rVar, AbstractC1803k.a aVar) {
        p026bb.n.g(rVar, "<unused var>");
        p026bb.n.g(aVar, "event");
        int i10 = c.f11632a[aVar.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            kVar.q(str);
            return;
        }
        a aVar2 = (a) kVar.f11624g.get(str);
        if (aVar2 == null) {
            return;
        }
        Bundle bundle = kVar.f11626i;
        p071f.a aVar3 = (p071f.a) (Build.VERSION.SDK_INT >= 33 ? (Parcelable) bundle.getParcelable(str, p071f.a.class) : bundle.getParcelable(str));
        if (aVar3 != null) {
            kVar.f11626i.remove(str);
            Object obj = kVar.f11625h.get(str);
            p026bb.n.e(obj, "null cannot be cast to non-null type I of expo.modules.kotlin.activityresult.AppContextActivityResultRegistry.register");
            Serializable serializable = (Serializable) obj;
            Object objA = aVar2.a().a(serializable, aVar3.b(), aVar3.a());
            if (aVar2.c() != null) {
                aVar2.c().a(objA);
            } else {
                aVar2.b().a(serializable, objA);
            }
        }
    }

    public final boolean g(int i10, int i11, Intent intent) {
        String str = (String) this.f11620c.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        h(str, i11, intent, (a) this.f11624g.get(str));
        return true;
    }

    public final void k(int i10, N9.d dVar, Serializable serializable) {
        Bundle bundleExtra;
        int i11;
        final int i12;
        p026bb.n.g(dVar, "contract");
        p026bb.n.g(serializable, "input");
        Intent intentB = dVar.b(j(), serializable);
        if (intentB.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentB.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentB.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        String action = intentB.getAction();
        if (action == null) {
            i11 = i10;
        } else {
            int iHashCode = action.hashCode();
            if (iHashCode != -1837081951) {
                if (iHashCode == -591152331 && action.equals("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST")) {
                    Parcelable parcelableExtra = Build.VERSION.SDK_INT >= 33 ? (Parcelable) intentB.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", p071f.g.class) : intentB.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
                    p026bb.n.d(parcelableExtra);
                    p071f.g gVar = (p071f.g) parcelableExtra;
                    try {
                        i12 = i10;
                        try {
                            U0.b.t(j(), gVar.d(), i12, gVar.a(), gVar.b(), gVar.c(), 0, bundle);
                            D d10 = D.f10906a;
                            return;
                        } catch (IntentSender.SendIntentException e10) {
                            e = e10;
                            final IntentSender.SendIntentException sendIntentException = e;
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: N9.j
                                @Override // java.lang.Runnable
                                public final void run() {
                                    k.l(this.f11615q, i12, sendIntentException);
                                }
                            });
                            return;
                        }
                    } catch (IntentSender.SendIntentException e11) {
                        e = e11;
                        i12 = i10;
                    }
                }
                i11 = i10;
            } else {
                i11 = i10;
                if (action.equals("androidx.activity.result.contract.action.REQUEST_PERMISSIONS")) {
                    String[] stringArrayExtra = intentB.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    if (stringArrayExtra == null) {
                        stringArrayExtra = new String[0];
                    }
                    U0.b.q(j(), stringArrayExtra, i11);
                    return;
                }
            }
        }
        U0.b.s(j(), intentB, i11, bundle);
    }

    public final void m(Context context) {
        p026bb.n.g(context, "context");
        n nVarE = new n(context).d("launchedKeys", this.f11623f).e("keyToRequestCode", this.f11621d);
        Map map = this.f11625h;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (this.f11623f.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        nVarE.f("keyToParamsForFallbackCallback", linkedHashMap).b("pendingResult", this.f11626i).c("random", this.f11619b).h();
    }

    public final f n(final String str, r rVar, N9.d dVar, e eVar) {
        p026bb.n.g(str, "key");
        p026bb.n.g(rVar, "lifecycleOwner");
        p026bb.n.g(dVar, "contract");
        p026bb.n.g(eVar, "fallbackCallback");
        AbstractC1803k abstractC1803kY = rVar.y();
        this.f11624g.put(str, new a(eVar, null, dVar));
        if (this.f11621d.get(str) == null) {
            int i10 = i();
            this.f11620c.put(Integer.valueOf(i10), str);
            this.f11621d.put(str, Integer.valueOf(i10));
            D d10 = D.f10906a;
        }
        InterfaceC1807o interfaceC1807o = new InterfaceC1807o() { // from class: N9.i
            @Override // androidx.lifecycle.InterfaceC1807o
            public final void j(r rVar2, AbstractC1803k.a aVar) {
                k.o(this.f11613q, str, rVar2, aVar);
            }
        };
        b bVar = (b) this.f11622e.get(str);
        if (bVar == null) {
            bVar = new b(abstractC1803kY);
        }
        bVar.a(interfaceC1807o);
        this.f11622e.put(str, bVar);
        return new d(dVar, this, str, eVar);
    }

    public final void p(Context context) {
        p026bb.n.g(context, "context");
        n nVar = new n(context);
        ArrayList arrayListL = nVar.l("launchedKeys");
        if (arrayListL != null) {
            this.f11623f = arrayListL;
        }
        Map mapN = nVar.n("keyToParamsForFallbackCallback");
        if (mapN != null) {
            this.f11625h.putAll(mapN);
        }
        Bundle bundleI = nVar.i("pendingResult");
        if (bundleI != null) {
            this.f11626i.putAll(bundleI);
        }
        Serializable serializableK = nVar.k("random");
        if (serializableK != null) {
            this.f11619b = (Random) serializableK;
        }
        Map mapM = nVar.m("keyToRequestCode");
        if (mapM != null) {
            for (Map.Entry entry : mapM.entrySet()) {
                String str = (String) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                this.f11621d.put(str, Integer.valueOf(iIntValue));
                this.f11620c.put(Integer.valueOf(iIntValue), str);
            }
        }
    }

    public final void q(String str) {
        Integer num;
        p026bb.n.g(str, "key");
        if (!this.f11623f.contains(str) && (num = (Integer) this.f11621d.remove(str)) != null) {
        }
        this.f11624g.remove(str);
        if (this.f11626i.containsKey(str)) {
            Bundle bundle = this.f11626i;
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + " : " + (Build.VERSION.SDK_INT >= 33 ? (Parcelable) bundle.getParcelable(str, p071f.a.class) : bundle.getParcelable(str)));
            this.f11626i.remove(str);
        }
        b bVar = (b) this.f11622e.get(str);
        if (bVar != null) {
            bVar.b();
        }
    }
}
