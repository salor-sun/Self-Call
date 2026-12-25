.class final Lcom/android/billingclient/api/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field private final a:Lx3/i;

.field private final b:Lcom/google/android/gms/internal/play_billing/D;

.field private final c:Lcom/google/android/gms/internal/play_billing/D;

.field private final d:I

.field final synthetic e:Lcom/android/billingclient/api/b;


# direct methods
.method synthetic constructor <init>(Lcom/android/billingclient/api/b;Lx3/i;ILx3/H;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Lcom/android/billingclient/api/b;->P0(Lcom/android/billingclient/api/b;)Lcom/google/android/gms/internal/play_billing/G;

    .line 10
    .line 11
    .line 12
    move-result-object p4

    .line 13
    invoke-static {p4}, Lcom/google/android/gms/internal/play_billing/D;->c(Lcom/google/android/gms/internal/play_billing/G;)Lcom/google/android/gms/internal/play_billing/D;

    .line 14
    .line 15
    .line 16
    move-result-object p4

    .line 17
    iput-object p4, p0, Lcom/android/billingclient/api/I;->b:Lcom/google/android/gms/internal/play_billing/D;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/android/billingclient/api/b;->P0(Lcom/android/billingclient/api/b;)Lcom/google/android/gms/internal/play_billing/G;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1}, Lcom/google/android/gms/internal/play_billing/D;->c(Lcom/google/android/gms/internal/play_billing/G;)Lcom/google/android/gms/internal/play_billing/D;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/android/billingclient/api/I;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 28
    .line 29
    iput-object p2, p0, Lcom/android/billingclient/api/I;->a:Lx3/i;

    .line 30
    .line 31
    iput p3, p0, Lcom/android/billingclient/api/I;->d:I

    .line 32
    .line 33
    return-void
.end method

