package expo.modules.quickactions;

import Ea.p;
import L9.s;
import Ma.D;
import Ma.v;
import Na.O;
import T9.k;
import U9.j;
import U9.l;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.PersistableBundle;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.E;
import p026bb.n;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.a0;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0011\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lexpo/modules/quickactions/a;", "LW9/c;", "<init>", "()V", "", "Lexpo/modules/quickactions/ActionObject;", "items", "LMa/D;", "w", "(Ljava/util/List;)V", "x", "", "icon", "", "v", "(Ljava/lang/String;)I", "Landroid/content/Context;", "context", "", "u", "(Landroid/content/Context;)Z", "LW9/e;", "d", "()LW9/e;", "s", "()Landroid/content/Context;", "Landroid/app/Activity;", "t", "()Landroid/app/Activity;", "currentActivity", "a", "expo-quick-actions_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class a extends W9.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static a f35114e;

    /* JADX INFO: renamed from: expo.modules.quickactions.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void c(ActionObject actionObject) {
            a aVar = a.f35114e;
            if (aVar != null) {
                aVar.j("onQuickAction", O.l(v.a("id", actionObject.getId()), v.a("title", actionObject.getTitle()), v.a("subtitle", actionObject.getSubtitle()), v.a("icon", actionObject.getIcon()), v.a("params", actionObject.getParams())));
            }
        }

        public final ActionObject a(Intent intent) {
            PersistableBundle persistableBundle;
            n.g(intent, "intent");
            if (!n.c(intent.getAction(), Ea.n.a()) || (persistableBundle = (PersistableBundle) intent.getParcelableExtra("shortcut_data")) == null) {
                return null;
            }
            return ActionObject.INSTANCE.b(persistableBundle);
        }

        public final void b(Intent intent) {
            PersistableBundle persistableBundle;
            n.g(intent, "intent");
            if (!n.c(intent.getAction(), Ea.n.a()) || (persistableBundle = (PersistableBundle) intent.getParcelableExtra("shortcut_data")) == null) {
                return;
            }
            a.INSTANCE.c(ActionObject.INSTANCE.b(persistableBundle));
        }

        private Companion() {
        }
    }

    static final class b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f35115q = new b();

        b() {
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map invoke() {
            p pVar = p.f4633a;
            Pair pairA = v.a("maxCount", pVar.b());
            ActionObject actionObjectA = pVar.a();
            return O.l(pairA, v.a("initial", actionObjectA != null ? O.l(v.a("id", actionObjectA.getId()), v.a("title", actionObjectA.getTitle()), v.a("subtitle", actionObjectA.getSubtitle()), v.a("icon", actionObjectA.getIcon()), v.a("params", actionObjectA.getParams())) : null));
        }
    }

    public static final class c implements Function2 {
        public c() {
        }

        public final void a(Object[] objArr, s sVar) throws k {
            n.g(objArr, "<unused var>");
            n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            a.this.w((List) sVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws k {
            a((Object[]) obj, (s) obj2);
            return D.f10906a;
        }
    }

    public static final class d implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f35117q = new d();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return E.n(List.class, p125ib.p.f37749c.d(E.m(ActionObject.class)));
        }
    }

    public static final class e implements Function1 {
        public e() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws k {
            n.g(objArr, "<destruct>");
            a.this.w((List) objArr[0]);
            return D.f10906a;
        }
    }

    public static final class f implements Function1 {
        public f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            boolean zU;
            n.g(objArr, "it");
            if (Build.VERSION.SDK_INT >= 25) {
                a aVar = a.this;
                zU = aVar.u(aVar.s());
            } else {
                zU = false;
            }
            return Boolean.valueOf(zU);
        }
    }

    public static final class g implements p012ab.a {
        public g() {
        }

        public final void a() {
            Companion companion = a.INSTANCE;
            a.f35114e = a.this;
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public static final class h implements p012ab.a {
        public final void a() {
            a.f35114e = null;
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public static final class i implements Function1 {
        public final void a(Intent intent) {
            n.g(intent, "it");
            a.INSTANCE.b(intent);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((Intent) obj);
            return D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context s() throws k {
        Context contextY = a().y();
        if (contextY != null) {
            return contextY;
        }
        throw new k();
    }

    private final Activity t() {
        return a().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u(Context context) {
        Object systemService = context.getSystemService("shortcut");
        n.e(systemService, "null cannot be cast to non-null type android.content.pm.ShortcutManager");
        ShortcutManager shortcutManagerA = Ea.f.a(systemService);
        if (Build.VERSION.SDK_INT >= 26) {
            return shortcutManagerA.isRequestPinShortcutSupported();
        }
        return true;
    }

    private final int v(String icon) {
        if (icon == null) {
            return 0;
        }
        if (q.N(icon, "asset:", false, 2, null)) {
            String strSubstring = icon.substring(6);
            n.f(strSubstring, "substring(...)");
            return v(strSubstring);
        }
        String packageName = s().getPackageName();
        Resources resources = s().getResources();
        n.f(resources, "getResources(...)");
        int identifier = resources.getIdentifier(icon, "drawable", packageName);
        return identifier == 0 ? resources.getIdentifier(icon, "mipmap", packageName) : identifier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(List items) throws k {
        if (Build.VERSION.SDK_INT >= 25) {
            x(items);
        }
    }

    private final void x(List items) throws k {
        Object systemService = s().getSystemService("shortcut");
        n.e(systemService, "null cannot be cast to non-null type android.content.pm.ShortcutManager");
        ShortcutManager shortcutManagerA = Ea.f.a(systemService);
        ArrayList arrayList = new ArrayList();
        Iterator it = items.iterator();
        while (it.hasNext()) {
            ActionObject actionObject = (ActionObject) it.next();
            Context contextS = s();
            Activity activityT = t();
            n.d(activityT);
            Intent intent = new Intent(contextS, activityT.getClass());
            intent.setAction(Ea.n.a());
            intent.putExtra("shortcut_data", actionObject.toBundle());
            Ea.e.a();
            ShortcutInfo.Builder longLabel = Ea.d.a(s(), actionObject.getId()).setShortLabel(actionObject.getTitle()).setLongLabel(actionObject.getTitle());
            n.f(longLabel, "setLongLabel(...)");
            int iV = v(actionObject.getIcon());
            if (iV > 0) {
                longLabel.setIcon(Icon.createWithResource(s(), iV));
            }
            ShortcutInfo shortcutInfoBuild = longLabel.setIntent(intent).build();
            if (shortcutInfoBuild != null) {
                arrayList.add(shortcutInfoBuild);
            }
        }
        shortcutManagerA.setDynamicShortcuts(arrayList);
    }

    @Override // W9.c
    public W9.e d() {
        U9.a nVar;
        U9.a fVar;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoQuickActions");
            if (n.c(List.class, s.class)) {
                fVar = new U9.f("setItems", new C1967b[0], new c());
            } else {
                a0 a0VarP = dVar.p();
                C1967b c1967b = (C1967b) C1969d.f27873a.a().get(new Pair(E.b(List.class), Boolean.FALSE));
                if (c1967b == null) {
                    c1967b = new C1967b(new P(E.b(List.class), false, d.f35117q), a0VarP);
                }
                C1967b[] c1967bArr = {c1967b};
                e eVar = new e();
                if (n.c(D.class, Integer.TYPE)) {
                    nVar = new l("setItems", c1967bArr, eVar);
                } else if (n.c(D.class, Boolean.TYPE)) {
                    nVar = new U9.h("setItems", c1967bArr, eVar);
                } else if (n.c(D.class, Double.TYPE)) {
                    nVar = new U9.i("setItems", c1967bArr, eVar);
                } else if (n.c(D.class, Float.TYPE)) {
                    nVar = new j("setItems", c1967bArr, eVar);
                } else {
                    nVar = n.c(D.class, String.class) ? new U9.n("setItems", c1967bArr, eVar) : new U9.s("setItems", c1967bArr, eVar);
                }
                fVar = nVar;
            }
            dVar.n().put("setItems", fVar);
            dVar.d(b.f35115q);
            dVar.n().put("isSupported", new U9.s("isSupported", new C1967b[0], new f()));
            Map mapY = dVar.y();
            S9.f fVar2 = S9.f.ON_NEW_INTENT;
            mapY.put(fVar2, new S9.d(fVar2, new i()));
            Map mapY2 = dVar.y();
            S9.f fVar3 = S9.f.MODULE_CREATE;
            mapY2.put(fVar3, new S9.a(fVar3, new g()));
            Map mapY3 = dVar.y();
            S9.f fVar4 = S9.f.MODULE_DESTROY;
            mapY3.put(fVar4, new S9.a(fVar4, new h()));
            dVar.g("onQuickAction");
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
