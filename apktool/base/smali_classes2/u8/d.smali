.class public final Lu8/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lu8/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lu8/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lu8/d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lu8/d;->a:Lu8/d;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;)V
    .locals 4

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v1, 0x1f

    .line 9
    .line 10
    if-lt v0, v1, :cond_0

    .line 11
    .line 12
    const-string v1, "vibrator_manager"

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v1, "null cannot be cast to non-null type android.os.VibratorManager"

    .line 19
    .line 20
    invoke-static {p1, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1}, Lf6/d;->a(Ljava/lang/Object;)Landroid/os/VibratorManager;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, Lf6/e;->a(Landroid/os/VibratorManager;)Landroid/os/Vibrator;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    const-string v1, "vibrator"

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-string v1, "null cannot be cast to non-null type android.os.Vibrator"

    .line 41
    .line 42
    invoke-static {p1, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    check-cast p1, Landroid/os/Vibrator;

    .line 46
    .line 47
    :goto_0
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const/4 v1, 0x4

    .line 51
    new-array v1, v1, [J

    .line 52
    .line 53
    fill-array-data v1, :array_0

    .line 54
    .line 55
    .line 56
    const/16 v2, 0x1a

    .line 57
    .line 58
    const/4 v3, -0x1

    .line 59
    if-lt v0, v2, :cond_1

    .line 60
    .line 61
    invoke-static {v1, v3}, Lf6/a;->a([JI)Landroid/os/VibrationEffect;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {p1, v0}, Lf6/b;->a(Landroid/os/Vibrator;Landroid/os/VibrationEffect;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    invoke-virtual {p1, v1, v3}, Landroid/os/Vibrator;->vibrate([JI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :goto_1
    const-string v0, "CallEngine"

    .line 74
    .line 75
    const-string v1, "confirmTriggerHaptics failed"

    .line 76
    .line 77
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :array_0
    .array-data 8
        0x0
        0x3c
        0x5a
        0x3c
    .end array-data
.end method

.method public final b(Landroid/content/Context;Lu8/q;)Z
    .locals 9

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "params"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lu8/n;->a:Lu8/n;

    .line 16
    .line 17
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lu8/n;->f(Landroid/content/Context;)Z

    .line 21
    .line 22
    .line 23
    sget-object v1, Lu8/i;->a:Lu8/i;

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Lu8/i;->e(Landroid/content/Context;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const-string v2, "CallEngine"

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    const-string p1, "engine paused by the safety switch \u2014 call not displayed"

    .line 35
    .line 36
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    return v3

    .line 40
    :cond_0
    invoke-virtual {v0, p1}, Lu8/n;->k(Landroid/content/Context;)Ljava/lang/Boolean;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-static {v1, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    const-string p2, "phone account disabled \u2014 call not displayed"

    .line 53
    .line 54
    invoke-static {v2, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, p1, v3}, Lu8/n;->l(Landroid/content/Context;Z)V

    .line 58
    .line 59
    .line 60
    return v3

    .line 61
    :cond_1
    const-string v1, "telecom"

    .line 62
    .line 63
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    instance-of v4, v1, Landroid/telecom/TelecomManager;

    .line 68
    .line 69
    const/4 v5, 0x0

    .line 70
    if-eqz v4, :cond_2

    .line 71
    .line 72
    check-cast v1, Landroid/telecom/TelecomManager;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    move-object v1, v5

    .line 76
    :goto_0
    if-nez v1, :cond_3

    .line 77
    .line 78
    return v3

    .line 79
    :cond_3
    new-instance v4, Landroid/os/Bundle;

    .line 80
    .line 81
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v6, "tel"

    .line 85
    .line 86
    invoke-virtual {p2}, Lu8/q;->c()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    invoke-static {v6, v7, v5}, Landroid/net/Uri;->fromParts(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    const-string v6, "android.telecom.extra.INCOMING_CALL_ADDRESS"

    .line 95
    .line 96
    invoke-virtual {v4, v6, v5}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 97
    .line 98
    .line 99
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    invoke-virtual {v5}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    const-string v6, "com.lalstef.selfcall.CALL_UUID"

    .line 108
    .line 109
    invoke-virtual {v4, v6, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    const-string v5, "com.lalstef.selfcall.CALLER_NAME"

    .line 113
    .line 114
    invoke-virtual {p2}, Lu8/q;->b()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    invoke-virtual {v4, v5, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    const-string v5, "com.lalstef.selfcall.RING_MODE"

    .line 122
    .line 123
    invoke-virtual {p2}, Lu8/q;->e()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    invoke-virtual {v4, v5, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2}, Lu8/q;->d()I

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    int-to-long v5, v5

    .line 135
    const-wide/16 v7, 0x3e8

    .line 136
    .line 137
    mul-long/2addr v5, v7

    .line 138
    const-string v7, "com.lalstef.selfcall.RING_TIMEOUT_MS"

    .line 139
    .line 140
    invoke-virtual {v4, v7, v5, v6}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 141
    .line 142
    .line 143
    const-string v5, "com.lalstef.selfcall.AUDIO_MESSAGE"

    .line 144
    .line 145
    invoke-virtual {p2}, Lu8/q;->a()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-virtual {v4, v5, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    :try_start_0
    invoke-virtual {v0, p1}, Lu8/n;->g(Landroid/content/Context;)Landroid/telecom/PhoneAccountHandle;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    invoke-virtual {v1, p2, v4}, Landroid/telecom/TelecomManager;->addNewIncomingCall(Landroid/telecom/PhoneAccountHandle;Landroid/os/Bundle;)V

    .line 157
    .line 158
    .line 159
    const-string p2, "incoming call handed to Telecom"

    .line 160
    .line 161
    invoke-static {v2, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 162
    .line 163
    .line 164
    const/4 p1, 0x1

    .line 165
    return p1

    .line 166
    :catchall_0
    move-exception p1

    .line 167
    goto :goto_1

    .line 168
    :catch_0
    move-exception p2

    .line 169
    goto :goto_2

    .line 170
    :goto_1
    const-string p2, "addNewIncomingCall failed"

    .line 171
    .line 172
    invoke-static {v2, p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 173
    .line 174
    .line 175
    goto :goto_3

    .line 176
    :goto_2
    sget-object v0, Lu8/n;->a:Lu8/n;

    .line 177
    .line 178
    invoke-virtual {v0, p1, v3}, Lu8/n;->l(Landroid/content/Context;Z)V

    .line 179
    .line 180
    .line 181
    new-instance p1, Ljava/lang/StringBuilder;

    .line 182
    .line 183
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 184
    .line 185
    .line 186
    const-string v0, "addNewIncomingCall rejected (phone account disabled?): "

    .line 187
    .line 188
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    invoke-static {v2, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 199
    .line 200
    .line 201
    :goto_3
    return v3
.end method

.method public final c(Landroid/content/Context;)Z
    .locals 18

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {v1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lu8/i;->a:Lu8/i;

    .line 13
    .line 14
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lu8/i;->g(Landroid/content/Context;)Lorg/json/JSONObject;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const-string v4, "caller"

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v5, 0x0

    .line 31
    :goto_0
    const-string v6, "CallEngine"

    .line 32
    .line 33
    const/4 v7, 0x0

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    const-string v8, "name"

    .line 39
    .line 40
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    const-string v10, "optString(...)"

    .line 45
    .line 46
    invoke-static {v9, v10}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-static {v9}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    if-eqz v9, :cond_2

    .line 54
    .line 55
    :cond_1
    move-object/from16 v8, p0

    .line 56
    .line 57
    goto/16 :goto_4

    .line 58
    .line 59
    :cond_2
    invoke-virtual {v1, v0}, Lu8/i;->e(Landroid/content/Context;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    const-string v0, "prepared-call trigger ignored \u2014 the engine is paused"

    .line 66
    .line 67
    invoke-static {v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    return v7

    .line 71
    :cond_3
    const-string v1, "delaySeconds"

    .line 72
    .line 73
    invoke-virtual {v2, v1, v7}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    const-string v6, "ringDuration"

    .line 78
    .line 79
    invoke-virtual {v2, v6, v7}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    if-lez v7, :cond_4

    .line 84
    .line 85
    :goto_1
    move v15, v7

    .line 86
    goto :goto_2

    .line 87
    :cond_4
    const/16 v7, 0xa

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :goto_2
    const-string v7, "sound"

    .line 91
    .line 92
    const-string v9, "ringMode"

    .line 93
    .line 94
    invoke-virtual {v2, v9, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v14

    .line 98
    const-string v7, "audioMessage"

    .line 99
    .line 100
    const-string v11, ""

    .line 101
    .line 102
    invoke-virtual {v2, v7, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v16

    .line 106
    if-gtz v1, :cond_5

    .line 107
    .line 108
    new-instance v1, Lu8/q;

    .line 109
    .line 110
    invoke-virtual {v5, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v12

    .line 114
    invoke-static {v12, v10}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    const-string v2, "number"

    .line 118
    .line 119
    invoke-virtual {v5, v2, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v13

    .line 123
    invoke-static {v13, v10}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-static {v14}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-static/range {v16 .. v16}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    move-object v11, v1

    .line 133
    invoke-direct/range {v11 .. v16}, Lu8/q;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 134
    .line 135
    .line 136
    move-object/from16 v8, p0

    .line 137
    .line 138
    invoke-virtual {v8, v0, v11}, Lu8/d;->b(Landroid/content/Context;Lu8/q;)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    return v0

    .line 143
    :cond_5
    move-object/from16 v8, p0

    .line 144
    .line 145
    move-object/from16 v10, v16

    .line 146
    .line 147
    new-instance v12, Lorg/json/JSONObject;

    .line 148
    .line 149
    invoke-direct {v12}, Lorg/json/JSONObject;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 153
    .line 154
    .line 155
    move-result-object v13

    .line 156
    invoke-virtual {v13}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v13

    .line 160
    const-string v3, "id"

    .line 161
    .line 162
    invoke-virtual {v12, v3, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    new-instance v12, Lorg/json/JSONObject;

    .line 167
    .line 168
    invoke-virtual {v5}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    invoke-direct {v12, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3, v4, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 180
    .line 181
    .line 182
    move-result-wide v4

    .line 183
    int-to-long v12, v1

    .line 184
    const-wide/16 v16, 0x3e8

    .line 185
    .line 186
    mul-long v12, v12, v16

    .line 187
    .line 188
    add-long/2addr v4, v12

    .line 189
    const-string v1, "scheduledFor"

    .line 190
    .line 191
    invoke-virtual {v3, v1, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-virtual {v1, v7, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v1, v6, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-virtual {v1, v9, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    new-instance v3, Lorg/json/JSONArray;

    .line 208
    .line 209
    invoke-direct {v3}, Lorg/json/JSONArray;-><init>()V

    .line 210
    .line 211
    .line 212
    const-string v4, "retries"

    .line 213
    .line 214
    invoke-virtual {v1, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    const-string v3, "audioMessageName"

    .line 219
    .line 220
    invoke-virtual {v2, v3, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 228
    .line 229
    .line 230
    move-result v4

    .line 231
    if-lez v4, :cond_6

    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_6
    const/4 v2, 0x0

    .line 235
    :goto_3
    if-eqz v2, :cond_7

    .line 236
    .line 237
    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 238
    .line 239
    .line 240
    :cond_7
    sget-object v2, Lu8/h;->a:Lu8/h;

    .line 241
    .line 242
    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v2, v0, v1}, Lu8/h;->i(Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 246
    .line 247
    .line 248
    const/4 v0, 0x1

    .line 249
    return v0

    .line 250
    :goto_4
    const-string v0, "prepared-call trigger with no prepared call configured"

    .line 251
    .line 252
    invoke-static {v6, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 253
    .line 254
    .line 255
    return v7
.end method
