package androidx.fragment.app;

import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1785a extends x implements q.m {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final q f23844t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f23845u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f23846v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f23847w;

    C1785a(q qVar) {
        super(qVar.s0(), qVar.u0() != null ? qVar.u0().q().getClassLoader() : null);
        this.f23846v = -1;
        this.f23847w = false;
        this.f23844t = qVar;
    }

    public String A() {
        return this.f24135k;
    }

    public void B() {
        if (this.f24143s != null) {
            for (int i10 = 0; i10 < this.f24143s.size(); i10++) {
                ((Runnable) this.f24143s.get(i10)).run();
            }
            this.f24143s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    i C(ArrayList arrayList, i iVar) {
        for (int size = this.f24127c.size() - 1; size >= 0; size--) {
            x.a aVar = (x.a) this.f24127c.get(size);
            int i10 = aVar.f24144a;
            if (i10 == 1) {
                arrayList.remove(aVar.f24145b);
            } else if (i10 != 3) {
                switch (i10) {
                    case 6:
                        arrayList.add(aVar.f24145b);
                        break;
                    case 7:
                        arrayList.remove(aVar.f24145b);
                        break;
                    case 8:
                        iVar = null;
                        break;
                    case 9:
                        iVar = aVar.f24145b;
                        break;
                    case 10:
                        aVar.f24152i = aVar.f24151h;
                        break;
                }
            } else {
                arrayList.add(aVar.f24145b);
            }
        }
        return iVar;
    }

    @Override // androidx.fragment.app.q.m
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (q.H0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f24133i) {
            return true;
        }
        this.f23844t.g(this);
        return true;
    }

    @Override // androidx.fragment.app.x
    public int g() {
        return u(false);
    }

    @Override // androidx.fragment.app.x
    public int h() {
        return u(true);
    }

    @Override // androidx.fragment.app.x
    public void i() {
        k();
        this.f23844t.Z(this, false);
    }

    @Override // androidx.fragment.app.x
    public void j() {
        k();
        this.f23844t.Z(this, true);
    }

    @Override // androidx.fragment.app.x
    void l(int i10, i iVar, String str, int i11) {
        super.l(i10, iVar, str, i11);
        iVar.f23923J = this.f23844t;
    }

    @Override // androidx.fragment.app.x
    public x m(i iVar) {
        q qVar = iVar.f23923J;
        if (qVar == null || qVar == this.f23844t) {
            return super.m(iVar);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + iVar.toString() + " is already attached to a FragmentManager.");
    }

    void t(int i10) {
        if (this.f24133i) {
            if (q.H0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            int size = this.f24127c.size();
            for (int i11 = 0; i11 < size; i11++) {
                x.a aVar = (x.a) this.f24127c.get(i11);
                i iVar = aVar.f24145b;
                if (iVar != null) {
                    iVar.f23922I += i10;
                    if (q.H0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f24145b + " to " + aVar.f24145b.f23922I);
                    }
                }
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f23846v >= 0) {
            sb2.append(" #");
            sb2.append(this.f23846v);
        }
        if (this.f24135k != null) {
            sb2.append(" ");
            sb2.append(this.f24135k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    int u(boolean z10) {
        if (this.f23845u) {
            throw new IllegalStateException("commit already called");
        }
        if (q.H0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C("FragmentManager"));
            v("  ", printWriter);
            printWriter.close();
        }
        this.f23845u = true;
        if (this.f24133i) {
            this.f23846v = this.f23844t.j();
        } else {
            this.f23846v = -1;
        }
        this.f23844t.W(this, z10);
        return this.f23846v;
    }

    public void v(String str, PrintWriter printWriter) {
        w(str, printWriter, true);
    }

    public void w(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f24135k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f23846v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f23845u);
            if (this.f24132h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f24132h));
            }
            if (this.f24128d != 0 || this.f24129e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f24128d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f24129e));
            }
            if (this.f24130f != 0 || this.f24131g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f24130f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f24131g));
            }
            if (this.f24136l != 0 || this.f24137m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f24136l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f24137m);
            }
            if (this.f24138n != 0 || this.f24139o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f24138n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f24139o);
            }
        }
        if (this.f24127c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f24127c.size();
        for (int i10 = 0; i10 < size; i10++) {
            x.a aVar = (x.a) this.f24127c.get(i10);
            switch (aVar.f24144a) {
                case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f24144a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f24145b);
            if (z10) {
                if (aVar.f24147d != 0 || aVar.f24148e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f24147d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f24148e));
                }
                if (aVar.f24149f != 0 || aVar.f24150g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f24149f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f24150g));
                }
            }
        }
    }

    void x() {
        int size = this.f24127c.size();
        for (int i10 = 0; i10 < size; i10++) {
            x.a aVar = (x.a) this.f24127c.get(i10);
            i iVar = aVar.f24145b;
            if (iVar != null) {
                iVar.f23917D = this.f23847w;
                iVar.R1(false);
                iVar.Q1(this.f24132h);
                iVar.T1(this.f24140p, this.f24141q);
            }
            switch (aVar.f24144a) {
                case 1:
                    iVar.M1(aVar.f24147d, aVar.f24148e, aVar.f24149f, aVar.f24150g);
                    this.f23844t.h1(iVar, false);
                    this.f23844t.h(iVar);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f24144a);
                case 3:
                    iVar.M1(aVar.f24147d, aVar.f24148e, aVar.f24149f, aVar.f24150g);
                    this.f23844t.a1(iVar);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    iVar.M1(aVar.f24147d, aVar.f24148e, aVar.f24149f, aVar.f24150g);
                    this.f23844t.E0(iVar);
                    break;
                case 5:
                    iVar.M1(aVar.f24147d, aVar.f24148e, aVar.f24149f, aVar.f24150g);
                    this.f23844t.h1(iVar, false);
                    this.f23844t.l1(iVar);
                    break;
                case 6:
                    iVar.M1(aVar.f24147d, aVar.f24148e, aVar.f24149f, aVar.f24150g);
                    this.f23844t.u(iVar);
                    break;
                case 7:
                    iVar.M1(aVar.f24147d, aVar.f24148e, aVar.f24149f, aVar.f24150g);
                    this.f23844t.h1(iVar, false);
                    this.f23844t.l(iVar);
                    break;
                case 8:
                    this.f23844t.j1(iVar);
                    break;
                case 9:
                    this.f23844t.j1(null);
                    break;
                case 10:
                    this.f23844t.i1(iVar, aVar.f24152i);
                    break;
            }
        }
    }

    void y() {
        for (int size = this.f24127c.size() - 1; size >= 0; size--) {
            x.a aVar = (x.a) this.f24127c.get(size);
            i iVar = aVar.f24145b;
            if (iVar != null) {
                iVar.f23917D = this.f23847w;
                iVar.R1(true);
                iVar.Q1(q.e1(this.f24132h));
                iVar.T1(this.f24141q, this.f24140p);
            }
            switch (aVar.f24144a) {
                case 1:
                    iVar.M1(aVar.f24147d, aVar.f24148e, aVar.f24149f, aVar.f24150g);
                    this.f23844t.h1(iVar, true);
                    this.f23844t.a1(iVar);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f24144a);
                case 3:
                    iVar.M1(aVar.f24147d, aVar.f24148e, aVar.f24149f, aVar.f24150g);
                    this.f23844t.h(iVar);
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    iVar.M1(aVar.f24147d, aVar.f24148e, aVar.f24149f, aVar.f24150g);
                    this.f23844t.l1(iVar);
                    break;
                case 5:
                    iVar.M1(aVar.f24147d, aVar.f24148e, aVar.f24149f, aVar.f24150g);
                    this.f23844t.h1(iVar, true);
                    this.f23844t.E0(iVar);
                    break;
                case 6:
                    iVar.M1(aVar.f24147d, aVar.f24148e, aVar.f24149f, aVar.f24150g);
                    this.f23844t.l(iVar);
                    break;
                case 7:
                    iVar.M1(aVar.f24147d, aVar.f24148e, aVar.f24149f, aVar.f24150g);
                    this.f23844t.h1(iVar, true);
                    this.f23844t.u(iVar);
                    break;
                case 8:
                    this.f23844t.j1(null);
                    break;
                case 9:
                    this.f23844t.j1(iVar);
                    break;
                case 10:
                    this.f23844t.i1(iVar, aVar.f24151h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    i z(ArrayList arrayList, i iVar) {
        i iVar2 = iVar;
        int i10 = 0;
        while (i10 < this.f24127c.size()) {
            x.a aVar = (x.a) this.f24127c.get(i10);
            int i11 = aVar.f24144a;
            if (i11 == 1) {
                arrayList.add(aVar.f24145b);
            } else if (i11 == 2) {
                i iVar3 = aVar.f24145b;
                int i12 = iVar3.f23928O;
                boolean z10 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    i iVar4 = (i) arrayList.get(size);
                    if (iVar4.f23928O == i12) {
                        if (iVar4 == iVar3) {
                            z10 = true;
                        } else {
                            if (iVar4 == iVar2) {
                                this.f24127c.add(i10, new x.a(9, iVar4, true));
                                i10++;
                                iVar2 = null;
                            }
                            x.a aVar2 = new x.a(3, iVar4, true);
                            aVar2.f24147d = aVar.f24147d;
                            aVar2.f24149f = aVar.f24149f;
                            aVar2.f24148e = aVar.f24148e;
                            aVar2.f24150g = aVar.f24150g;
                            this.f24127c.add(i10, aVar2);
                            arrayList.remove(iVar4);
                            i10++;
                        }
                    }
                }
                if (z10) {
                    this.f24127c.remove(i10);
                    i10--;
                } else {
                    aVar.f24144a = 1;
                    aVar.f24146c = true;
                    arrayList.add(iVar3);
                }
            } else if (i11 == 3 || i11 == 6) {
                arrayList.remove(aVar.f24145b);
                i iVar5 = aVar.f24145b;
                if (iVar5 == iVar2) {
                    this.f24127c.add(i10, new x.a(9, iVar5));
                    i10++;
                    iVar2 = null;
                }
            } else if (i11 == 7) {
                arrayList.add(aVar.f24145b);
            } else if (i11 == 8) {
                this.f24127c.add(i10, new x.a(9, iVar2, true));
                aVar.f24146c = true;
                i10++;
                iVar2 = aVar.f24145b;
            }
            i10++;
        }
        return iVar2;
    }
}
