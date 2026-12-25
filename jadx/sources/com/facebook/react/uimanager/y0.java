package com.facebook.react.uimanager;

import java.util.Comparator;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class y0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f30348c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Comparator f30349d = new Comparator() { // from class: com.facebook.react.uimanager.x0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return y0.b((y0) obj, (y0) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30351b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        G5.b.a("ViewAtIndex", G5.a.ERROR);
    }

    public y0(int i10, int i11) {
        this.f30350a = i10;
        this.f30351b = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(y0 y0Var, y0 y0Var2) {
        return y0Var.f30351b - y0Var2.f30351b;
    }

    public boolean equals(Object obj) {
        if (obj != null && p026bb.n.c(obj.getClass(), y0.class)) {
            y0 y0Var = (y0) obj;
            if (this.f30351b == y0Var.f30351b && this.f30350a == y0Var.f30350a) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f30350a), Integer.valueOf(this.f30351b));
    }

    public String toString() {
        return "[" + this.f30350a + ", " + this.f30351b + "]";
    }
}
