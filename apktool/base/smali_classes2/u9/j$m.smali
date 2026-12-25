.class final Lu9/j$m;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu9/j;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:Lu9/j;

.field final synthetic B:LL9/s;

.field final synthetic C:Ljava/util/Map;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:Ljava/lang/Object;

.field x:Ljava/lang/Object;

.field y:I

.field private synthetic z:Ljava/lang/Object;


# direct methods
.method constructor <init>(Lu9/j;LL9/s;Ljava/util/Map;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$m;->A:Lu9/j;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$m;->B:LL9/s;

    .line 4
    .line 5
    iput-object p3, p0, Lu9/j$m;->C:Ljava/util/Map;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, LSa/m;-><init>(ILQa/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 4

    .line 1
    new-instance v0, Lu9/j$m;

    .line 2
    .line 3
    iget-object v1, p0, Lu9/j$m;->A:Lu9/j;

    .line 4
    .line 5
    iget-object v2, p0, Lu9/j$m;->B:LL9/s;

    .line 6
    .line 7
    iget-object v3, p0, Lu9/j$m;->C:Ljava/util/Map;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Lu9/j$m;-><init>(Lu9/j;LL9/s;Ljava/util/Map;LQa/e;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lu9/j$m;->z:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "Failed to initialize connection"

    .line 4
    .line 5
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    iget v0, v1, Lu9/j$m;->y:I

    .line 10
    .line 11
    const/4 v4, 0x2

    .line 12
    const-string v5, "initConnection"

    .line 13
    .line 14
    const/4 v6, 0x1

    .line 15
    const/4 v7, 0x0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    if-eq v0, v6, :cond_1

    .line 19
    .line 20
    if-ne v0, v4, :cond_0

    .line 21
    .line 22
    iget-object v0, v1, Lu9/j$m;->w:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v3, v0

    .line 25
    check-cast v3, LL9/s;

    .line 26
    .line 27
    iget-object v0, v1, Lu9/j$m;->v:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lu9/j;

    .line 30
    .line 31
    iget-object v4, v1, Lu9/j$m;->u:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v4, LGc/a;

    .line 34
    .line 35
    iget-object v8, v1, Lu9/j$m;->z:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v8, Lxc/N;

    .line 38
    .line 39
    :try_start_0
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    move-object v13, v0

    .line 43
    move-object/from16 v0, p1

    .line 44
    .line 45
    goto/16 :goto_7

    .line 46
    .line 47
    :catchall_0
    move-exception v0

    .line 48
    move-object v6, v7

    .line 49
    goto/16 :goto_c

    .line 50
    .line 51
    :catch_0
    move-exception v0

    .line 52
    goto/16 :goto_a

    .line 53
    .line 54
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw v0

    .line 62
    :cond_1
    iget-object v0, v1, Lu9/j$m;->x:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Ljava/util/Map;

    .line 65
    .line 66
    iget-object v8, v1, Lu9/j$m;->w:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v8, LL9/s;

    .line 69
    .line 70
    iget-object v9, v1, Lu9/j$m;->v:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v9, Lu9/j;

    .line 73
    .line 74
    iget-object v10, v1, Lu9/j$m;->u:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v10, LGc/a;

    .line 77
    .line 78
    iget-object v11, v1, Lu9/j$m;->z:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v11, Lxc/N;

    .line 81
    .line 82
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    move-object v13, v9

    .line 86
    move-object v9, v10

    .line 87
    move-object v10, v0

    .line 88
    goto :goto_0

    .line 89
    :cond_2
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, v1, Lu9/j$m;->z:Ljava/lang/Object;

    .line 93
    .line 94
    move-object v11, v0

    .line 95
    check-cast v11, Lxc/N;

    .line 96
    .line 97
    iget-object v0, v1, Lu9/j$m;->A:Lu9/j;

    .line 98
    .line 99
    invoke-static {v0}, Lu9/j;->p(Lu9/j;)LGc/a;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    iget-object v9, v1, Lu9/j$m;->A:Lu9/j;

    .line 104
    .line 105
    iget-object v8, v1, Lu9/j$m;->B:LL9/s;

    .line 106
    .line 107
    iget-object v10, v1, Lu9/j$m;->C:Ljava/util/Map;

    .line 108
    .line 109
    iput-object v11, v1, Lu9/j$m;->z:Ljava/lang/Object;

    .line 110
    .line 111
    iput-object v0, v1, Lu9/j$m;->u:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object v9, v1, Lu9/j$m;->v:Ljava/lang/Object;

    .line 114
    .line 115
    iput-object v8, v1, Lu9/j$m;->w:Ljava/lang/Object;

    .line 116
    .line 117
    iput-object v10, v1, Lu9/j$m;->x:Ljava/lang/Object;

    .line 118
    .line 119
    iput v6, v1, Lu9/j$m;->y:I

    .line 120
    .line 121
    invoke-interface {v0, v7, v1}, LGc/a;->c(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v12

    .line 125
    if-ne v12, v3, :cond_3

    .line 126
    .line 127
    goto/16 :goto_6

    .line 128
    .line 129
    :cond_3
    move-object v13, v9

    .line 130
    move-object v9, v0

    .line 131
    :goto_0
    :try_start_1
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 132
    .line 133
    invoke-static {v13}, Lu9/j;->r(Lu9/j;)Landroid/app/Activity;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 141
    goto :goto_1

    .line 142
    :catchall_1
    move-exception v0

    .line 143
    :try_start_2
    sget-object v12, LMa/q;->r:LMa/q$a;

    .line 144
    .line 145
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    :goto_1
    invoke-static {v0}, LMa/q;->g(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v12

    .line 157
    if-eqz v12, :cond_4

    .line 158
    .line 159
    move-object v12, v0

    .line 160
    check-cast v12, Landroid/app/Activity;

    .line 161
    .line 162
    sget-object v14, Lu9/g;->a:Lu9/g;

    .line 163
    .line 164
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    move-result-object v15

    .line 168
    invoke-virtual {v15}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v15

    .line 172
    new-instance v4, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 175
    .line 176
    .line 177
    const-string v7, "Activity available: "

    .line 178
    .line 179
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    invoke-virtual {v14, v4}, Lu9/g;->a(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-static {v13}, Lu9/j;->u(Lu9/j;)LM8/i0;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    invoke-virtual {v4, v12}, LM8/i0;->J1(Landroid/app/Activity;)V

    .line 197
    .line 198
    .line 199
    goto :goto_3

    .line 200
    :catchall_2
    move-exception v0

    .line 201
    move-object v4, v9

    .line 202
    :goto_2
    const/4 v6, 0x0

    .line 203
    goto/16 :goto_c

    .line 204
    .line 205
    :catch_1
    move-exception v0

    .line 206
    move-object v3, v8

    .line 207
    move-object v4, v9

    .line 208
    goto/16 :goto_a

    .line 209
    .line 210
    :cond_4
    :goto_3
    invoke-static {v0}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    if-eqz v0, :cond_5

    .line 215
    .line 216
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 217
    .line 218
    const-string v4, "Activity not available during initConnection - OpenIAP will use Context"

    .line 219
    .line 220
    invoke-virtual {v0, v4}, Lu9/g;->j(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    :cond_5
    invoke-static {v13}, Lu9/j;->q(Lu9/j;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    if-eqz v0, :cond_6

    .line 232
    .line 233
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 234
    .line 235
    invoke-static {v6}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-virtual {v0, v5, v2}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    invoke-interface {v8, v6}, LL9/s;->a(Z)V

    .line 243
    .line 244
    .line 245
    move-object v4, v9

    .line 246
    goto/16 :goto_b

    .line 247
    .line 248
    :cond_6
    invoke-static {v13}, Lu9/j;->t(Lu9/j;)Lu9/f$a;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    if-nez v0, :cond_7

    .line 253
    .line 254
    move-object v4, v11

    .line 255
    sget-object v11, Lu9/f;->a:Lu9/f;

    .line 256
    .line 257
    invoke-static {v13}, Lu9/j;->u(Lu9/j;)LM8/i0;

    .line 258
    .line 259
    .line 260
    move-result-object v12

    .line 261
    invoke-static {v13}, Lu9/j;->x(Lu9/j;)Lxc/N;

    .line 262
    .line 263
    .line 264
    move-result-object v14

    .line 265
    invoke-static {v13}, Lu9/j;->q(Lu9/j;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 266
    .line 267
    .line 268
    move-result-object v15

    .line 269
    invoke-static {v13}, Lu9/j;->w(Lu9/j;)Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 270
    .line 271
    .line 272
    move-result-object v16

    .line 273
    const-string v17, "purchase-updated"

    .line 274
    .line 275
    const-string v18, "purchase-error"

    .line 276
    .line 277
    const-string v19, "user-choice-billing-android"

    .line 278
    .line 279
    const-string v20, "developer-provided-billing-android"

    .line 280
    .line 281
    const-string v21, "subscription-billing-issue"

    .line 282
    .line 283
    invoke-virtual/range {v11 .. v21}, Lu9/f;->q(LM8/i0;LW9/c;Lxc/N;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/ConcurrentLinkedQueue;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lu9/f$a;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-static {v13, v0}, Lu9/j;->E(Lu9/j;Lu9/f$a;)V

    .line 288
    .line 289
    .line 290
    goto :goto_4

    .line 291
    :cond_7
    move-object v4, v11

    .line 292
    :goto_4
    if-eqz v10, :cond_8

    .line 293
    .line 294
    sget-object v0, LM8/M;->d:LM8/M$a;

    .line 295
    .line 296
    invoke-virtual {v0, v10}, LM8/M$a;->a(Ljava/util/Map;)LM8/M;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    goto :goto_5

    .line 301
    :cond_8
    const/4 v0, 0x0

    .line 302
    :goto_5
    invoke-static {v13}, Lu9/j;->u(Lu9/j;)LM8/i0;

    .line 303
    .line 304
    .line 305
    move-result-object v7

    .line 306
    invoke-virtual {v7}, LM8/i0;->b()Lkotlin/jvm/functions/Function2;

    .line 307
    .line 308
    .line 309
    move-result-object v7

    .line 310
    iput-object v4, v1, Lu9/j$m;->z:Ljava/lang/Object;

    .line 311
    .line 312
    iput-object v9, v1, Lu9/j$m;->u:Ljava/lang/Object;

    .line 313
    .line 314
    iput-object v13, v1, Lu9/j$m;->v:Ljava/lang/Object;

    .line 315
    .line 316
    iput-object v8, v1, Lu9/j$m;->w:Ljava/lang/Object;

    .line 317
    .line 318
    const/4 v4, 0x0

    .line 319
    iput-object v4, v1, Lu9/j$m;->x:Ljava/lang/Object;

    .line 320
    .line 321
    const/4 v4, 0x2

    .line 322
    iput v4, v1, Lu9/j$m;->y:I

    .line 323
    .line 324
    invoke-interface {v7, v0, v1}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 328
    if-ne v0, v3, :cond_9

    .line 329
    .line 330
    :goto_6
    return-object v3

    .line 331
    :cond_9
    move-object v3, v8

    .line 332
    move-object v4, v9

    .line 333
    :goto_7
    :try_start_3
    check-cast v0, Ljava/lang/Boolean;

    .line 334
    .line 335
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 336
    .line 337
    .line 338
    move-result v0

    .line 339
    if-nez v0, :cond_a

    .line 340
    .line 341
    invoke-static {v13}, Lu9/j;->w(Lu9/j;)Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->clear()V

    .line 346
    .line 347
    .line 348
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 349
    .line 350
    new-instance v6, Ljava/lang/IllegalStateException;

    .line 351
    .line 352
    invoke-direct {v6, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v0, v5, v6}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 356
    .line 357
    .line 358
    sget-object v0, LM8/T$g;->w:LM8/T$g;

    .line 359
    .line 360
    invoke-virtual {v0}, LM8/T$g;->k()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    const/4 v6, 0x0

    .line 365
    invoke-interface {v3, v0, v2, v6}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 366
    .line 367
    .line 368
    goto/16 :goto_b

    .line 369
    .line 370
    :catchall_3
    move-exception v0

    .line 371
    goto/16 :goto_2

    .line 372
    .line 373
    :cond_a
    invoke-static {v13}, Lu9/j;->q(Lu9/j;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    invoke-virtual {v0, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 378
    .line 379
    .line 380
    :cond_b
    :goto_8
    invoke-static {v13}, Lu9/j;->w(Lu9/j;)Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentLinkedQueue;->poll()Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    move-object v2, v0

    .line 389
    check-cast v2, Lkotlin/Pair;

    .line 390
    .line 391
    if-nez v2, :cond_c

    .line 392
    .line 393
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 394
    .line 395
    invoke-static {v6}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 396
    .line 397
    .line 398
    move-result-object v2

    .line 399
    invoke-virtual {v0, v5, v2}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 400
    .line 401
    .line 402
    invoke-interface {v3, v6}, LL9/s;->a(Z)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 403
    .line 404
    .line 405
    goto :goto_b

    .line 406
    :cond_c
    :try_start_4
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 407
    .line 408
    invoke-virtual {v2}, Lkotlin/Pair;->c()Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v0

    .line 412
    check-cast v0, Ljava/lang/String;

    .line 413
    .line 414
    invoke-virtual {v2}, Lkotlin/Pair;->d()Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v7

    .line 418
    check-cast v7, Ljava/util/Map;

    .line 419
    .line 420
    invoke-virtual {v13, v0, v7}, LW9/c;->j(Ljava/lang/String;Ljava/util/Map;)V

    .line 421
    .line 422
    .line 423
    sget-object v0, LMa/D;->a:LMa/D;

    .line 424
    .line 425
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 429
    goto :goto_9

    .line 430
    :catchall_4
    move-exception v0

    .line 431
    :try_start_5
    sget-object v7, LMa/q;->r:LMa/q$a;

    .line 432
    .line 433
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    :goto_9
    invoke-static {v0}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    if-eqz v0, :cond_b

    .line 446
    .line 447
    sget-object v7, Lu9/g;->a:Lu9/g;

    .line 448
    .line 449
    invoke-virtual {v2}, Lkotlin/Pair;->c()Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    new-instance v8, Ljava/lang/StringBuilder;

    .line 454
    .line 455
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 456
    .line 457
    .line 458
    const-string v9, "flush buffered event "

    .line 459
    .line 460
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 461
    .line 462
    .line 463
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 464
    .line 465
    .line 466
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v2

    .line 470
    invoke-virtual {v7, v2, v0}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 471
    .line 472
    .line 473
    goto :goto_8

    .line 474
    :goto_a
    :try_start_6
    sget-object v2, Lu9/g;->a:Lu9/g;

    .line 475
    .line 476
    invoke-virtual {v2, v5, v0}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 477
    .line 478
    .line 479
    sget-object v2, LM8/T$g;->w:LM8/T$g;

    .line 480
    .line 481
    invoke-virtual {v2}, LM8/T$g;->k()Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v5

    .line 489
    invoke-interface {v3, v2, v5, v0}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 490
    .line 491
    .line 492
    :goto_b
    sget-object v0, LMa/D;->a:LMa/D;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 493
    .line 494
    const/4 v6, 0x0

    .line 495
    invoke-interface {v4, v6}, LGc/a;->e(Ljava/lang/Object;)V

    .line 496
    .line 497
    .line 498
    sget-object v0, LMa/D;->a:LMa/D;

    .line 499
    .line 500
    return-object v0

    .line 501
    :goto_c
    invoke-interface {v4, v6}, LGc/a;->e(Ljava/lang/Object;)V

    .line 502
    .line 503
    .line 504
    throw v0
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lu9/j$m;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lu9/j$m;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$m;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$m;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