.method public static synthetic a(Lcom/android/billingclient/api/I;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/android/billingclient/api/b;->n(Lcom/android/billingclient/api/b;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    monitor-enter v2

    .line 10
    :try_start_0
    invoke-static {v0}, Lcom/android/billingclient/api/b;->w(Lcom/android/billingclient/api/b;)I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v4, 0x3

    .line 16
    if-ne v3, v4, :cond_0

    .line 17
    .line 18
    monitor-exit v2

    .line 19
    :goto_0
    move-object/from16 v16, v7

    .line 20
    .line 21
    goto/16 :goto_17

    .line 22
    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto/16 :goto_18

    .line 25
    .line 26
    :cond_0
    invoke-static {v0}, Lcom/android/billingclient/api/b;->w(Lcom/android/billingclient/api/b;)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x1

    .line 32
    if-ne v3, v6, :cond_1

    .line 33
    .line 34
    move v8, v6

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v8, v5

    .line 37
    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_2

    .line 43
    .line 44
    new-instance v2, Landroid/os/Bundle;

    .line 45
    .line 46
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v3, "accountName"

    .line 50
    .line 51
    invoke-virtual {v2, v3, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-static {v0}, Lcom/android/billingclient/api/b;->o(Lcom/android/billingclient/api/b;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-static {v0}, Lcom/android/billingclient/api/b;->p(Lcom/android/billingclient/api/b;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v9

    .line 62
    invoke-static {v0}, Lcom/android/billingclient/api/b;->R0(Lcom/android/billingclient/api/b;)Ljava/lang/Long;

    .line 63
    .line 64
    .line 65
    move-result-object v10

    .line 66
    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    .line 67
    .line 68
    .line 69
    move-result-wide v10

    .line 70
    invoke-static {v2, v3, v9, v10, v11}, Lcom/google/android/gms/internal/play_billing/Q;->c(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_2
    move-object v2, v7

    .line 75
    :goto_2
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->r:Lcom/google/android/gms/internal/play_billing/B3;

    .line 76
    .line 77
    invoke-static {v0}, Lcom/android/billingclient/api/b;->n(Lcom/android/billingclient/api/b;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v9

    .line 81
    monitor-enter v9

    .line 82
    :try_start_1
    invoke-static {v0}, Lcom/android/billingclient/api/b;->O0(Lcom/android/billingclient/api/b;)Lcom/google/android/gms/internal/play_billing/j;

    .line 83
    .line 84
    .line 85
    move-result-object v10

    .line 86
    monitor-exit v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 87
    if-nez v10, :cond_3

    .line 88
    .line 89
    iget-object v0, v1, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 90
    .line 91
    invoke-static {v0, v5}, Lcom/android/billingclient/api/b;->X(Lcom/android/billingclient/api/b;I)V

    .line 92
    .line 93
    .line 94
    iget v2, v1, Lcom/android/billingclient/api/I;->d:I

    .line 95
    .line 96
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->t1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 97
    .line 98
    sget-object v4, Lcom/android/billingclient/api/a0;->j:Lcom/android/billingclient/api/e;

    .line 99
    .line 100
    invoke-static {v0, v3, v4, v2}, Lcom/android/billingclient/api/b;->V(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/B3;Lcom/android/billingclient/api/e;I)V

    .line 101
    .line 102
    .line 103
    invoke-direct {v1, v4}, Lcom/android/billingclient/api/I;->k(Lcom/android/billingclient/api/e;)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_3
    iget-object v0, v1, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 108
    .line 109
    invoke-static {v0}, Lcom/android/billingclient/api/b;->B0(Lcom/android/billingclient/api/b;)Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    :try_start_2
    const-string v9, "inapp"

    .line 118
    .line 119
    const/16 v11, 0x19

    .line 120
    .line 121
    invoke-interface {v10, v11, v0, v9}, Lcom/google/android/gms/internal/play_billing/j;->j0(ILjava/lang/String;Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    move-result v9
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_a

    .line 125
    if-nez v9, :cond_8

    .line 126
    .line 127
    move-object v2, v1

    .line 128
    iget-object v1, v2, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 129
    .line 130
    invoke-static {v1}, Lcom/android/billingclient/api/b;->B0(Lcom/android/billingclient/api/b;)Landroid/content/Context;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-static {v0}, Lcom/android/billingclient/api/w0;->b(Landroid/content/Context;)J

    .line 135
    .line 136
    .line 137
    move-result-wide v12

    .line 138
    invoke-static {v1}, Lcom/android/billingclient/api/b;->B0(Lcom/android/billingclient/api/b;)Landroid/content/Context;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-static {v0}, Lcom/android/billingclient/api/w0;->c(Landroid/content/Context;)J

    .line 143
    .line 144
    .line 145
    move-result-wide v3

    .line 146
    invoke-static {v1}, Lcom/android/billingclient/api/b;->B0(Lcom/android/billingclient/api/b;)Landroid/content/Context;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-static {v0}, Lcom/android/billingclient/api/w0;->a(Landroid/content/Context;)D

    .line 151
    .line 152
    .line 153
    move-result-wide v14

    .line 154
    invoke-static {v1}, Lcom/android/billingclient/api/b;->B0(Lcom/android/billingclient/api/b;)Landroid/content/Context;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    move-object/from16 v16, v7

    .line 159
    .line 160
    move/from16 v17, v8

    .line 161
    .line 162
    invoke-static {v0}, Lcom/android/billingclient/api/w0;->d(Landroid/content/Context;)J

    .line 163
    .line 164
    .line 165
    move-result-wide v7

    .line 166
    move-wide/from16 v18, v12

    .line 167
    .line 168
    move-object/from16 v0, v16

    .line 169
    .line 170
    :goto_3
    int-to-long v11, v5

    .line 171
    cmp-long v11, v11, v18

    .line 172
    .line 173
    if-gtz v11, :cond_7

    .line 174
    .line 175
    move-wide v12, v3

    .line 176
    :try_start_3
    invoke-static/range {v17 .. v17}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    new-instance v0, Landroid/os/Bundle;

    .line 181
    .line 182
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 183
    .line 184
    .line 185
    const-string v4, "callingPackage"

    .line 186
    .line 187
    invoke-static {v1}, Lcom/android/billingclient/api/b;->B0(Lcom/android/billingclient/api/b;)Landroid/content/Context;

    .line 188
    .line 189
    .line 190
    move-result-object v20

    .line 191
    invoke-virtual/range {v20 .. v20}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v9

    .line 195
    invoke-virtual {v0, v4, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-static {v1}, Lcom/android/billingclient/api/b;->o(Lcom/android/billingclient/api/b;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    invoke-static {v1}, Lcom/android/billingclient/api/b;->p(Lcom/android/billingclient/api/b;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v9

    .line 206
    invoke-static {v1}, Lcom/android/billingclient/api/b;->R0(Lcom/android/billingclient/api/b;)Ljava/lang/Long;

    .line 207
    .line 208
    .line 209
    move-result-object v20
    :try_end_3
    .catch Ljava/lang/SecurityException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_7

    .line 210
    move-wide/from16 v21, v7

    .line 211
    .line 212
    :try_start_4
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Long;->longValue()J

    .line 213
    .line 214
    .line 215
    move-result-wide v6

    .line 216
    invoke-static {v0, v4, v9, v6, v7}, Lcom/google/android/gms/internal/play_billing/Q;->c(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;J)Landroid/os/Bundle;

    .line 217
    .line 218
    .line 219
    invoke-static {v1}, Lcom/android/billingclient/api/b;->N0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/h;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    if-eqz v4, :cond_4

    .line 224
    .line 225
    invoke-static {v1}, Lcom/android/billingclient/api/b;->N0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/h;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    invoke-virtual {v4}, Lcom/android/billingclient/api/h;->a()Z

    .line 230
    .line 231
    .line 232
    move-result v4

    .line 233
    if-eqz v4, :cond_4

    .line 234
    .line 235
    const-string v4, "enablePendingPurchases"

    .line 236
    .line 237
    const/4 v6, 0x1

    .line 238
    invoke-virtual {v0, v4, v6}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 239
    .line 240
    .line 241
    goto :goto_6

    .line 242
    :catch_0
    move-exception v0

    .line 243
    move v4, v5

    .line 244
    const/4 v6, 0x1

    .line 245
    :goto_4
    const/16 v9, 0x19

    .line 246
    .line 247
    goto :goto_9

    .line 248
    :catch_1
    move-exception v0

    .line 249
    move v4, v5

    .line 250
    :goto_5
    move/from16 v7, v17

    .line 251
    .line 252
    goto/16 :goto_b

    .line 253
    .line 254
    :cond_4
    :goto_6
    invoke-static {v1}, Lcom/android/billingclient/api/b;->N0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/h;

    .line 255
    .line 256
    .line 257
    move-result-object v4
    :try_end_4
    .catch Ljava/lang/SecurityException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 258
    if-eqz v4, :cond_5

    .line 259
    .line 260
    :try_start_5
    invoke-static {v1}, Lcom/android/billingclient/api/b;->N0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/h;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    invoke-virtual {v4}, Lcom/android/billingclient/api/h;->b()Z

    .line 265
    .line 266
    .line 267
    move-result v4

    .line 268
    if-eqz v4, :cond_5

    .line 269
    .line 270
    const-string v4, "enablePendingPurchaseForSubscriptions"
    :try_end_5
    .catch Ljava/lang/SecurityException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    .line 271
    .line 272
    const/4 v6, 0x1

    .line 273
    :try_start_6
    invoke-virtual {v0, v4, v6}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 274
    .line 275
    .line 276
    goto :goto_8

    .line 277
    :catch_2
    move-exception v0

    .line 278
    :goto_7
    move v4, v5

    .line 279
    goto :goto_4

    .line 280
    :catch_3
    move-exception v0

    .line 281
    const/4 v6, 0x1

    .line 282
    goto :goto_7

    .line 283
    :cond_5
    const/4 v6, 0x1

    .line 284
    :goto_8
    invoke-static {v1}, Lcom/android/billingclient/api/b;->B0(Lcom/android/billingclient/api/b;)Landroid/content/Context;

    .line 285
    .line 286
    .line 287
    move-result-object v4

    .line 288
    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v7

    .line 292
    move-object v4, v0

    .line 293
    new-instance v0, Lcom/android/billingclient/api/K;
    :try_end_6
    .catch Ljava/lang/SecurityException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    .line 294
    .line 295
    move-object v8, v4

    .line 296
    move v4, v5

    .line 297
    const/4 v5, 0x0

    .line 298
    :try_start_7
    invoke-direct/range {v0 .. v5}, Lcom/android/billingclient/api/K;-><init>(Lcom/android/billingclient/api/b;Lcom/android/billingclient/api/I;Ljava/lang/Boolean;ILx3/H;)V
    :try_end_7
    .catch Ljava/lang/SecurityException; {:try_start_7 .. :try_end_7} :catch_5
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_6

    .line 299
    .line 300
    .line 301
    const/16 v9, 0x19

    .line 302
    .line 303
    :try_start_8
    invoke-interface {v10, v9, v7, v8, v0}, Lcom/google/android/gms/internal/play_billing/j;->T1(ILjava/lang/String;Landroid/os/Bundle;Lcom/google/android/gms/internal/play_billing/g;)V
    :try_end_8
    .catch Ljava/lang/SecurityException; {:try_start_8 .. :try_end_8} :catch_5
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_4

    .line 304
    .line 305
    .line 306
    goto/16 :goto_17

    .line 307
    .line 308
    :catch_4
    move-exception v0

    .line 309
    goto :goto_9

    .line 310
    :catch_5
    move-exception v0

    .line 311
    goto :goto_5

    .line 312
    :catch_6
    move-exception v0

    .line 313
    goto :goto_4

    .line 314
    :catch_7
    move-exception v0

    .line 315
    move v4, v5

    .line 316
    move-wide/from16 v21, v7

    .line 317
    .line 318
    goto :goto_4

    .line 319
    :goto_9
    if-eqz v11, :cond_6

    .line 320
    .line 321
    new-instance v3, Ljava/lang/StringBuilder;

    .line 322
    .line 323
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 324
    .line 325
    .line 326
    const-string v5, "Transient error during initialize(), retrying in "

    .line 327
    .line 328
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v3, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    const-string v5, "ms"

    .line 335
    .line 336
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    const-string v5, "BillingClient"

    .line 344
    .line 345
    invoke-static {v5, v3, v0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 346
    .line 347
    .line 348
    :try_start_9
    invoke-static {v12, v13}, Ljava/lang/Thread;->sleep(J)V
    :try_end_9
    .catch Ljava/lang/InterruptedException; {:try_start_9 .. :try_end_9} :catch_8

    .line 349
    .line 350
    .line 351
    long-to-double v7, v12

    .line 352
    mul-double/2addr v7, v14

    .line 353
    move-object v13, v10

    .line 354
    move-wide/from16 v11, v21

    .line 355
    .line 356
    long-to-double v9, v11

    .line 357
    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->min(DD)D

    .line 358
    .line 359
    .line 360
    move-result-wide v7

    .line 361
    double-to-long v7, v7

    .line 362
    add-int/lit8 v5, v4, 0x1

    .line 363
    .line 364
    move-wide v3, v7

    .line 365
    move-wide v7, v11

    .line 366
    move-object v10, v13

    .line 367
    goto/16 :goto_3

    .line 368
    .line 369
    :catch_8
    move-exception v0

    .line 370
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    .line 375
    .line 376
    .line 377
    move/from16 v7, v17

    .line 378
    .line 379
    invoke-direct {v2, v0, v7, v4}, Lcom/android/billingclient/api/I;->l(Ljava/lang/Exception;ZI)V

    .line 380
    .line 381
    .line 382
    goto/16 :goto_17

    .line 383
    .line 384
    :cond_6
    :goto_a
    move/from16 v7, v17

    .line 385
    .line 386
    goto :goto_c

    .line 387
    :goto_b
    invoke-direct {v2, v0, v7, v4}, Lcom/android/billingclient/api/I;->l(Ljava/lang/Exception;ZI)V

    .line 388
    .line 389
    .line 390
    goto/16 :goto_17

    .line 391
    .line 392
    :cond_7
    move v4, v5

    .line 393
    goto :goto_a

    .line 394
    :goto_c
    invoke-direct {v2, v0, v7, v4}, Lcom/android/billingclient/api/I;->l(Ljava/lang/Exception;ZI)V

    .line 395
    .line 396
    .line 397
    goto/16 :goto_17

    .line 398
    .line 399
    :cond_8
    move-object v13, v2

    .line 400
    move-object v2, v1

    .line 401
    move-object v1, v13

    .line 402
    move-object/from16 v16, v7

    .line 403
    .line 404
    move v7, v8

    .line 405
    move-object v13, v10

    .line 406
    const/16 v8, 0x1d

    .line 407
    .line 408
    move v10, v4

    .line 409
    move v9, v8

    .line 410
    :goto_d
    if-lt v9, v4, :cond_b

    .line 411
    .line 412
    :try_start_a
    const-string v10, "BillingClient"

    .line 413
    .line 414
    const-string v11, "trying subs apiVersion: "

    .line 415
    .line 416
    invoke-static {v9, v11}, Lcom/android/billingclient/api/n;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v11

    .line 420
    invoke-static {v10, v11}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    if-nez v1, :cond_9

    .line 424
    .line 425
    const-string v10, "subs"

    .line 426
    .line 427
    invoke-interface {v13, v9, v0, v10}, Lcom/google/android/gms/internal/play_billing/j;->j0(ILjava/lang/String;Ljava/lang/String;)I

    .line 428
    .line 429
    .line 430
    move-result v10

    .line 431
    goto :goto_e

    .line 432
    :catch_9
    move-exception v0

    .line 433
    move v5, v7

    .line 434
    goto/16 :goto_16

    .line 435
    .line 436
    :cond_9
    const-string v10, "subs"

    .line 437
    .line 438
    invoke-interface {v13, v9, v0, v10, v1}, Lcom/google/android/gms/internal/play_billing/j;->c2(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)I

    .line 439
    .line 440
    .line 441
    move-result v10

    .line 442
    :goto_e
    if-nez v10, :cond_a

    .line 443
    .line 444
    const-string v11, "BillingClient"

    .line 445
    .line 446
    const-string v12, "highestLevelSupportedForSubs: "

    .line 447
    .line 448
    invoke-static {v9, v12}, Lcom/android/billingclient/api/n;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v12

    .line 452
    invoke-static {v11, v12}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    goto :goto_f

    .line 456
    :cond_a
    add-int/lit8 v9, v9, -0x1

    .line 457
    .line 458
    goto :goto_d

    .line 459
    :cond_b
    move v9, v5

    .line 460
    :goto_f
    iget-object v11, v2, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 461
    .line 462
    const/4 v12, 0x5

    .line 463
    if-lt v9, v12, :cond_c

    .line 464
    .line 465
    move v12, v6

    .line 466
    goto :goto_10

    .line 467
    :cond_c
    move v12, v5

    .line 468
    :goto_10
    invoke-static {v11, v12}, Lcom/android/billingclient/api/b;->Q(Lcom/android/billingclient/api/b;Z)V

    .line 469
    .line 470
    .line 471
    if-lt v9, v4, :cond_d

    .line 472
    .line 473
    goto :goto_11

    .line 474
    :cond_d
    move v6, v5

    .line 475
    :goto_11
    invoke-static {v11, v6}, Lcom/android/billingclient/api/b;->R(Lcom/android/billingclient/api/b;Z)V

    .line 476
    .line 477
    .line 478
    if-ge v9, v4, :cond_e

    .line 479
    .line 480
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->z:Lcom/google/android/gms/internal/play_billing/B3;

    .line 481
    .line 482
    const-string v6, "BillingClient"

    .line 483
    .line 484
    const-string v9, "In-app billing API does not support subscription on this device."

    .line 485
    .line 486
    invoke-static {v6, v9}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    :cond_e
    :goto_12
    if-lt v8, v4, :cond_11

    .line 490
    .line 491
    const-string v6, "BillingClient"

    .line 492
    .line 493
    const-string v9, "trying inapp apiVersion: "

    .line 494
    .line 495
    invoke-static {v8, v9}, Lcom/android/billingclient/api/n;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v9

    .line 499
    invoke-static {v6, v9}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    if-nez v1, :cond_f

    .line 503
    .line 504
    const-string v6, "inapp"

    .line 505
    .line 506
    invoke-interface {v13, v8, v0, v6}, Lcom/google/android/gms/internal/play_billing/j;->j0(ILjava/lang/String;Ljava/lang/String;)I

    .line 507
    .line 508
    .line 509
    move-result v6

    .line 510
    :goto_13
    move v10, v6

    .line 511
    goto :goto_14

    .line 512
    :cond_f
    const-string v6, "inapp"

    .line 513
    .line 514
    invoke-interface {v13, v8, v0, v6, v1}, Lcom/google/android/gms/internal/play_billing/j;->c2(ILjava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)I

    .line 515
    .line 516
    .line 517
    move-result v6

    .line 518
    goto :goto_13

    .line 519
    :goto_14
    if-nez v10, :cond_10

    .line 520
    .line 521
    invoke-static {v11, v8}, Lcom/android/billingclient/api/b;->O(Lcom/android/billingclient/api/b;I)V

    .line 522
    .line 523
    .line 524
    const-string v0, "BillingClient"

    .line 525
    .line 526
    invoke-static {v11}, Lcom/android/billingclient/api/b;->d0(Lcom/android/billingclient/api/b;)I

    .line 527
    .line 528
    .line 529
    move-result v1

    .line 530
    new-instance v6, Ljava/lang/StringBuilder;

    .line 531
    .line 532
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 533
    .line 534
    .line 535
    const-string v8, "mHighestLevelSupportedForInApp: "

    .line 536
    .line 537
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 538
    .line 539
    .line 540
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 541
    .line 542
    .line 543
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v1

    .line 547
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    goto :goto_15

    .line 551
    :cond_10
    add-int/lit8 v8, v8, -0x1

    .line 552
    .line 553
    goto :goto_12

    .line 554
    :cond_11
    :goto_15
    invoke-static {v11}, Lcom/android/billingclient/api/b;->d0(Lcom/android/billingclient/api/b;)I

    .line 555
    .line 556
    .line 557
    move-result v0

    .line 558
    invoke-static {v11, v0}, Lcom/android/billingclient/api/b;->W(Lcom/android/billingclient/api/b;I)V

    .line 559
    .line 560
    .line 561
    invoke-static {v11}, Lcom/android/billingclient/api/b;->d0(Lcom/android/billingclient/api/b;)I

    .line 562
    .line 563
    .line 564
    move-result v0

    .line 565
    if-ge v0, v4, :cond_12

    .line 566
    .line 567
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->a0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 568
    .line 569
    const-string v0, "BillingClient"

    .line 570
    .line 571
    const-string v1, "In-app billing API version 3 is not supported on this device."

    .line 572
    .line 573
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 574
    .line 575
    .line 576
    :cond_12
    invoke-static {v11, v10}, Lcom/android/billingclient/api/b;->Y(Lcom/android/billingclient/api/b;I)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_9

    .line 577
    .line 578
    .line 579
    if-nez v10, :cond_13

    .line 580
    .line 581
    invoke-direct {v2, v7, v5}, Lcom/android/billingclient/api/I;->j(ZI)V

    .line 582
    .line 583
    .line 584
    sget-object v0, Lcom/android/billingclient/api/a0;->i:Lcom/android/billingclient/api/e;

    .line 585
    .line 586
    invoke-direct {v2, v0}, Lcom/android/billingclient/api/I;->k(Lcom/android/billingclient/api/e;)V

    .line 587
    .line 588
    .line 589
    goto :goto_17

    .line 590
    :cond_13
    sget-object v2, Lcom/android/billingclient/api/a0;->b:Lcom/android/billingclient/api/e;

    .line 591
    .line 592
    const/4 v4, 0x0

    .line 593
    const/4 v6, 0x0

    .line 594
    move-object/from16 v1, p0

    .line 595
    .line 596
    move v5, v7

    .line 597
    invoke-direct/range {v1 .. v6}, Lcom/android/billingclient/api/I;->i(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;ZI)V

    .line 598
    .line 599
    .line 600
    move-object v0, v2

    .line 601
    move-object v2, v1

    .line 602
    invoke-direct {v2, v0}, Lcom/android/billingclient/api/I;->k(Lcom/android/billingclient/api/e;)V

    .line 603
    .line 604
    .line 605
    goto :goto_17

    .line 606
    :goto_16
    invoke-direct {v2, v0, v5}, Lcom/android/billingclient/api/I;->m(Ljava/lang/Exception;Z)V

    .line 607
    .line 608
    .line 609
    goto :goto_17

    .line 610
    :catch_a
    move-exception v0

    .line 611
    move-object v2, v1

    .line 612
    move-object/from16 v16, v7

    .line 613
    .line 614
    move v5, v8

    .line 615
    invoke-direct {v2, v0, v5}, Lcom/android/billingclient/api/I;->m(Ljava/lang/Exception;Z)V

    .line 616
    .line 617
    .line 618
    :goto_17
    return-object v16

    .line 619
    :catchall_1
    move-exception v0

    .line 620
    :try_start_b
    monitor-exit v9
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 621
    throw v0

    .line 622
    :goto_18
    :try_start_c
    monitor-exit v2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 623
    throw v0
.end method

.method public static synthetic b(Lcom/android/billingclient/api/I;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/android/billingclient/api/b;->X(Lcom/android/billingclient/api/b;I)V

    .line 5
    .line 6
    .line 7
    sget-object v1, Lcom/google/android/gms/internal/play_billing/B3;->O:Lcom/google/android/gms/internal/play_billing/B3;

    .line 8
    .line 9
    sget-object v2, Lcom/android/billingclient/api/a0;->k:Lcom/android/billingclient/api/e;

    .line 10
    .line 11
    iget v3, p0, Lcom/android/billingclient/api/I;->d:I

    .line 12
    .line 13
    invoke-static {v0, v1, v2, v3}, Lcom/android/billingclient/api/b;->V(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/B3;Lcom/android/billingclient/api/e;I)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, v2}, Lcom/android/billingclient/api/I;->k(Lcom/android/billingclient/api/e;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method static bridge synthetic c(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;ZI)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/android/billingclient/api/I;->i(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;ZI)V

    return-void
.end method

.method static bridge synthetic d(Lcom/android/billingclient/api/I;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/android/billingclient/api/I;->j(ZI)V

    return-void
.end method

.method static bridge synthetic e(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/I;->k(Lcom/android/billingclient/api/e;)V

    return-void
.end method

.method private final h(Z)Ljava/lang/Long;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    :try_start_0
    iget-object p1, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/android/billingclient/api/b;->n(Lcom/android/billingclient/api/b;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    monitor-enter p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    :try_start_1
    iget-object v1, p0, Lcom/android/billingclient/api/I;->b:Lcom/google/android/gms/internal/play_billing/D;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/D;->g()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/D;->f()Lcom/google/android/gms/internal/play_billing/D;

    .line 20
    .line 21
    .line 22
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/D;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    monitor-exit p1

    .line 33
    return-object v1

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    monitor-exit p1

    .line 37
    return-object v0

    .line 38
    :goto_0
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    :try_start_2
    throw v1

    .line 40
    :catchall_1
    move-exception p1

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    iget-object p1, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/android/billingclient/api/b;->n(Lcom/android/billingclient/api/b;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    monitor-enter p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 49
    :try_start_3
    iget-object v1, p0, Lcom/android/billingclient/api/I;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/D;->g()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/D;->f()Lcom/google/android/gms/internal/play_billing/D;

    .line 58
    .line 59
    .line 60
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/D;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 63
    .line 64
    .line 65
    move-result-wide v1

    .line 66
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    monitor-exit p1

    .line 71
    return-object v1

    .line 72
    :catchall_2
    move-exception v1

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    monitor-exit p1

    .line 75
    goto :goto_3

    .line 76
    :goto_1
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 77
    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 78
    :goto_2
    const-string v1, "BillingClient"

    .line 79
    .line 80
    const-string v2, "Exception getting connection establishment duration."

    .line 81
    .line 82
    invoke-static {v1, v2, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    :goto_3
    return-object v0
.end method

.method private final i(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;ZI)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/D3;->D()Lcom/google/android/gms/internal/play_billing/z3;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->c()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/play_billing/z3;->t(I)Lcom/google/android/gms/internal/play_billing/z3;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/play_billing/z3;->o(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/z3;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Lcom/google/android/gms/internal/play_billing/z3;->r(Lcom/google/android/gms/internal/play_billing/B3;)Lcom/google/android/gms/internal/play_billing/z3;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p5}, Lcom/google/android/gms/internal/play_billing/z3;->p(I)Lcom/google/android/gms/internal/play_billing/z3;

    .line 23
    .line 24
    .line 25
    if-eqz p3, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0, p3}, Lcom/google/android/gms/internal/play_billing/z3;->n(Ljava/lang/String;)Lcom/google/android/gms/internal/play_billing/z3;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    goto :goto_2

    .line 33
    :cond_0
    :goto_0
    invoke-direct {p0, p4}, Lcom/android/billingclient/api/I;->h(Z)Ljava/lang/Long;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p4, :cond_3

    .line 38
    .line 39
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/x4;->C()Lcom/google/android/gms/internal/play_billing/v4;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iget p3, p0, Lcom/android/billingclient/api/I;->d:I

    .line 44
    .line 45
    if-lez p3, :cond_1

    .line 46
    .line 47
    const/4 p4, 0x1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/4 p4, 0x0

    .line 50
    :goto_1
    invoke-virtual {p2, p4}, Lcom/google/android/gms/internal/play_billing/v4;->n(Z)Lcom/google/android/gms/internal/play_billing/v4;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/play_billing/v4;->o(I)Lcom/google/android/gms/internal/play_billing/v4;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, p5}, Lcom/google/android/gms/internal/play_billing/v4;->q(I)Lcom/google/android/gms/internal/play_billing/v4;

    .line 57
    .line 58
    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 62
    .line 63
    .line 64
    move-result-wide p3

    .line 65
    invoke-virtual {p2, p3, p4}, Lcom/google/android/gms/internal/play_billing/v4;->p(J)Lcom/google/android/gms/internal/play_billing/v4;

    .line 66
    .line 67
    .line 68
    :cond_2
    iget-object p1, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 69
    .line 70
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u3;->F()Lcom/google/android/gms/internal/play_billing/s3;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    invoke-virtual {p3, v0}, Lcom/google/android/gms/internal/play_billing/s3;->o(Lcom/google/android/gms/internal/play_billing/z3;)Lcom/google/android/gms/internal/play_billing/s3;

    .line 75
    .line 76
    .line 77
    const/4 p4, 0x6

    .line 78
    invoke-virtual {p3, p4}, Lcom/google/android/gms/internal/play_billing/s3;->r(I)Lcom/google/android/gms/internal/play_billing/s3;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p3, p2}, Lcom/google/android/gms/internal/play_billing/s3;->q(Lcom/google/android/gms/internal/play_billing/v4;)Lcom/google/android/gms/internal/play_billing/s3;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p3}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    check-cast p2, Lcom/google/android/gms/internal/play_billing/u3;

    .line 89
    .line 90
    invoke-static {p1, p2}, Lcom/android/billingclient/api/b;->T(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/u3;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_3
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/q4;->C()Lcom/google/android/gms/internal/play_billing/o4;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p2, v0}, Lcom/google/android/gms/internal/play_billing/o4;->n(Lcom/google/android/gms/internal/play_billing/z3;)Lcom/google/android/gms/internal/play_billing/o4;

    .line 99
    .line 100
    .line 101
    if-eqz p1, :cond_4

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 104
    .line 105
    .line 106
    move-result-wide p3

    .line 107
    invoke-virtual {p2, p3, p4}, Lcom/google/android/gms/internal/play_billing/o4;->o(J)Lcom/google/android/gms/internal/play_billing/o4;

    .line 108
    .line 109
    .line 110
    :cond_4
    iget-object p1, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 111
    .line 112
    invoke-static {p1}, Lcom/android/billingclient/api/b;->I0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/Z;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p2}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    check-cast p2, Lcom/google/android/gms/internal/play_billing/q4;

    .line 121
    .line 122
    invoke-interface {p1, p2}, Lcom/android/billingclient/api/Z;->a(Lcom/google/android/gms/internal/play_billing/q4;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :goto_2
    const-string p2, "BillingClient"

    .line 127
    .line 128
    const-string p3, "Unable to log."

    .line 129
    .line 130
    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method private final j(ZI)V
    .locals 4

    .line 1
    :try_start_0
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/I;->h(Z)Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/y3;->D()Lcom/google/android/gms/internal/play_billing/w3;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v2, 0x6

    .line 13
    invoke-virtual {p1, v2}, Lcom/google/android/gms/internal/play_billing/w3;->q(I)Lcom/google/android/gms/internal/play_billing/w3;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/x4;->C()Lcom/google/android/gms/internal/play_billing/v4;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget v3, p0, Lcom/android/billingclient/api/I;->d:I

    .line 21
    .line 22
    if-lez v3, :cond_0

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    :cond_0
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/play_billing/v4;->n(Z)Lcom/google/android/gms/internal/play_billing/v4;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/play_billing/v4;->o(I)Lcom/google/android/gms/internal/play_billing/v4;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, p2}, Lcom/google/android/gms/internal/play_billing/v4;->q(I)Lcom/google/android/gms/internal/play_billing/v4;

    .line 32
    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    invoke-virtual {v2, v0, v1}, Lcom/google/android/gms/internal/play_billing/v4;->p(J)Lcom/google/android/gms/internal/play_billing/v4;

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 47
    .line 48
    invoke-virtual {p1, v2}, Lcom/google/android/gms/internal/play_billing/w3;->p(Lcom/google/android/gms/internal/play_billing/v4;)Lcom/google/android/gms/internal/play_billing/w3;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lcom/google/android/gms/internal/play_billing/y3;

    .line 56
    .line 57
    invoke-static {p2, p1}, Lcom/android/billingclient/api/b;->U(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/y3;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_2
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/q4;->C()Lcom/google/android/gms/internal/play_billing/o4;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/D3;->D()Lcom/google/android/gms/internal/play_billing/z3;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/play_billing/z3;->t(I)Lcom/google/android/gms/internal/play_billing/z3;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, p2}, Lcom/google/android/gms/internal/play_billing/z3;->p(I)Lcom/google/android/gms/internal/play_billing/z3;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v2}, Lcom/google/android/gms/internal/play_billing/o4;->n(Lcom/google/android/gms/internal/play_billing/z3;)Lcom/google/android/gms/internal/play_billing/o4;

    .line 76
    .line 77
    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 81
    .line 82
    .line 83
    move-result-wide v0

    .line 84
    invoke-virtual {p1, v0, v1}, Lcom/google/android/gms/internal/play_billing/o4;->o(J)Lcom/google/android/gms/internal/play_billing/o4;

    .line 85
    .line 86
    .line 87
    :cond_3
    iget-object p2, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 88
    .line 89
    invoke-static {p2}, Lcom/android/billingclient/api/b;->I0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/Z;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {p1}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lcom/google/android/gms/internal/play_billing/q4;

    .line 98
    .line 99
    invoke-interface {p2, p1}, Lcom/android/billingclient/api/Z;->a(Lcom/google/android/gms/internal/play_billing/q4;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :goto_1
    const-string p2, "BillingClient"

    .line 104
    .line 105
    const-string v0, "Unable to log."

    .line 106
    .line 107
    invoke-static {p2, v0, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method private final k(Lcom/android/billingclient/api/e;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/android/billingclient/api/b;->n(Lcom/android/billingclient/api/b;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    invoke-static {v0}, Lcom/android/billingclient/api/b;->w(Lcom/android/billingclient/api/b;)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x3

    .line 13
    if-ne v0, v2, :cond_0

    .line 14
    .line 15
    monitor-exit v1

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    :try_start_1
    iget-object v0, p0, Lcom/android/billingclient/api/I;->a:Lx3/i;

    .line 21
    .line 22
    invoke-interface {v0, p1}, Lx3/i;->a(Lcom/android/billingclient/api/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_1
    move-exception p1

    .line 27
    const-string v0, "BillingClient"

    .line 28
    .line 29
    const-string v1, "Exception while calling onBillingSetupFinished."

    .line 30
    .line 31
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :goto_0
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 36
    throw p1
.end method

.method private final l(Ljava/lang/Exception;ZI)V
    .locals 7

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Exception while invoking initialize AIDL method"

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Landroid/os/DeadObjectException;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->S1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 13
    .line 14
    :goto_0
    move-object v3, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    instance-of v0, p1, Landroid/os/RemoteException;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->U1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    instance-of v0, p1, Ljava/lang/SecurityException;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->T1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->R1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :goto_1
    invoke-static {p1}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    iget-object v0, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-static {v0, v1}, Lcom/android/billingclient/api/b;->X(Lcom/android/billingclient/api/b;I)V

    .line 41
    .line 42
    .line 43
    invoke-static {p1}, Lcom/android/billingclient/api/b;->L0(Ljava/lang/Exception;)Lcom/android/billingclient/api/e;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    move-object v1, p0

    .line 48
    move v5, p2

    .line 49
    move v6, p3

    .line 50
    invoke-direct/range {v1 .. v6}, Lcom/android/billingclient/api/I;->i(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;ZI)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1}, Lcom/android/billingclient/api/b;->L0(Ljava/lang/Exception;)Lcom/android/billingclient/api/e;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/I;->k(Lcom/android/billingclient/api/e;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method private final m(Ljava/lang/Exception;Z)V
    .locals 7

    .line 1
    const-string v0, "BillingClient"

    .line 2
    .line 3
    const-string v1, "Exception while checking if billing is supported; try to reconnect"

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Landroid/os/DeadObjectException;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->d1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 13
    .line 14
    :goto_0
    move-object v3, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    instance-of v0, p1, Landroid/os/RemoteException;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->c1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    instance-of v0, p1, Ljava/lang/SecurityException;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->e1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->g0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :goto_1
    sget-object v0, Lcom/google/android/gms/internal/play_billing/B3;->g0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 34
    .line 35
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    invoke-static {p1}, Lcom/android/billingclient/api/Y;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :goto_2
    move-object v4, v0

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    const/4 v0, 0x0

    .line 48
    goto :goto_2

    .line 49
    :goto_3
    iget-object v0, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-static {v0, v1}, Lcom/android/billingclient/api/b;->X(Lcom/android/billingclient/api/b;I)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1}, Lcom/android/billingclient/api/b;->L0(Ljava/lang/Exception;)Lcom/android/billingclient/api/e;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    const/4 v6, 0x0

    .line 60
    move-object v1, p0

    .line 61
    move v5, p2

    .line 62
    invoke-direct/range {v1 .. v6}, Lcom/android/billingclient/api/I;->i(Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;ZI)V

    .line 63
    .line 64
    .line 65
    invoke-static {p1}, Lcom/android/billingclient/api/b;->L0(Ljava/lang/Exception;)Lcom/android/billingclient/api/e;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-direct {p0, p1}, Lcom/android/billingclient/api/I;->k(Lcom/android/billingclient/api/e;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method


# virtual methods
.method public final f()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/android/billingclient/api/b;->n(Lcom/android/billingclient/api/b;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/android/billingclient/api/I;->b:Lcom/google/android/gms/internal/play_billing/D;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/D;->d()Lcom/google/android/gms/internal/play_billing/D;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/D;->e()Lcom/google/android/gms/internal/play_billing/D;

    .line 14
    .line 15
    .line 16
    monitor-exit v0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v1
.end method

.method final g()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/android/billingclient/api/I;->d:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final onBindingDied(Landroid/content/ComponentName;)V
    .locals 5

    .line 1
    const-string p1, "BillingClient"

    .line 2
    .line 3
    const-string v0, "Billing service died."

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/android/billingclient/api/b;->c0(Lcom/android/billingclient/api/b;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-static {v0}, Lcom/android/billingclient/api/b;->I0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/Z;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u3;->F()Lcom/google/android/gms/internal/play_billing/s3;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/4 v2, 0x6

    .line 26
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/s3;->r(I)Lcom/google/android/gms/internal/play_billing/s3;

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/D3;->D()Lcom/google/android/gms/internal/play_billing/z3;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->w1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/play_billing/z3;->r(Lcom/google/android/gms/internal/play_billing/B3;)Lcom/google/android/gms/internal/play_billing/z3;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/s3;->o(Lcom/google/android/gms/internal/play_billing/z3;)Lcom/google/android/gms/internal/play_billing/s3;

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/x4;->C()Lcom/google/android/gms/internal/play_billing/v4;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iget v3, p0, Lcom/android/billingclient/api/I;->d:I

    .line 46
    .line 47
    if-lez v3, :cond_0

    .line 48
    .line 49
    const/4 v4, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move v4, p1

    .line 52
    :goto_0
    invoke-virtual {v2, v4}, Lcom/google/android/gms/internal/play_billing/v4;->n(Z)Lcom/google/android/gms/internal/play_billing/v4;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/play_billing/v4;->o(I)Lcom/google/android/gms/internal/play_billing/v4;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/s3;->q(Lcom/google/android/gms/internal/play_billing/v4;)Lcom/google/android/gms/internal/play_billing/s3;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Lcom/google/android/gms/internal/play_billing/u3;

    .line 66
    .line 67
    invoke-interface {v0, v1}, Lcom/android/billingclient/api/Z;->m(Lcom/google/android/gms/internal/play_billing/u3;)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :catchall_0
    move-exception v0

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    invoke-static {v0}, Lcom/android/billingclient/api/b;->I0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/Z;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/G3;->D()Lcom/google/android/gms/internal/play_billing/G3;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-interface {v0, v1}, Lcom/android/billingclient/api/Z;->b(Lcom/google/android/gms/internal/play_billing/G3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :goto_1
    const-string v1, "BillingClient"

    .line 86
    .line 87
    const-string v2, "Unable to log."

    .line 88
    .line 89
    invoke-static {v1, v2, v0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    :goto_2
    iget-object v0, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 93
    .line 94
    invoke-static {v0}, Lcom/android/billingclient/api/b;->n(Lcom/android/billingclient/api/b;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    monitor-enter v1

    .line 99
    :try_start_1
    invoke-static {v0}, Lcom/android/billingclient/api/b;->w(Lcom/android/billingclient/api/b;)I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    const/4 v3, 0x3

    .line 104
    if-eq v2, v3, :cond_3

    .line 105
    .line 106
    invoke-static {v0}, Lcom/android/billingclient/api/b;->w(Lcom/android/billingclient/api/b;)I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-nez v2, :cond_2

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_2
    invoke-static {v0, p1}, Lcom/android/billingclient/api/b;->X(Lcom/android/billingclient/api/b;I)V

    .line 114
    .line 115
    .line 116
    invoke-static {v0}, Lcom/android/billingclient/api/b;->Z(Lcom/android/billingclient/api/b;)V

    .line 117
    .line 118
    .line 119
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 120
    :try_start_2
    iget-object p1, p0, Lcom/android/billingclient/api/I;->a:Lx3/i;

    .line 121
    .line 122
    invoke-interface {p1}, Lx3/i;->b()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 123
    .line 124
    .line 125
    goto :goto_4

    .line 126
    :catchall_1
    move-exception p1

    .line 127
    const-string v0, "BillingClient"

    .line 128
    .line 129
    const-string v1, "Exception while calling onBillingServiceDisconnected."

    .line 130
    .line 131
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :catchall_2
    move-exception p1

    .line 136
    goto :goto_5

    .line 137
    :cond_3
    :goto_3
    :try_start_3
    monitor-exit v1

    .line 138
    :goto_4
    return-void

    .line 139
    :goto_5
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 140
    throw p1
.end method

.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 8

    .line 1
    const-string p1, "BillingClient"

    .line 2
    .line 3
    const-string v0, "Billing service connected."

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/Q;->l(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/android/billingclient/api/b;->n(Lcom/android/billingclient/api/b;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    monitor-enter v1

    .line 15
    :try_start_0
    invoke-static {p1}, Lcom/android/billingclient/api/b;->w(Lcom/android/billingclient/api/b;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v2, 0x3

    .line 20
    if-ne v0, v2, :cond_0

    .line 21
    .line 22
    monitor-exit v1

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    move-object p1, v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-static {p2}, Lcom/google/android/gms/internal/play_billing/i;->o2(Landroid/os/IBinder;)Lcom/google/android/gms/internal/play_billing/j;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-static {p1, p2}, Lcom/android/billingclient/api/b;->P(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/j;)V

    .line 32
    .line 33
    .line 34
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    new-instance v2, Lcom/android/billingclient/api/G;

    .line 36
    .line 37
    invoke-direct {v2, p0}, Lcom/android/billingclient/api/G;-><init>(Lcom/android/billingclient/api/I;)V

    .line 38
    .line 39
    .line 40
    new-instance v5, Lcom/android/billingclient/api/H;

    .line 41
    .line 42
    invoke-direct {v5, p0}, Lcom/android/billingclient/api/H;-><init>(Lcom/android/billingclient/api/I;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1}, Lcom/android/billingclient/api/b;->E0(Lcom/android/billingclient/api/b;)Landroid/os/Handler;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    invoke-virtual {p1}, Lcom/android/billingclient/api/b;->q()Ljava/util/concurrent/ExecutorService;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    const-wide/16 v3, 0x7530

    .line 54
    .line 55
    invoke-static/range {v2 .. v7}, Lcom/android/billingclient/api/b;->r(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    if-nez p2, :cond_1

    .line 60
    .line 61
    iget p2, p0, Lcom/android/billingclient/api/I;->d:I

    .line 62
    .line 63
    invoke-static {p1}, Lcom/android/billingclient/api/b;->K0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/e;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sget-object v1, Lcom/google/android/gms/internal/play_billing/B3;->P:Lcom/google/android/gms/internal/play_billing/B3;

    .line 68
    .line 69
    invoke-static {p1, v1, v0, p2}, Lcom/android/billingclient/api/b;->V(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/B3;Lcom/android/billingclient/api/e;I)V

    .line 70
    .line 71
    .line 72
    invoke-direct {p0, v0}, Lcom/android/billingclient/api/I;->k(Lcom/android/billingclient/api/e;)V

    .line 73
    .line 74
    .line 75
    :cond_1
    return-void

    .line 76
    :goto_0
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    throw p1
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 5

    .line 1
    const-string p1, "BillingClient"

    .line 2
    .line 3
    const-string v0, "Billing service disconnected."

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/android/billingclient/api/b;->c0(Lcom/android/billingclient/api/b;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-static {v0}, Lcom/android/billingclient/api/b;->I0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/Z;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u3;->F()Lcom/google/android/gms/internal/play_billing/s3;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/4 v2, 0x6

    .line 26
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/s3;->r(I)Lcom/google/android/gms/internal/play_billing/s3;

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/D3;->D()Lcom/google/android/gms/internal/play_billing/z3;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    sget-object v3, Lcom/google/android/gms/internal/play_billing/B3;->v1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 34
    .line 35
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/play_billing/z3;->r(Lcom/google/android/gms/internal/play_billing/B3;)Lcom/google/android/gms/internal/play_billing/z3;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/s3;->o(Lcom/google/android/gms/internal/play_billing/z3;)Lcom/google/android/gms/internal/play_billing/s3;

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/x4;->C()Lcom/google/android/gms/internal/play_billing/v4;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iget v3, p0, Lcom/android/billingclient/api/I;->d:I

    .line 46
    .line 47
    if-lez v3, :cond_0

    .line 48
    .line 49
    const/4 v4, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move v4, p1

    .line 52
    :goto_0
    invoke-virtual {v2, v4}, Lcom/google/android/gms/internal/play_billing/v4;->n(Z)Lcom/google/android/gms/internal/play_billing/v4;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v3}, Lcom/google/android/gms/internal/play_billing/v4;->o(I)Lcom/google/android/gms/internal/play_billing/v4;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/play_billing/s3;->q(Lcom/google/android/gms/internal/play_billing/v4;)Lcom/google/android/gms/internal/play_billing/s3;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/google/android/gms/internal/play_billing/a2;->j()Lcom/google/android/gms/internal/play_billing/c2;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Lcom/google/android/gms/internal/play_billing/u3;

    .line 66
    .line 67
    invoke-interface {v0, v1}, Lcom/android/billingclient/api/Z;->m(Lcom/google/android/gms/internal/play_billing/u3;)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :catchall_0
    move-exception v0

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    invoke-static {v0}, Lcom/android/billingclient/api/b;->I0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/Z;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-static {}, Lcom/google/android/gms/internal/play_billing/u4;->D()Lcom/google/android/gms/internal/play_billing/u4;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-interface {v0, v1}, Lcom/android/billingclient/api/Z;->d(Lcom/google/android/gms/internal/play_billing/u4;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :goto_1
    const-string v1, "BillingClient"

    .line 86
    .line 87
    const-string v2, "Unable to log."

    .line 88
    .line 89
    invoke-static {v1, v2, v0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    :goto_2
    iget-object v0, p0, Lcom/android/billingclient/api/I;->e:Lcom/android/billingclient/api/b;

    .line 93
    .line 94
    invoke-static {v0}, Lcom/android/billingclient/api/b;->n(Lcom/android/billingclient/api/b;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    monitor-enter v1

    .line 99
    :try_start_1
    invoke-static {}, Lcom/android/billingclient/api/f0;->i()Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    const/4 v3, 0x3

    .line 104
    if-eqz v2, :cond_4

    .line 105
    .line 106
    invoke-static {v0}, Lcom/android/billingclient/api/b;->w(Lcom/android/billingclient/api/b;)I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eq v2, v3, :cond_3

    .line 111
    .line 112
    invoke-static {v0}, Lcom/android/billingclient/api/b;->w(Lcom/android/billingclient/api/b;)I

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-nez v2, :cond_2

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_2
    iget-object v2, p0, Lcom/android/billingclient/api/I;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 120
    .line 121
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/D;->d()Lcom/google/android/gms/internal/play_billing/D;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/D;->e()Lcom/google/android/gms/internal/play_billing/D;

    .line 125
    .line 126
    .line 127
    goto :goto_4

    .line 128
    :catchall_1
    move-exception p1

    .line 129
    goto :goto_6

    .line 130
    :cond_3
    :goto_3
    monitor-exit v1

    .line 131
    goto :goto_5

    .line 132
    :cond_4
    iget-object v2, p0, Lcom/android/billingclient/api/I;->c:Lcom/google/android/gms/internal/play_billing/D;

    .line 133
    .line 134
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/D;->d()Lcom/google/android/gms/internal/play_billing/D;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/D;->e()Lcom/google/android/gms/internal/play_billing/D;

    .line 138
    .line 139
    .line 140
    invoke-static {v0}, Lcom/android/billingclient/api/b;->w(Lcom/android/billingclient/api/b;)I

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-ne v2, v3, :cond_5

    .line 145
    .line 146
    monitor-exit v1

    .line 147
    goto :goto_5

    .line 148
    :cond_5
    :goto_4
    invoke-static {v0, p1}, Lcom/android/billingclient/api/b;->X(Lcom/android/billingclient/api/b;I)V

    .line 149
    .line 150
    .line 151
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 152
    :try_start_2
    iget-object p1, p0, Lcom/android/billingclient/api/I;->a:Lx3/i;

    .line 153
    .line 154
    invoke-interface {p1}, Lx3/i;->b()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 155
    .line 156
    .line 157
    :goto_5
    return-void

    .line 158
    :catchall_2
    move-exception p1

    .line 159
    const-string v0, "BillingClient"

    .line 160
    .line 161
    const-string v1, "Exception while calling onBillingServiceDisconnected."

    .line 162
    .line 163
    invoke-static {v0, v1, p1}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :goto_6
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 168
    throw p1
.end method
