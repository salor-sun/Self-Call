package p177m7;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import p219p7.AbstractC2807n;

/* JADX INFO: renamed from: m7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class DialogFragmentC2662b extends DialogFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Dialog f39363q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DialogInterface.OnCancelListener f39364r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Dialog f39365s;

    public static DialogFragmentC2662b a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        DialogFragmentC2662b dialogFragmentC2662b = new DialogFragmentC2662b();
        Dialog dialog2 = (Dialog) AbstractC2807n.g(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        dialogFragmentC2662b.f39363q = dialog2;
        if (onCancelListener != null) {
            dialogFragmentC2662b.f39364r = onCancelListener;
        }
        return dialogFragmentC2662b;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f39364r;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f39363q;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f39365s == null) {
            this.f39365s = new AlertDialog.Builder((Context) AbstractC2807n.f(getActivity())).create();
        }
        return this.f39365s;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
