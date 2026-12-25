package p180ma;

import Ma.D;
import Na.AbstractC1193n;
import Qa.e;
import Ra.b;
import android.content.Context;
import p166la.p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {
    public static final Object a(Context context, String[] strArr, String str, e eVar) {
        Object objA = p.f38880a.a(context, "bucket_id=? AND _id IN (" + AbstractC1193n.n0(strArr, ",", null, null, 0, null, null, 62, null) + " )", new String[]{str}, eVar);
        return objA == b.e() ? objA : D.f10906a;
    }
}
