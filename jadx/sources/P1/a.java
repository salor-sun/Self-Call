package P1;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f12639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f12640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f12641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f12642f;

    public a(long j10, int i10, List list, List list2, List list3, List list4) {
        this.f12637a = j10;
        this.f12638b = i10;
        this.f12639c = Collections.unmodifiableList(list);
        this.f12640d = Collections.unmodifiableList(list2);
        this.f12641e = Collections.unmodifiableList(list3);
        this.f12642f = Collections.unmodifiableList(list4);
    }
}
