package p085g;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p085g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f35591a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // p085g.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, Intent intent) {
        n.g(context, "context");
        n.g(intent, "input");
        return intent;
    }

    @Override // p085g.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public p071f.a c(int i10, Intent intent) {
        return new p071f.a(i10, intent);
    }
}
