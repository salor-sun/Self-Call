package P1;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f12685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f12686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f12687e;

    public g(String str, long j10, List list, List list2) {
        this(str, j10, list, list2, null);
    }

    public int a(int i10) {
        int size = this.f12685c.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((a) this.f12685c.get(i11)).f12638b == i10) {
                return i11;
            }
        }
        return -1;
    }

    public g(String str, long j10, List list, List list2, e eVar) {
        this.f12683a = str;
        this.f12684b = j10;
        this.f12685c = Collections.unmodifiableList(list);
        this.f12686d = Collections.unmodifiableList(list2);
        this.f12687e = eVar;
    }
}
