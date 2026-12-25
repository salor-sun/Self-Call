package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected Context f20503q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected Context f20504r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected e f20505s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected LayoutInflater f20506t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected LayoutInflater f20507u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private j.a f20508v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f20509w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f20510x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected k f20511y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f20512z;

    public a(Context context, int i10, int i11) {
        this.f20503q = context;
        this.f20506t = LayoutInflater.from(context);
        this.f20509w = i10;
        this.f20510x = i11;
    }

    protected void a(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f20511y).addView(view, i10);
    }

    public abstract void b(g gVar, k.a aVar);

    @Override // androidx.appcompat.view.menu.j
    public void c(e eVar, boolean z10) {
        j.a aVar = this.f20508v;
        if (aVar != null) {
            aVar.c(eVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void e(j.a aVar) {
        this.f20508v = aVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.j
    public boolean g(m mVar) {
        j.a aVar = this.f20508v;
        e eVar = mVar;
        if (aVar == null) {
            return false;
        }
        if (mVar == null) {
            eVar = this.f20505s;
        }
        return aVar.d(eVar);
    }

    @Override // androidx.appcompat.view.menu.j
    public int getId() {
        return this.f20512z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.j
    public void i(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f20511y;
        if (viewGroup == null) {
            return;
        }
        e eVar = this.f20505s;
        int i10 = 0;
        if (eVar != null) {
            eVar.t();
            ArrayList arrayListG = this.f20505s.G();
            int size = arrayListG.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                g gVar = (g) arrayListG.get(i12);
                if (s(i11, gVar)) {
                    View childAt = viewGroup.getChildAt(i11);
                    g itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                    View viewP = p(gVar, childAt, viewGroup);
                    if (gVar != itemData) {
                        viewP.setPressed(false);
                        viewP.jumpDrawablesToCurrentState();
                    }
                    if (viewP != childAt) {
                        a(viewP, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!n(viewGroup, i10)) {
                i10++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean k(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void l(Context context, e eVar) {
        this.f20504r = context;
        this.f20507u = LayoutInflater.from(context);
        this.f20505s = eVar;
    }

    public k.a m(ViewGroup viewGroup) {
        return (k.a) this.f20506t.inflate(this.f20510x, viewGroup, false);
    }

    protected boolean n(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    public j.a o() {
        return this.f20508v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View p(g gVar, View view, ViewGroup viewGroup) {
        k.a aVarM = view instanceof k.a ? (k.a) view : m(viewGroup);
        b(gVar, aVarM);
        return (View) aVarM;
    }

    public k q(ViewGroup viewGroup) {
        if (this.f20511y == null) {
            k kVar = (k) this.f20506t.inflate(this.f20509w, viewGroup, false);
            this.f20511y = kVar;
            kVar.a(this.f20505s);
            i(true);
        }
        return this.f20511y;
    }

    public void r(int i10) {
        this.f20512z = i10;
    }

    public abstract boolean s(int i10, g gVar);
}
