/* original: p290u8.d */
package com.lalstelf.selfcall.callengine;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.telecom.TelecomManager;
import android.util.Log;
import java.util.UUID;

/* JADX INFO: renamed from: com.lalstelf.selfcall.callengine.IncomingCallHandler */
public final class IncomingCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final IncomingCallHandler f43507a = new IncomingCallHandler();

    private IncomingCallHandler() {
    }

    public final void a(Context context) {
        n.g(context, "context");
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                Object systemService = context.getSystemService("vibrator_manager");
                n.e(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
                android.os.VibratorManager defaultVibrator = p078f6.d.a(systemService).getDefaultVibrator();
                n.d(defaultVibrator);
                long[] jArr = {0, 60, 90, 60};
                if (i10 >= 26) {
                    defaultVibrator.vibrate(VibrationEffect.createWaveform(jArr, -1));
                } else {
                    defaultVibrator.vibrate(jArr, -1);
                }
            } else {
                Object systemService2 = context.getSystemService("vibrator");
                n.e(systemService2, "null cannot be cast to non-null type android.os.Vibrator");
                Vibrator defaultVibrator2 = (Vibrator) systemService2;
                n.d(defaultVibrator2);
                long[] jArr2 = {0, 60, 90, 60};
                if (i10 >= 26) {
                    defaultVibrator2.vibrate(VibrationEffect.createWaveform(jArr2, -1));
                } else {
                    defaultVibrator2.vibrate(jArr2, -1);
                }
            }
        } catch (Throwable th) {
            Log.w("CallEngine", "confirmTriggerHaptics failed", th);
        }
    }

    public final boolean b(Context context, q qVar) {
        n.g(context, "context");
        n.g(qVar, "params");
        android.content.Context applicationContext = context.getApplicationContext();
        n nVar = n.f43559a;
        n.d(applicationContext);
        nVar.f(applicationContext);
        if (i.f43545a.e(applicationContext)) {
            Log.w("CallEngine", "engine paused by the safety switch — call not displayed");
            return false;
        }
        if (n.c(nVar.k(applicationContext), Boolean.FALSE)) {
            Log.w("CallEngine", "phone account disabled — call not displayed");
            nVar.l(applicationContext, false);
            return false;
        }
        Object systemService = applicationContext.getSystemService("telecom");
        TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
        if (telecomManager == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.telecom.extra.INCOMING_CALL_ADDRESS", Uri.fromParts("tel", qVar.c(), null));
        bundle.putString("com.lalstelf.selfcall.CALL_UUID", UUID.randomUUID().toString());
        bundle.putString("com.lalstelf.selfcall.CALLER_NAME", qVar.b());
        bundle.putString("com.lalstelf.selfcall.RING_MODE", qVar.e());
        bundle.putLong("com.lalstelf.selfcall.RING_TIMEOUT_MS", ((long) qVar.d()) * 1000);
        bundle.putString("com.lalstelf.selfcall.AUDIO_MESSAGE", qVar.a());
        try {
            telecomManager.addNewIncomingCall(nVar.g(applicationContext), bundle);
            Log.d("CallEngine", "incoming call handed to Telecom");
            return true;
        } catch (SecurityException e10) {
            n.f43559a.l(applicationContext, false);
            Log.w("CallEngine", "addNewIncomingCall rejected (phone account disabled?): " + e10);
            return false;
        } catch (Throwable th) {
            Log.e("CallEngine", "addNewIncomingCall failed", th);
            return false;
        }
    }

    public final boolean c(Context context) throws android.json.JSONException {
        n.g(context, "context");
        android.content.Context applicationContext = context.getApplicationContext();
        i iVar = i.f43545a;
        n.d(applicationContext);
        org.json JSONObject jSONObjectG = iVar.g(applicationContext);
        org.json JSONObject jSONObjectOptJSONObject = jSONObjectG != null ? jSONObjectG.optJSONObject("caller") : null;
        if (jSONObjectG != null && jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("name");
            n.f(strOptString, "optString(...)");
            if (!q.i0(strOptString)) {
                if (iVar.e(applicationContext)) {
                    Log.w("CallEngine", "prepared-call trigger ignored — the engine is paused");
                    return false;
                }
                int iOptInt = jSONObjectG.optInt("delaySeconds", 0);
                int iOptInt2 = jSONObjectG.optInt("ringDuration", 0);
                if (iOptInt2 <= 0) {
                    iOptInt2 = 10;
                }
                int i10 = iOptInt2;
                String strOptString2 = jSONObjectG.optString("ringMode", "sound");
                String strOptString3 = jSONObjectG.optString("audioMessage", "");
                if (iOptInt <= 0) {
                    String strOptString4 = jSONObjectOptJSONObject.optString("name");
                    n.f(strOptString4, "optString(...)");
                    String strOptString5 = jSONObjectOptJSONObject.optString("number", "");
                    n.f(strOptString5, "optString(...)");
                    n.d(strOptString2);
                    n.d(strOptString3);
                    return b(applicationContext, new q(strOptString4, strOptString5, strOptString2, i10, strOptString3));
                }
                org.json JSONObject jSONObjectPut = new org.json JSONObject().put("id", UUID.randomUUID().toString()).put("caller", new org.json JSONObject(jSONObjectOptJSONObject.toString())).put("scheduledFor", System.currentTimeMillis() + (((long) iOptInt) * 1000)).put("audioMessage", strOptString3).put("ringDuration", i10).put("ringMode", strOptString2).put("retries", new org.json JSONArray());
                String strOptString6 = jSONObjectG.optString("audioMessageName", "");
                n.d(strOptString6);
                if (strOptString6.length() <= 0) {
                    strOptString6 = null;
                }
                if (strOptString6 != null) {
                    jSONObjectPut.put("audioMessageName", strOptString6);
                }
                h hVar = h.f43543a;
                n.d(jSONObjectPut);
                hVar.i(applicationContext, jSONObjectPut);
                return true;
            }
        }
        Log.w("CallEngine", "prepared-call trigger with no prepared call configured");
        return false;
    }
}