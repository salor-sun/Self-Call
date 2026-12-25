package com.facebook.react.modules.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.AbstractC1735a0;
import androidx.core.view.C1734a;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h;
import com.facebook.react.AbstractC2079l;
import com.facebook.react.AbstractC2081n;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p087g1.B;
import p099h.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001bB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B!\b\u0011\u0012\f\u0010\u0007\u001a\b\u0018\u00010\u0005R\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0003\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\b\u0018\u00010\u0005R\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/facebook/react/modules/dialog/a;", "Landroidx/fragment/app/h;", "Landroid/content/DialogInterface$OnClickListener;", "<init>", "()V", "Lcom/facebook/react/modules/dialog/DialogModule$a;", "Lcom/facebook/react/modules/dialog/DialogModule;", "listener", "Landroid/os/Bundle;", "arguments", "(Lcom/facebook/react/modules/dialog/DialogModule$a;Landroid/os/Bundle;)V", "savedInstanceState", "Landroid/app/Dialog;", "e2", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "", "which", "LMa/D;", "onClick", "(Landroid/content/DialogInterface;I)V", "onDismiss", "(Landroid/content/DialogInterface;)V", "J0", "Lcom/facebook/react/modules/dialog/DialogModule$a;", "K0", "a", "ReactAndroid_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class a extends DialogInterfaceOnCancelListenerC1792h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: K0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: J0, reason: collision with root package name and from kotlin metadata */
    private final DialogModule.a listener;

    /* JADX INFO: renamed from: com.facebook.react.modules.dialog.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {

        /* JADX INFO: renamed from: com.facebook.react.modules.dialog.a$a$a, reason: collision with other inner class name */
        public static final class C0406a extends C1734a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ TextView f29709d;

            C0406a(TextView textView) {
                this.f29709d = textView;
            }

            @Override // androidx.core.view.C1734a
            public void g(View view, B b10) {
                n.g(view, "view");
                n.g(b10, "info");
                super.g(this.f29709d, b10);
                b10.G0(true);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Dialog a(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
            androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(context);
            if (bundle.containsKey("title")) {
                String str = (String) A5.a.c(bundle.getString("title"));
                n.d(str);
                aVar.b(d(context, str));
            }
            if (bundle.containsKey("button_positive")) {
                aVar.i(bundle.getString("button_positive"), onClickListener);
            }
            if (bundle.containsKey("button_negative")) {
                aVar.f(bundle.getString("button_negative"), onClickListener);
            }
            if (bundle.containsKey("button_neutral")) {
                aVar.g(bundle.getString("button_neutral"), onClickListener);
            }
            if (bundle.containsKey("message")) {
                aVar.e(bundle.getString("message"));
            }
            if (bundle.containsKey("items")) {
                aVar.d(bundle.getCharSequenceArray("items"), onClickListener);
            }
            androidx.appcompat.app.b bVarCreate = aVar.create();
            n.f(bVarCreate, "create(...)");
            return bVarCreate;
        }

        private final Dialog b(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            if (bundle.containsKey("title")) {
                String str = (String) A5.a.c(bundle.getString("title"));
                n.d(str);
                builder.setCustomTitle(d(context, str));
            }
            if (bundle.containsKey("button_positive")) {
                builder.setPositiveButton(bundle.getString("button_positive"), onClickListener);
            }
            if (bundle.containsKey("button_negative")) {
                builder.setNegativeButton(bundle.getString("button_negative"), onClickListener);
            }
            if (bundle.containsKey("button_neutral")) {
                builder.setNeutralButton(bundle.getString("button_neutral"), onClickListener);
            }
            if (bundle.containsKey("message")) {
                builder.setMessage(bundle.getString("message"));
            }
            if (bundle.containsKey("items")) {
                builder.setItems(bundle.getCharSequenceArray("items"), onClickListener);
            }
            AlertDialog alertDialogCreate = builder.create();
            n.f(alertDialogCreate, "create(...)");
            return alertDialogCreate;
        }

        private final View d(Context context, String str) {
            View viewInflate = LayoutInflater.from(context).inflate(AbstractC2081n.f29778a, (ViewGroup) null);
            n.f(viewInflate, "inflate(...)");
            Object objC = A5.a.c(viewInflate.findViewById(AbstractC2079l.f29602l));
            n.f(objC, "assertNotNull(...)");
            TextView textView = (TextView) objC;
            textView.setText(str);
            textView.setFocusable(true);
            if (Build.VERSION.SDK_INT >= 28) {
                textView.setAccessibilityHeading(true);
                return viewInflate;
            }
            AbstractC1735a0.m0(textView, new C0406a(textView));
            return viewInflate;
        }

        private final boolean e(Context context) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(j.f36523y0);
            n.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(j.f36296D0);
            typedArrayObtainStyledAttributes.recycle();
            return zHasValue;
        }

        public final Dialog c(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
            n.g(context, "activityContext");
            n.g(bundle, "arguments");
            n.g(onClickListener, "fragment");
            return e(context) ? a(context, bundle, onClickListener) : b(context, bundle, onClickListener);
        }

        private Companion() {
        }
    }

    public a() {
        this.listener = null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h
    public Dialog e2(Bundle savedInstanceState) {
        Companion companion = INSTANCE;
        androidx.fragment.app.j jVarF1 = F1();
        n.f(jVarF1, "requireActivity(...)");
        Bundle bundleG1 = G1();
        n.f(bundleG1, "requireArguments(...)");
        return companion.c(jVarF1, bundleG1, this);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialog, int which) {
        n.g(dialog, "dialog");
        DialogModule.a aVar = this.listener;
        if (aVar != null) {
            aVar.onClick(dialog, which);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1792h, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        n.g(dialog, "dialog");
        super.onDismiss(dialog);
        DialogModule.a aVar = this.listener;
        if (aVar != null) {
            aVar.onDismiss(dialog);
        }
    }

    public a(DialogModule.a aVar, Bundle bundle) {
        this.listener = aVar;
        N1(bundle);
    }
}
