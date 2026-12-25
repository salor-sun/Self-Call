.class final Lcom/android/billingclient/api/K;
.super Lcom/google/android/gms/internal/play_billing/f;
.source "SourceFile"


# instance fields
.field final b:Lcom/android/billingclient/api/I;

.field final c:Ljava/lang/Boolean;

.field final d:I

.field final synthetic e:Lcom/android/billingclient/api/b;


# direct methods
.method synthetic constructor <init>(Lcom/android/billingclient/api/b;Lcom/android/billingclient/api/I;Ljava/lang/Boolean;ILx3/H;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/android/billingclient/api/K;->e:Lcom/android/billingclient/api/b;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/google/android/gms/internal/play_billing/f;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/android/billingclient/api/K;->b:Lcom/android/billingclient/api/I;

    .line 10
    .line 11
    iput-object p3, p0, Lcom/android/billingclient/api/K;->c:Ljava/lang/Boolean;

    .line 12
    .line 13
    iput p4, p0, Lcom/android/billingclient/api/K;->d:I

    .line 14
    .line 15
    return-void
.end method

.method private final o2(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;ZLjava/lang/String;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/android/billingclient/api/K;->e:Lcom/android/billingclient/api/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/android/billingclient/api/b;->X(Lcom/android/billingclient/api/b;I)V

    .line 5
    .line 6
    .line 7
    move-object v2, p5

    .line 8
    move p5, p4

    .line 9
    move-object p4, v2

    .line 10
    invoke-static/range {p1 .. p6}, Lcom/android/billingclient/api/I;->c(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;Ljava/lang/String;ZI)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1, p2}, Lcom/android/billingclient/api/I;->e(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/e;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final B(Landroid/os/Bundle;)V
    .locals 10

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string v0, "BillingClient"

    .line 4
    .line 5
    const-string v2, "Response bundle is null."

    .line 6
    .line 7
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lcom/android/billingclient/api/K;->b:Lcom/android/billingclient/api/I;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/android/billingclient/api/K;->c:Ljava/lang/Boolean;

    .line 13
    .line 14
    iget v7, p0, Lcom/android/billingclient/api/K;->d:I

    .line 15
    .line 16
    sget-object v3, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 17
    .line 18
    sget-object v4, Lcom/google/android/gms/internal/play_billing/B3;->I1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    const/4 v6, 0x0

    .line 25
    move-object v1, p0

    .line 26
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/K;->o2(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;ZLjava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    const-string v0, "RESPONSE_CODE"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    const-string v0, "BillingClient"

    .line 39
    .line 40
    const-string v2, "Response bundle doesn\'t contain a response code"

    .line 41
    .line 42
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lcom/android/billingclient/api/K;->b:Lcom/android/billingclient/api/I;

    .line 46
    .line 47
    iget-object v0, p0, Lcom/android/billingclient/api/K;->c:Ljava/lang/Boolean;

    .line 48
    .line 49
    iget v7, p0, Lcom/android/billingclient/api/K;->d:I

    .line 50
    .line 51
    sget-object v3, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 52
    .line 53
    sget-object v4, Lcom/google/android/gms/internal/play_billing/B3;->P1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    const/4 v6, 0x0

    .line 60
    move-object v1, p0

    .line 61
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/K;->o2(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;ZLjava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    const-string v0, "RESPONSE_CODE"

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    iget-object v0, p0, Lcom/android/billingclient/api/K;->b:Lcom/android/billingclient/api/I;

    .line 74
    .line 75
    const-string v3, "RESPONSE_CODE"

    .line 76
    .line 77
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    const-string v4, "DEBUG_MESSAGE"

    .line 82
    .line 83
    const-string v5, ""

    .line 84
    .line 85
    invoke-virtual {p1, v4, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-static {v3, v4}, Lcom/android/billingclient/api/a0;->a(ILjava/lang/String;)Lcom/android/billingclient/api/e;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    iget-object v4, p0, Lcom/android/billingclient/api/K;->c:Ljava/lang/Boolean;

    .line 94
    .line 95
    const-string v5, "RESPONSE_CODE"

    .line 96
    .line 97
    move-object v6, v4

    .line 98
    sget-object v4, Lcom/google/android/gms/internal/play_billing/B3;->Q1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 99
    .line 100
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    new-instance v5, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v7, "Response code from Phonesky: "

    .line 114
    .line 115
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    iget v7, p0, Lcom/android/billingclient/api/K;->d:I

    .line 126
    .line 127
    move-object v1, p0

    .line 128
    move v5, v6

    .line 129
    move-object v6, v2

    .line 130
    move-object v2, v0

    .line 131
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/K;->o2(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;ZLjava/lang/String;I)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :cond_2
    const-string v0, "BILLING_API_VERSION_KEY"

    .line 136
    .line 137
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_3

    .line 142
    .line 143
    const-string v0, "BillingClient"

    .line 144
    .line 145
    const-string v2, "Billing API version not found in response bundle."

    .line 146
    .line 147
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    iget-object v2, p0, Lcom/android/billingclient/api/K;->b:Lcom/android/billingclient/api/I;

    .line 151
    .line 152
    iget-object v0, p0, Lcom/android/billingclient/api/K;->c:Ljava/lang/Boolean;

    .line 153
    .line 154
    iget v7, p0, Lcom/android/billingclient/api/K;->d:I

    .line 155
    .line 156
    sget-object v3, Lcom/android/billingclient/api/a0;->h:Lcom/android/billingclient/api/e;

    .line 157
    .line 158
    sget-object v4, Lcom/google/android/gms/internal/play_billing/B3;->O1:Lcom/google/android/gms/internal/play_billing/B3;

    .line 159
    .line 160
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    const/4 v6, 0x0

    .line 165
    move-object v1, p0

    .line 166
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/K;->o2(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;ZLjava/lang/String;I)V

    .line 167
    .line 168
    .line 169
    return-void

    .line 170
    :cond_3
    const-string v0, "BILLING_API_VERSION_KEY"

    .line 171
    .line 172
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    iget-object v3, p0, Lcom/android/billingclient/api/K;->e:Lcom/android/billingclient/api/b;

    .line 177
    .line 178
    invoke-static {v3, v0}, Lcom/android/billingclient/api/b;->W(Lcom/android/billingclient/api/b;I)V

    .line 179
    .line 180
    .line 181
    const/4 v4, 0x5

    .line 182
    const/4 v5, 0x1

    .line 183
    const/4 v6, 0x0

    .line 184
    if-lt v0, v4, :cond_4

    .line 185
    .line 186
    move v4, v5

    .line 187
    goto :goto_0

    .line 188
    :cond_4
    move v4, v6

    .line 189
    :goto_0
    invoke-static {v3, v4}, Lcom/android/billingclient/api/b;->Q(Lcom/android/billingclient/api/b;Z)V

    .line 190
    .line 191
    .line 192
    const/4 v4, 0x3

    .line 193
    if-lt v0, v4, :cond_5

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_5
    move v5, v6

    .line 197
    :goto_1
    invoke-static {v3, v5}, Lcom/android/billingclient/api/b;->R(Lcom/android/billingclient/api/b;Z)V

    .line 198
    .line 199
    .line 200
    const-string v0, "EXPERIMENT_VALUES_KEY"

    .line 201
    .line 202
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    if-eqz v3, :cond_6

    .line 207
    .line 208
    :try_start_0
    const-string v0, "DELEGATION_API_ENABLED_KEY"

    .line 209
    .line 210
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    invoke-static {v0}, Lcom/android/billingclient/api/f0;->g(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 215
    .line 216
    .line 217
    goto :goto_2

    .line 218
    :catchall_0
    move-exception v0

    .line 219
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    const-string v7, "Error reading EnableDelegationApi experiment flag: "

    .line 224
    .line 225
    invoke-virtual {v7, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    const-string v7, "BillingClient"

    .line 230
    .line 231
    invoke-static {v7, v5, v0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 232
    .line 233
    .line 234
    :goto_2
    :try_start_1
    const-string v0, "AUTO_SERVICE_RECONNECTION_SYNCHRONOUS_TIMEOUT_MS_KEY"

    .line 235
    .line 236
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 237
    .line 238
    .line 239
    move-result-wide v7

    .line 240
    invoke-static {v7, v8}, Lcom/android/billingclient/api/f0;->f(J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 241
    .line 242
    .line 243
    goto :goto_3

    .line 244
    :catchall_1
    move-exception v0

    .line 245
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    const-string v7, "Error reading AutoServiceReconnectionSynchronousTimeoutMs experiment flag: "

    .line 250
    .line 251
    invoke-virtual {v7, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    const-string v7, "BillingClient"

    .line 256
    .line 257
    invoke-static {v7, v5, v0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 258
    .line 259
    .line 260
    :goto_3
    :try_start_2
    const-string v0, "AUTO_SERVICE_RECONNECTION_ASYNCHRONOUS_TIMEOUT_MS_KEY"

    .line 261
    .line 262
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 263
    .line 264
    .line 265
    move-result-wide v7

    .line 266
    invoke-static {v7, v8}, Lcom/android/billingclient/api/f0;->d(J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 267
    .line 268
    .line 269
    goto :goto_4

    .line 270
    :catchall_2
    move-exception v0

    .line 271
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    const-string v7, "Error reading AutoServiceReconnectionAsynchronousTimeoutMs experiment flag: "

    .line 276
    .line 277
    invoke-virtual {v7, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v5

    .line 281
    const-string v7, "BillingClient"

    .line 282
    .line 283
    invoke-static {v7, v5, v0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 284
    .line 285
    .line 286
    :goto_4
    :try_start_3
    const-string v0, "AUTO_SERVICE_RECONNECTION_MAX_NUM_RETRIES_KEY"

    .line 287
    .line 288
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    invoke-static {v0}, Lcom/android/billingclient/api/f0;->e(I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 293
    .line 294
    .line 295
    goto :goto_5

    .line 296
    :catchall_3
    move-exception v0

    .line 297
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v5

    .line 301
    const-string v7, "Error reading AutoServiceReconnectionMaxNumRetries experiment flag: "

    .line 302
    .line 303
    invoke-virtual {v7, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    const-string v7, "BillingClient"

    .line 308
    .line 309
    invoke-static {v7, v5, v0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 310
    .line 311
    .line 312
    :goto_5
    :try_start_4
    const-string v0, "ENABLE_DEDUPLICATE_SERVICE_DISCONNECTED_CALLBACK"

    .line 313
    .line 314
    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    invoke-static {v0}, Lcom/android/billingclient/api/f0;->h(Z)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 319
    .line 320
    .line 321
    goto :goto_6

    .line 322
    :catchall_4
    move-exception v0

    .line 323
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    const-string v5, "Error reading EnableDeduplicateServiceDisconnectedCallback experiment flag: "

    .line 328
    .line 329
    invoke-virtual {v5, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v3

    .line 333
    const-string v5, "BillingClient"

    .line 334
    .line 335
    invoke-static {v5, v3, v0}, Lcom/google/android/gms/internal/play_billing/Q;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 336
    .line 337
    .line 338
    :cond_6
    :goto_6
    const-string v0, "ENABLED_SUBSCRIPTION_CLIENT_ACTIONS_KEY"

    .line 339
    .line 340
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    if-nez v0, :cond_7

    .line 345
    .line 346
    goto :goto_8

    .line 347
    :cond_7
    new-instance v2, Lcom/google/android/gms/internal/play_billing/W;

    .line 348
    .line 349
    invoke-direct {v2}, Lcom/google/android/gms/internal/play_billing/W;-><init>()V

    .line 350
    .line 351
    .line 352
    invoke-static {}, Lx3/Y;->values()[Lx3/Y;

    .line 353
    .line 354
    .line 355
    move-result-object v3

    .line 356
    array-length v5, v3

    .line 357
    move v7, v6

    .line 358
    :goto_7
    if-ge v7, v5, :cond_9

    .line 359
    .line 360
    aget-object v8, v3, v7

    .line 361
    .line 362
    invoke-virtual {v8}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v9

    .line 366
    invoke-virtual {v0, v9, v6}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 367
    .line 368
    .line 369
    move-result v9

    .line 370
    if-eqz v9, :cond_8

    .line 371
    .line 372
    invoke-virtual {v2, v8}, Lcom/google/android/gms/internal/play_billing/W;->b(Ljava/lang/Object;)Lcom/google/android/gms/internal/play_billing/W;

    .line 373
    .line 374
    .line 375
    :cond_8
    add-int/lit8 v7, v7, 0x1

    .line 376
    .line 377
    goto :goto_7

    .line 378
    :cond_9
    iget-object v0, p0, Lcom/android/billingclient/api/K;->e:Lcom/android/billingclient/api/b;

    .line 379
    .line 380
    invoke-virtual {v2}, Lcom/google/android/gms/internal/play_billing/W;->c()Lcom/google/android/gms/internal/play_billing/X;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    invoke-static {v0, v2}, Lcom/android/billingclient/api/b;->S(Lcom/android/billingclient/api/b;Lcom/google/android/gms/internal/play_billing/X;)V

    .line 385
    .line 386
    .line 387
    invoke-static {v0}, Lcom/android/billingclient/api/b;->F0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/y0;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    if-eqz v2, :cond_a

    .line 392
    .line 393
    invoke-static {v0}, Lcom/android/billingclient/api/b;->F0(Lcom/android/billingclient/api/b;)Lcom/android/billingclient/api/y0;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    invoke-static {v0}, Lcom/android/billingclient/api/b;->Q0(Lcom/android/billingclient/api/b;)Lcom/google/android/gms/internal/play_billing/X;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    invoke-virtual {v2, v0}, Lcom/android/billingclient/api/y0;->i(Lcom/google/android/gms/internal/play_billing/X;)V

    .line 402
    .line 403
    .line 404
    :cond_a
    :goto_8
    iget-object v0, p0, Lcom/android/billingclient/api/K;->e:Lcom/android/billingclient/api/b;

    .line 405
    .line 406
    invoke-static {v0}, Lcom/android/billingclient/api/b;->d0(Lcom/android/billingclient/api/b;)I

    .line 407
    .line 408
    .line 409
    move-result v2

    .line 410
    if-ge v2, v4, :cond_b

    .line 411
    .line 412
    const-string v0, "BillingClient"

    .line 413
    .line 414
    const-string v2, "In-app billing API version 3 is not supported on this device."

    .line 415
    .line 416
    invoke-static {v0, v2}, Lcom/google/android/gms/internal/play_billing/Q;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    iget-object v2, p0, Lcom/android/billingclient/api/K;->b:Lcom/android/billingclient/api/I;

    .line 420
    .line 421
    iget-object v0, p0, Lcom/android/billingclient/api/K;->c:Ljava/lang/Boolean;

    .line 422
    .line 423
    iget v7, p0, Lcom/android/billingclient/api/K;->d:I

    .line 424
    .line 425
    sget-object v3, Lcom/android/billingclient/api/a0;->b:Lcom/android/billingclient/api/e;

    .line 426
    .line 427
    sget-object v4, Lcom/google/android/gms/internal/play_billing/B3;->a0:Lcom/google/android/gms/internal/play_billing/B3;

    .line 428
    .line 429
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 430
    .line 431
    .line 432
    move-result v5

    .line 433
    const/4 v6, 0x0

    .line 434
    move-object v1, p0

    .line 435
    invoke-direct/range {v1 .. v7}, Lcom/android/billingclient/api/K;->o2(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/e;Lcom/google/android/gms/internal/play_billing/B3;ZLjava/lang/String;I)V

    .line 436
    .line 437
    .line 438
    return-void

    .line 439
    :cond_b
    iget-object v2, p0, Lcom/android/billingclient/api/K;->b:Lcom/android/billingclient/api/I;

    .line 440
    .line 441
    iget-object v3, p0, Lcom/android/billingclient/api/K;->c:Ljava/lang/Boolean;

    .line 442
    .line 443
    iget v5, p0, Lcom/android/billingclient/api/K;->d:I

    .line 444
    .line 445
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 446
    .line 447
    .line 448
    move-result v3

    .line 449
    invoke-static {v0, v6}, Lcom/android/billingclient/api/b;->Y(Lcom/android/billingclient/api/b;I)V

    .line 450
    .line 451
    .line 452
    invoke-static {v0}, Lcom/android/billingclient/api/b;->n(Lcom/android/billingclient/api/b;)Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v6

    .line 456
    monitor-enter v6

    .line 457
    :try_start_5
    invoke-static {v0}, Lcom/android/billingclient/api/b;->w(Lcom/android/billingclient/api/b;)I

    .line 458
    .line 459
    .line 460
    move-result v0

    .line 461
    if-ne v0, v4, :cond_c

    .line 462
    .line 463
    monitor-exit v6

    .line 464
    return-void

    .line 465
    :catchall_5
    move-exception v0

    .line 466
    goto :goto_9

    .line 467
    :cond_c
    monitor-exit v6
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 468
    invoke-static {v2, v3, v5}, Lcom/android/billingclient/api/I;->d(Lcom/android/billingclient/api/I;ZI)V

    .line 469
    .line 470
    .line 471
    sget-object v0, Lcom/android/billingclient/api/a0;->i:Lcom/android/billingclient/api/e;

    .line 472
    .line 473
    invoke-static {v2, v0}, Lcom/android/billingclient/api/I;->e(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/e;)V

    .line 474
    .line 475
    .line 476
    return-void

    .line 477
    :goto_9
    :try_start_6
    monitor-exit v6
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 478
    throw v0
.end method
