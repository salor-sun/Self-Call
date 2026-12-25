package p173m3;

import Wc.InterfaceC1574i;
import Wc.InterfaceC1575j;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p187n3.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f39236a = new a();

    private a() {
    }

    public final q a(InterfaceC1575j interfaceC1575j) {
        int i10 = Integer.parseInt(interfaceC1575j.V());
        long j10 = Long.parseLong(interfaceC1575j.V());
        long j11 = Long.parseLong(interfaceC1575j.V());
        n.a aVar = new n.a();
        int i11 = Integer.parseInt(interfaceC1575j.V());
        for (int i12 = 0; i12 < i11; i12++) {
            e.b(aVar, interfaceC1575j.V());
        }
        return new q(i10, j10, j11, aVar.b(), null, null, 48, null);
    }

    public final void b(q qVar, InterfaceC1574i interfaceC1574i) {
        interfaceC1574i.h0(qVar.d()).writeByte(10);
        interfaceC1574i.h0(qVar.f()).writeByte(10);
        interfaceC1574i.h0(qVar.g()).writeByte(10);
        Set<Map.Entry> setEntrySet = qVar.e().b().entrySet();
        Iterator it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        interfaceC1574i.h0(size).writeByte(10);
        for (Map.Entry entry : setEntrySet) {
            Iterator it2 = ((List) entry.getValue()).iterator();
            while (it2.hasNext()) {
                interfaceC1574i.O((String) entry.getKey()).O(":").O((String) it2.next()).writeByte(10);
            }
        }
    }
}
