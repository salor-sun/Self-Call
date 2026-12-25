package androidx.compose.ui.layout;

import Na.AbstractC1193n;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class e implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f21960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z[] f21961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f21962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o f21963e;

    public e(String str, z[] zVarArr) {
        this.f21960b = str;
        this.f21961c = zVarArr;
        o.a aVar = o.f22037a;
        ArrayList arrayList = new ArrayList(zVarArr.length);
        for (z zVar : zVarArr) {
            arrayList.add(zVar.a());
        }
        o[] oVarArr = (o[]) arrayList.toArray(new o[0]);
        this.f21962d = q.b(aVar, (o[]) Arrays.copyOf(oVarArr, oVarArr.length));
        o.a aVar2 = o.f22037a;
        z[] zVarArr2 = this.f21961c;
        ArrayList arrayList2 = new ArrayList(zVarArr2.length);
        for (z zVar2 : zVarArr2) {
            arrayList2.add(zVar2.b());
        }
        o[] oVarArr2 = (o[]) arrayList2.toArray(new o[0]);
        this.f21963e = q.b(aVar2, (o[]) Arrays.copyOf(oVarArr2, oVarArr2.length));
    }

    @Override // androidx.compose.ui.layout.z
    public o a() {
        return this.f21962d;
    }

    @Override // androidx.compose.ui.layout.z
    public o b() {
        return this.f21963e;
    }

    public String toString() {
        String str = this.f21960b;
        return str == null ? AbstractC1193n.n0(this.f21961c, null, "innermostOf(", ")", 0, null, null, 57, null) : str;
    }
}
