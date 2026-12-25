package p177m7;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h;
import androidx.fragment.app.q;
import p219p7.AbstractC2807n;

/* JADX INFO: loaded from: classes2.dex */
public class r extends DialogInterfaceOnCancelListenerC1792h {

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private Dialog f39383J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private DialogInterface.OnCancelListener f39384K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private Dialog f39385L0;

    public static r n2(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        r rVar = new r();
        Dialog dialog2 = (Dialog) AbstractC2807n.g(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        rVar.f39383J0 = dialog2;
        if (onCancelListener != null) {
            rVar.f39384K0 = onCancelListener;
        }
        return rVar;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h
    public Dialog e2(Bundle bundle) {
        Dialog dialog = this.f39383J0;
        if (dialog != null) {
            return dialog;
        }
        k2(false);
        if (this.f39385L0 == null) {
            this.f39385L0 = new AlertDialog.Builder((Context) AbstractC2807n.f(H())).create();
        }
        return this.f39385L0;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h
    public void m2(q qVar, String str) {
        super.m2(qVar, str);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f39384K0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
