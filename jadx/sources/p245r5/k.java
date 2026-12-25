package p245r5;

import android.util.SparseArray;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final SparseArray f42383a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f42384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a f42385c;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f42386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f42387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        LinkedList f42388c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a f42389d;

        public String toString() {
            return "LinkedEntry(key: " + this.f42387b + ")";
        }

        private a(a aVar, int i10, LinkedList linkedList, a aVar2) {
            this.f42386a = aVar;
            this.f42387b = i10;
            this.f42388c = linkedList;
            this.f42389d = aVar2;
        }
    }

    private void b(a aVar) {
        if (aVar == null || !aVar.f42388c.isEmpty()) {
            return;
        }
        d(aVar);
        this.f42383a.remove(aVar.f42387b);
    }

    private void c(a aVar) {
        if (this.f42384b == aVar) {
            return;
        }
        d(aVar);
        a aVar2 = this.f42384b;
        if (aVar2 == null) {
            this.f42384b = aVar;
            this.f42385c = aVar;
        } else {
            aVar.f42389d = aVar2;
            aVar2.f42386a = aVar;
            this.f42384b = aVar;
        }
    }

    private synchronized void d(a aVar) {
        try {
            a aVar2 = aVar.f42386a;
            a aVar3 = aVar.f42389d;
            if (aVar2 != null) {
                aVar2.f42389d = aVar3;
            }
            if (aVar3 != null) {
                aVar3.f42386a = aVar2;
            }
            aVar.f42386a = null;
            aVar.f42389d = null;
            if (aVar == this.f42384b) {
                this.f42384b = aVar3;
            }
            if (aVar == this.f42385c) {
                this.f42385c = aVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Object a(int i10) {
        a aVar = (a) this.f42383a.get(i10);
        if (aVar == null) {
            return null;
        }
        Object objPollFirst = aVar.f42388c.pollFirst();
        c(aVar);
        return objPollFirst;
    }

    public synchronized void e(int i10, Object obj) {
        try {
            a aVar = (a) this.f42383a.get(i10);
            if (aVar == null) {
                a aVar2 = new a(null, i10, new LinkedList(), null);
                this.f42383a.put(i10, aVar2);
                aVar = aVar2;
            }
            aVar.f42388c.addLast(obj);
            c(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Object f() {
        a aVar = this.f42385c;
        if (aVar == null) {
            return null;
        }
        Object objPollLast = aVar.f42388c.pollLast();
        b(aVar);
        return objPollLast;
    }
}
