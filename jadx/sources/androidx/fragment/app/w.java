package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f24121a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f24122b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap f24123c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t f24124d;

    w() {
    }

    void A(t tVar) {
        this.f24124d = tVar;
    }

    Bundle B(String str, Bundle bundle) {
        return bundle != null ? (Bundle) this.f24123c.put(str, bundle) : (Bundle) this.f24123c.remove(str);
    }

    void a(i iVar) {
        if (this.f24121a.contains(iVar)) {
            throw new IllegalStateException("Fragment already added: " + iVar);
        }
        synchronized (this.f24121a) {
            this.f24121a.add(iVar);
        }
        iVar.f23915B = true;
    }

    void b() {
        this.f24122b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f24122b.get(str) != null;
    }

    void d(int i10) {
        for (v vVar : this.f24122b.values()) {
            if (vVar != null) {
                vVar.s(i10);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f24122b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (v vVar : this.f24122b.values()) {
                printWriter.print(str);
                if (vVar != null) {
                    i iVarK = vVar.k();
                    printWriter.println(iVarK);
                    iVarK.x(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f24121a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                i iVar = (i) this.f24121a.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(iVar.toString());
            }
        }
    }

    i f(String str) {
        v vVar = (v) this.f24122b.get(str);
        if (vVar != null) {
            return vVar.k();
        }
        return null;
    }

    i g(int i10) {
        for (int size = this.f24121a.size() - 1; size >= 0; size--) {
            i iVar = (i) this.f24121a.get(size);
            if (iVar != null && iVar.f23927N == i10) {
                return iVar;
            }
        }
        for (v vVar : this.f24122b.values()) {
            if (vVar != null) {
                i iVarK = vVar.k();
                if (iVarK.f23927N == i10) {
                    return iVarK;
                }
            }
        }
        return null;
    }

    i h(String str) {
        if (str != null) {
            for (int size = this.f24121a.size() - 1; size >= 0; size--) {
                i iVar = (i) this.f24121a.get(size);
                if (iVar != null && str.equals(iVar.f23929P)) {
                    return iVar;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (v vVar : this.f24122b.values()) {
            if (vVar != null) {
                i iVarK = vVar.k();
                if (str.equals(iVarK.f23929P)) {
                    return iVarK;
                }
            }
        }
        return null;
    }

    i i(String str) {
        i iVarA;
        for (v vVar : this.f24122b.values()) {
            if (vVar != null && (iVarA = vVar.k().A(str)) != null) {
                return iVarA;
            }
        }
        return null;
    }

    int j(i iVar) {
        View view;
        View view2;
        ViewGroup viewGroup = iVar.f23937X;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f24121a.indexOf(iVar);
        for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
            i iVar2 = (i) this.f24121a.get(i10);
            if (iVar2.f23937X == viewGroup && (view2 = iVar2.f23938Y) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f24121a.size()) {
                return -1;
            }
            i iVar3 = (i) this.f24121a.get(iIndexOf);
            if (iVar3.f23937X == viewGroup && (view = iVar3.f23938Y) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List k() {
        ArrayList arrayList = new ArrayList();
        for (v vVar : this.f24122b.values()) {
            if (vVar != null) {
                arrayList.add(vVar);
            }
        }
        return arrayList;
    }

    List l() {
        ArrayList arrayList = new ArrayList();
        for (v vVar : this.f24122b.values()) {
            if (vVar != null) {
                arrayList.add(vVar.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    HashMap m() {
        return this.f24123c;
    }

    v n(String str) {
        return (v) this.f24122b.get(str);
    }

    List o() {
        ArrayList arrayList;
        if (this.f24121a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f24121a) {
            arrayList = new ArrayList(this.f24121a);
        }
        return arrayList;
    }

    t p() {
        return this.f24124d;
    }

    Bundle q(String str) {
        return (Bundle) this.f24123c.get(str);
    }

    void r(v vVar) {
        i iVarK = vVar.k();
        if (c(iVarK.f23963v)) {
            return;
        }
        this.f24122b.put(iVarK.f23963v, vVar);
        if (iVarK.f23933T) {
            if (iVarK.f23932S) {
                this.f24124d.e(iVarK);
            } else {
                this.f24124d.o(iVarK);
            }
            iVarK.f23933T = false;
        }
        if (q.H0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + iVarK);
        }
    }

    void s(v vVar) {
        i iVarK = vVar.k();
        if (iVarK.f23932S) {
            this.f24124d.o(iVarK);
        }
        if (this.f24122b.get(iVarK.f23963v) == vVar && ((v) this.f24122b.put(iVarK.f23963v, null)) != null && q.H0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + iVarK);
        }
    }

    void t() {
        Iterator it = this.f24121a.iterator();
        while (it.hasNext()) {
            v vVar = (v) this.f24122b.get(((i) it.next()).f23963v);
            if (vVar != null) {
                vVar.m();
            }
        }
        for (v vVar2 : this.f24122b.values()) {
            if (vVar2 != null) {
                vVar2.m();
                i iVarK = vVar2.k();
                if (iVarK.f23916C && !iVarK.r0()) {
                    if (iVarK.f23917D && !this.f24123c.containsKey(iVarK.f23963v)) {
                        B(iVarK.f23963v, vVar2.q());
                    }
                    s(vVar2);
                }
            }
        }
    }

    void u(i iVar) {
        synchronized (this.f24121a) {
            this.f24121a.remove(iVar);
        }
        iVar.f23915B = false;
    }

    void v() {
        this.f24122b.clear();
    }

    void w(List list) {
        this.f24121a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                i iVarF = f(str);
                if (iVarF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (q.H0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + iVarF);
                }
                a(iVarF);
            }
        }
    }

    void x(HashMap map) {
        this.f24123c.clear();
        this.f24123c.putAll(map);
    }

    ArrayList y() {
        ArrayList arrayList = new ArrayList(this.f24122b.size());
        for (v vVar : this.f24122b.values()) {
            if (vVar != null) {
                i iVarK = vVar.k();
                B(iVarK.f23963v, vVar.q());
                arrayList.add(iVarK.f23963v);
                if (q.H0(2)) {
                    Log.v("FragmentManager", "Saved state of " + iVarK + ": " + iVarK.f23958r);
                }
            }
        }
        return arrayList;
    }

    ArrayList z() {
        synchronized (this.f24121a) {
            try {
                if (this.f24121a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f24121a.size());
                for (i iVar : this.f24121a) {
                    arrayList.add(iVar.f23963v);
                    if (q.H0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + iVar.f23963v + "): " + iVar);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
