package K8;

import android.animation.FloatEvaluator;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends FloatEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f8272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f8273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Number f8274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Number f8275d;

    public a(Function1 function1, Function1 function2) {
        n.g(function1, "startValueProvider");
        n.g(function2, "endValueProvider");
        this.f8272a = function1;
        this.f8273b = function2;
    }

    private final Number a(Number number) {
        if (this.f8275d == null) {
            this.f8275d = (Number) this.f8273b.c(number);
        }
        return this.f8275d;
    }

    private final Number b(Number number) {
        if (this.f8274c == null) {
            this.f8274c = (Number) this.f8272a.c(number);
        }
        return this.f8274c;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.animation.TypeEvaluator
    public Float evaluate(float f10, Number number, Number number2) {
        Number numberB = b(number);
        Number numberA = a(number2);
        if (numberB == null || numberA == null) {
            return null;
        }
        return super.evaluate(f10, numberB, numberA);
    }
}
