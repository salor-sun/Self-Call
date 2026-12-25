package F;

import Na.AbstractC1199u;
import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends ViewGroup {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f4905q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f4906r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f4907s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final j f4908t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f4909u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context);
        p026bb.n.g(context, "context");
        this.f4905q = 5;
        ArrayList arrayList = new ArrayList();
        this.f4906r = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f4907s = arrayList2;
        this.f4908t = new j();
        setClipChildren(false);
        k kVar = new k(context);
        addView(kVar);
        arrayList.add(kVar);
        arrayList2.add(kVar);
        this.f4909u = 1;
        setTag(T.j.f16491I, Boolean.TRUE);
    }

    public final void a(a aVar) {
        p026bb.n.g(aVar, "<this>");
        aVar.n();
        k kVarB = this.f4908t.b(aVar);
        if (kVarB != null) {
            kVarB.f();
            this.f4908t.c(aVar);
            this.f4907s.add(kVarB);
        }
    }

    public final k b(a aVar) {
        p026bb.n.g(aVar, "<this>");
        k kVarB = this.f4908t.b(aVar);
        if (kVarB != null) {
            return kVarB;
        }
        k kVar = (k) AbstractC1199u.J(this.f4907s);
        if (kVar == null) {
            if (this.f4909u > AbstractC1199u.n(this.f4906r)) {
                Context context = getContext();
                p026bb.n.f(context, "context");
                kVar = new k(context);
                addView(kVar);
                this.f4906r.add(kVar);
            } else {
                kVar = (k) this.f4906r.get(this.f4909u);
                a aVarA = this.f4908t.a(kVar);
                if (aVarA != null) {
                    aVarA.n();
                    this.f4908t.c(aVarA);
                    kVar.f();
                }
            }
            int i10 = this.f4909u;
            if (i10 < this.f4905q - 1) {
                this.f4909u = i10 + 1;
            } else {
                this.f4909u = 0;
            }
        }
        this.f4908t.d(aVar, kVar);
        return kVar;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
