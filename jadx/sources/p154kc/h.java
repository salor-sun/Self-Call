package p154kc;

import Ta.a;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public enum h {
    CAPTURED_TYPE_SCOPE("No member resolution should be done on captured type, it used only during constraint system resolution"),
    INTEGER_LITERAL_TYPE_SCOPE("Scope for integer literal type (%s)"),
    ERASED_RECEIVER_TYPE_SCOPE("Error scope for erased receiver type"),
    SCOPE_FOR_ABBREVIATION_TYPE("Scope for abbreviation %s"),
    STUB_TYPE_SCOPE("Scope for stub type %s"),
    NON_CLASSIFIER_SUPER_TYPE_SCOPE("A scope for common supertype which is not a normal classifier"),
    ERROR_TYPE_SCOPE("Scope for error type %s"),
    UNSUPPORTED_TYPE_SCOPE("Scope for unsupported type %s"),
    SCOPE_FOR_ERROR_CLASS("Error scope for class %s with arguments: %s"),
    SCOPE_FOR_ERROR_RESOLUTION_CANDIDATE("Error resolution candidate for call %s");


    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f38596C = a.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f38606q;

    h(String str) {
        this.f38606q = str;
    }

    public final String f() {
        return this.f38606q;
    }
}
