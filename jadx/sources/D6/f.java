package D6;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3616c;

    public f(Context context, int i10) {
        this.f3614a = context;
        this.f3616c = i10;
        a aVar = new a(5);
        this.f3615b = aVar;
        aVar.a(context.getApplicationInfo().sourceDir);
    }

    @Override // D6.i
    public h get() {
        return new e(new g(this.f3614a, this.f3615b), new b(this.f3614a, this.f3615b), new l(), new c(this.f3614a), new j(this.f3616c), new d(), new k(), new l());
    }
}
