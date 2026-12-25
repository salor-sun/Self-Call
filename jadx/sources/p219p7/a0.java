package p219p7;

import android.content.ComponentName;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f41224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ComponentName f41226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f41228e;

    public a0(String str, String str2, int i10, boolean z10) {
        AbstractC2807n.d(str);
        this.f41224a = str;
        AbstractC2807n.d(str2);
        this.f41225b = str2;
        this.f41226c = null;
        this.f41227d = 4225;
        this.f41228e = z10;
    }

    public final String a() {
        return this.f41224a;
    }

    public final String b() {
        return this.f41225b;
    }

    public final ComponentName c() {
        return this.f41226c;
    }

    public final boolean d() {
        return this.f41228e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return AbstractC2806m.a(this.f41224a, a0Var.f41224a) && AbstractC2806m.a(this.f41225b, a0Var.f41225b) && AbstractC2806m.a(this.f41226c, a0Var.f41226c) && this.f41228e == a0Var.f41228e;
    }

    public final int hashCode() {
        return AbstractC2806m.b(this.f41224a, this.f41225b, this.f41226c, 4225, Boolean.valueOf(this.f41228e));
    }

    public final String toString() {
        String str = this.f41224a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f41226c;
        AbstractC2807n.f(componentName);
        return componentName.flattenToString();
    }
}
