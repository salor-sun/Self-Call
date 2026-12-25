package p085g;

import Ma.v;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Na.O;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p111hb.g;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p085g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f35590a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(String[] strArr) {
            n.g(strArr, "input");
            Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
            n.f(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return intentPutExtra;
        }

        private a() {
        }
    }

    @Override // p085g.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String[] strArr) {
        n.g(context, "context");
        n.g(strArr, "input");
        return f35590a.a(strArr);
    }

    @Override // p085g.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public p085g.a.C0468a b(Context context, String[] strArr) {
        n.g(context, "context");
        n.g(strArr, "input");
        if (strArr.length == 0) {
            return new p085g.a.C0468a(O.i());
        }
        for (String str : strArr) {
            if (V0.b.a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(g.e(O.e(strArr.length), 16));
        for (String str2 : strArr) {
            Pair pairA = v.a(str2, Boolean.TRUE);
            linkedHashMap.put(pairA.c(), pairA.d());
        }
        return new p085g.a.C0468a(linkedHashMap);
    }

    @Override // p085g.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map c(int i10, Intent intent) {
        if (i10 != -1) {
            return O.i();
        }
        if (intent == null) {
            return O.i();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return O.i();
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i11 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i11 == 0));
        }
        return O.r(AbstractC1199u.c1(AbstractC1193n.O(stringArrayExtra), arrayList));
    }
}
