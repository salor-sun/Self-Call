package p085g;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p071f.g;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p085g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f35592a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // p085g.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, g gVar) {
        n.g(context, "context");
        n.g(gVar, "input");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", gVar);
        n.f(intentPutExtra, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
        return intentPutExtra;
    }

    @Override // p085g.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public p071f.a c(int i10, Intent intent) {
        return new p071f.a(i10, intent);
    }
}
