package androidx.compose.ui.platform;

import G.Q1;
import Ma.InterfaceC1153e;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.platform.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1725v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class[] f22559a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: androidx.compose.ui.platform.v0$a */
    static final class a extends p026bb.p implements p012ab.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f22560r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ W2.f f22561s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ String f22562t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z10, W2.f fVar, String str) {
            super(0);
            this.f22560r = z10;
            this.f22561s = fVar;
            this.f22562t = str;
        }

        public final void a() {
            if (this.f22560r) {
                this.f22561s.e(this.f22562t);
            }
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.v0$b */
    static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f22563r = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(Object obj) {
            return Boolean.valueOf(AbstractC1725v0.f(obj));
        }
    }

    public static final C1721t0 b(View view, W2.i iVar) {
        Object parent = view.getParent();
        p026bb.n.e(parent, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent;
        Object tag = view2.getTag(T.j.f16490H);
        String strValueOf = tag instanceof String ? (String) tag : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(view2.getId());
        }
        return c(strValueOf, iVar);
    }

    public static final C1721t0 c(String str, W2.i iVar) {
        boolean z10;
        String str2 = P.e.class.getSimpleName() + ':' + str;
        W2.f fVarJ = iVar.j();
        Bundle bundleA = fVarJ.a(str2);
        final P.e eVarC = P.h.c(bundleA != null ? h(bundleA) : null, b.f22563r);
        try {
            fVarJ.c(str2, new W2.f.b() { // from class: androidx.compose.ui.platform.u0
                @Override // W2.f.b
                public final Bundle a() {
                    return AbstractC1725v0.d(eVarC);
                }
            });
            z10 = true;
        } catch (IllegalArgumentException unused) {
            z10 = false;
        }
        return new C1721t0(eVarC, new a(z10, fVarJ, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle d(P.e eVar) {
        return g(eVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(Object obj) {
        if (obj instanceof Q.B) {
            Q.B b10 = (Q.B) obj;
            if (b10.c() != Q1.g() && b10.c() != Q1.k() && b10.c() != Q1.h()) {
                return false;
            }
            Object value = b10.getValue();
            if (value == null) {
                return true;
            }
            return f(value);
        }
        if ((obj instanceof InterfaceC1153e) && (obj instanceof Serializable)) {
            return false;
        }
        for (Class cls : f22559a) {
            if (cls.isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    private static final Bundle g(Map map) {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            bundle.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
        }
        return bundle;
    }

    private static final Map h(Bundle bundle) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(str);
            p026bb.n.e(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>");
            linkedHashMap.put(str, parcelableArrayList);
        }
        return linkedHashMap;
    }
}
