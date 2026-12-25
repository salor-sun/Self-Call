.class final LM8/i0$P$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$P;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field A:I

.field B:I

.field private synthetic C:Ljava/lang/Object;

.field final synthetic D:LM8/i0;

.field final synthetic E:LM8/u1;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:Ljava/lang/Object;

.field x:Ljava/lang/Object;

.field y:Ljava/lang/Object;

.field z:I


# direct methods
.method constructor <init>(LM8/i0;LM8/u1;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$P$a;->E:LM8/u1;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final synthetic A(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LM8/i0$P$a;->E(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final D(Lxc/m;LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LN8/i;Landroid/app/Activity;Ljava/lang/String;Lxc/N;Ljava/util/List;)V
    .locals 17

    .line 1
    invoke-interface/range {p0 .. p0}, Lxc/m;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_31

    .line 6
    .line 7
    invoke-static/range {p1 .. p3}, LM8/i0;->o0(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_18

    .line 14
    .line 15
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 26
    .line 27
    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual/range {p4 .. p4}, LN8/i;->k()LM8/a1;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    sget-object v3, LM8/a1;->s:LM8/a1;

    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    const-string v6, "OpenIapModule"

    .line 38
    .line 39
    if-ne v2, v3, :cond_2

    .line 40
    .line 41
    invoke-virtual/range {p4 .. p4}, LN8/i;->d()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    invoke-virtual/range {p4 .. p4}, LN8/i;->h()Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-le v2, v4, :cond_2

    .line 63
    .line 64
    sget-object v0, LM8/V;->a:LM8/V;

    .line 65
    .line 66
    invoke-virtual/range {p4 .. p4}, LN8/i;->h()Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    new-instance v2, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    const-string v3, "offerToken requires a single SKU. Provided SKUs: "

    .line 76
    .line 77
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v0, v1, v6}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    new-instance v3, LM8/T$B;

    .line 91
    .line 92
    invoke-direct {v3}, LM8/T$B;-><init>()V

    .line 93
    .line 94
    .line 95
    const/16 v5, 0x10

    .line 96
    .line 97
    const/4 v6, 0x0

    .line 98
    const/4 v4, 0x0

    .line 99
    move-object/from16 v0, p1

    .line 100
    .line 101
    move-object/from16 v1, p2

    .line 102
    .line 103
    move-object/from16 v2, p3

    .line 104
    .line 105
    invoke-static/range {v0 .. v6}, LM8/i0$P$a;->F(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;ZILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_2
    :goto_0
    move-object/from16 v2, p1

    .line 110
    .line 111
    invoke-virtual/range {p4 .. p4}, LN8/i;->k()LM8/a1;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    sget-object v7, LM8/a1;->t:LM8/a1;

    .line 116
    .line 117
    if-ne v3, v7, :cond_6

    .line 118
    .line 119
    invoke-virtual/range {p4 .. p4}, LN8/i;->i()Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    if-nez v3, :cond_3

    .line 124
    .line 125
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    :cond_3
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    :cond_4
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v7

    .line 137
    if-eqz v7, :cond_6

    .line 138
    .line 139
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    check-cast v7, LM8/e;

    .line 144
    .line 145
    invoke-virtual {v7}, LM8/e;->a()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v8

    .line 149
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 150
    .line 151
    .line 152
    move-result v8

    .line 153
    if-lez v8, :cond_4

    .line 154
    .line 155
    sget-object v8, LM8/V;->a:LM8/V;

    .line 156
    .line 157
    invoke-virtual {v7}, LM8/e;->b()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v9

    .line 161
    new-instance v10, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 164
    .line 165
    .line 166
    const-string v11, "Adding offer token for SKU "

    .line 167
    .line 168
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v9

    .line 178
    invoke-virtual {v8, v9, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v7}, LM8/e;->b()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    invoke-interface {v1, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    if-nez v9, :cond_5

    .line 190
    .line 191
    new-instance v9, Ljava/util/ArrayList;

    .line 192
    .line 193
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 194
    .line 195
    .line 196
    invoke-interface {v1, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    :cond_5
    check-cast v9, Ljava/util/List;

    .line 200
    .line 201
    invoke-virtual {v7}, LM8/e;->a()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v7

    .line 205
    invoke-interface {v9, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_6
    invoke-interface/range {p8 .. p8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    const/4 v8, 0x0

    .line 214
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 215
    .line 216
    .line 217
    move-result v9

    .line 218
    if-eqz v9, :cond_21

    .line 219
    .line 220
    add-int/lit8 v9, v8, 0x1

    .line 221
    .line 222
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v11

    .line 226
    check-cast v11, Lcom/android/billingclient/api/i;

    .line 227
    .line 228
    invoke-static {}, Lcom/android/billingclient/api/d$b;->b()Lcom/android/billingclient/api/d$b$a;

    .line 229
    .line 230
    .line 231
    move-result-object v12

    .line 232
    invoke-virtual {v12, v11}, Lcom/android/billingclient/api/d$b$a;->c(Lcom/android/billingclient/api/i;)Lcom/android/billingclient/api/d$b$a;

    .line 233
    .line 234
    .line 235
    move-result-object v12

    .line 236
    const-string v13, "setProductDetails(...)"

    .line 237
    .line 238
    invoke-static {v12, v13}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual/range {p4 .. p4}, LN8/i;->k()LM8/a1;

    .line 242
    .line 243
    .line 244
    move-result-object v13

    .line 245
    sget-object v14, LM8/a1;->t:LM8/a1;

    .line 246
    .line 247
    const/16 v15, 0xa

    .line 248
    .line 249
    if-ne v13, v14, :cond_19

    .line 250
    .line 251
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->g()Ljava/util/List;

    .line 252
    .line 253
    .line 254
    move-result-object v13

    .line 255
    if-eqz v13, :cond_7

    .line 256
    .line 257
    new-instance v14, Ljava/util/ArrayList;

    .line 258
    .line 259
    move/from16 v16, v4

    .line 260
    .line 261
    invoke-static {v13, v15}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    invoke-direct {v14, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 266
    .line 267
    .line 268
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 273
    .line 274
    .line 275
    move-result v13

    .line 276
    if-eqz v13, :cond_8

    .line 277
    .line 278
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v13

    .line 282
    check-cast v13, Lcom/android/billingclient/api/i$e;

    .line 283
    .line 284
    invoke-virtual {v13}, Lcom/android/billingclient/api/i$e;->a()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v13

    .line 288
    invoke-interface {v14, v13}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    goto :goto_3

    .line 292
    :cond_7
    move/from16 v16, v4

    .line 293
    .line 294
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v14

    .line 298
    :cond_8
    sget-object v4, LM8/V;->a:LM8/V;

    .line 299
    .line 300
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v13

    .line 304
    new-instance v10, Ljava/lang/StringBuilder;

    .line 305
    .line 306
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 307
    .line 308
    .line 309
    const-string v7, "Available offer base plans for "

    .line 310
    .line 311
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    const-string v7, ": "

    .line 318
    .line 319
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v7

    .line 329
    invoke-virtual {v4, v7, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->g()Ljava/util/List;

    .line 333
    .line 334
    .line 335
    move-result-object v4

    .line 336
    if-eqz v4, :cond_9

    .line 337
    .line 338
    new-instance v7, Ljava/util/ArrayList;

    .line 339
    .line 340
    invoke-static {v4, v15}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 341
    .line 342
    .line 343
    move-result v10

    .line 344
    invoke-direct {v7, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 345
    .line 346
    .line 347
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 348
    .line 349
    .line 350
    move-result-object v4

    .line 351
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 352
    .line 353
    .line 354
    move-result v10

    .line 355
    if-eqz v10, :cond_a

    .line 356
    .line 357
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v10

    .line 361
    check-cast v10, Lcom/android/billingclient/api/i$e;

    .line 362
    .line 363
    invoke-virtual {v10}, Lcom/android/billingclient/api/i$e;->e()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v10

    .line 367
    invoke-interface {v7, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    goto :goto_4

    .line 371
    :cond_9
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 372
    .line 373
    .line 374
    move-result-object v7

    .line 375
    :cond_a
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v4

    .line 379
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v4

    .line 383
    check-cast v4, Ljava/util/List;

    .line 384
    .line 385
    if-eqz v4, :cond_b

    .line 386
    .line 387
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 388
    .line 389
    .line 390
    move-result v10

    .line 391
    if-nez v10, :cond_b

    .line 392
    .line 393
    const/4 v10, 0x0

    .line 394
    invoke-interface {v4, v10}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    check-cast v4, Ljava/lang/String;

    .line 399
    .line 400
    goto :goto_5

    .line 401
    :cond_b
    const/4 v10, 0x0

    .line 402
    const/4 v4, 0x0

    .line 403
    :goto_5
    invoke-virtual/range {p4 .. p4}, LN8/i;->i()Ljava/util/List;

    .line 404
    .line 405
    .line 406
    move-result-object v13

    .line 407
    if-eqz v13, :cond_d

    .line 408
    .line 409
    invoke-static {v13, v8}, LNa/u;->m0(Ljava/util/List;I)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v8

    .line 413
    check-cast v8, LM8/e;

    .line 414
    .line 415
    if-eqz v8, :cond_d

    .line 416
    .line 417
    invoke-virtual {v8}, LM8/e;->b()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v13

    .line 421
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v14

    .line 425
    invoke-static {v13, v14}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    move-result v13

    .line 429
    if-eqz v13, :cond_c

    .line 430
    .line 431
    goto :goto_6

    .line 432
    :cond_c
    const/4 v8, 0x0

    .line 433
    :goto_6
    if-eqz v8, :cond_d

    .line 434
    .line 435
    invoke-virtual {v8}, LM8/e;->a()Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v8

    .line 439
    goto :goto_7

    .line 440
    :cond_d
    const/4 v8, 0x0

    .line 441
    :goto_7
    if-nez v4, :cond_10

    .line 442
    .line 443
    if-nez v8, :cond_f

    .line 444
    .line 445
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->g()Ljava/util/List;

    .line 446
    .line 447
    .line 448
    move-result-object v4

    .line 449
    if-eqz v4, :cond_e

    .line 450
    .line 451
    invoke-static {v4}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    move-result-object v4

    .line 455
    check-cast v4, Lcom/android/billingclient/api/i$e;

    .line 456
    .line 457
    if-eqz v4, :cond_e

    .line 458
    .line 459
    invoke-virtual {v4}, Lcom/android/billingclient/api/i$e;->e()Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v4

    .line 463
    goto :goto_8

    .line 464
    :cond_e
    const/4 v4, 0x0

    .line 465
    goto :goto_8

    .line 466
    :cond_f
    move-object v4, v8

    .line 467
    :cond_10
    :goto_8
    sget-object v8, LM8/V;->a:LM8/V;

    .line 468
    .line 469
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v13

    .line 473
    if-eqz v4, :cond_12

    .line 474
    .line 475
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 476
    .line 477
    .line 478
    move-result v14

    .line 479
    if-nez v14, :cond_11

    .line 480
    .line 481
    goto :goto_9

    .line 482
    :cond_11
    move v14, v10

    .line 483
    goto :goto_a

    .line 484
    :cond_12
    :goto_9
    move/from16 v14, v16

    .line 485
    .line 486
    :goto_a
    xor-int/lit8 v14, v14, 0x1

    .line 487
    .line 488
    new-instance v15, Ljava/lang/StringBuilder;

    .line 489
    .line 490
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 491
    .line 492
    .line 493
    const-string v10, "Resolved offer token for "

    .line 494
    .line 495
    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 496
    .line 497
    .line 498
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 499
    .line 500
    .line 501
    const-string v10, ": present="

    .line 502
    .line 503
    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 504
    .line 505
    .line 506
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 507
    .line 508
    .line 509
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v10

    .line 513
    invoke-virtual {v8, v10, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 514
    .line 515
    .line 516
    if-eqz v4, :cond_18

    .line 517
    .line 518
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 519
    .line 520
    .line 521
    move-result v10

    .line 522
    if-nez v10, :cond_13

    .line 523
    .line 524
    goto :goto_d

    .line 525
    :cond_13
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 526
    .line 527
    .line 528
    move-result v10

    .line 529
    if-nez v10, :cond_14

    .line 530
    .line 531
    invoke-interface {v7, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 532
    .line 533
    .line 534
    move-result v7

    .line 535
    if-nez v7, :cond_14

    .line 536
    .line 537
    goto :goto_d

    .line 538
    :cond_14
    invoke-virtual {v12, v4}, Lcom/android/billingclient/api/d$b$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/d$b$a;

    .line 539
    .line 540
    .line 541
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v7

    .line 545
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->g()Ljava/util/List;

    .line 546
    .line 547
    .line 548
    move-result-object v8

    .line 549
    if-eqz v8, :cond_17

    .line 550
    .line 551
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 552
    .line 553
    .line 554
    move-result-object v8

    .line 555
    :cond_15
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 556
    .line 557
    .line 558
    move-result v10

    .line 559
    if-eqz v10, :cond_16

    .line 560
    .line 561
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    move-result-object v10

    .line 565
    move-object v11, v10

    .line 566
    check-cast v11, Lcom/android/billingclient/api/i$e;

    .line 567
    .line 568
    invoke-virtual {v11}, Lcom/android/billingclient/api/i$e;->e()Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v11

    .line 572
    invoke-static {v11, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 573
    .line 574
    .line 575
    move-result v11

    .line 576
    if-eqz v11, :cond_15

    .line 577
    .line 578
    goto :goto_b

    .line 579
    :cond_16
    const/4 v10, 0x0

    .line 580
    :goto_b
    check-cast v10, Lcom/android/billingclient/api/i$e;

    .line 581
    .line 582
    if-eqz v10, :cond_17

    .line 583
    .line 584
    invoke-virtual {v10}, Lcom/android/billingclient/api/i$e;->a()Ljava/lang/String;

    .line 585
    .line 586
    .line 587
    move-result-object v10

    .line 588
    goto :goto_c

    .line 589
    :cond_17
    const/4 v10, 0x0

    .line 590
    :goto_c
    invoke-interface {v5, v7, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    invoke-virtual/range {p4 .. p4}, LN8/i;->j()LM8/L1;

    .line 594
    .line 595
    .line 596
    move-result-object v4

    .line 597
    if-eqz v4, :cond_20

    .line 598
    .line 599
    invoke-static {v2, v12, v4}, LM8/i0;->D(LM8/i0;Lcom/android/billingclient/api/d$b$a;LM8/L1;)V

    .line 600
    .line 601
    .line 602
    sget-object v4, LMa/D;->a:LMa/D;

    .line 603
    .line 604
    goto/16 :goto_10

    .line 605
    .line 606
    :cond_18
    :goto_d
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v0

    .line 610
    new-instance v1, Ljava/lang/StringBuilder;

    .line 611
    .line 612
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 613
    .line 614
    .line 615
    const-string v3, "Invalid offer token for "

    .line 616
    .line 617
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 618
    .line 619
    .line 620
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 621
    .line 622
    .line 623
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v0

    .line 627
    invoke-virtual {v8, v0, v6}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 628
    .line 629
    .line 630
    new-instance v3, LM8/T$B;

    .line 631
    .line 632
    invoke-direct {v3}, LM8/T$B;-><init>()V

    .line 633
    .line 634
    .line 635
    const/16 v5, 0x10

    .line 636
    .line 637
    const/4 v6, 0x0

    .line 638
    const/4 v4, 0x0

    .line 639
    move-object/from16 v1, p2

    .line 640
    .line 641
    move-object v0, v2

    .line 642
    move-object/from16 v2, p3

    .line 643
    .line 644
    invoke-static/range {v0 .. v6}, LM8/i0$P$a;->F(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;ZILjava/lang/Object;)V

    .line 645
    .line 646
    .line 647
    return-void

    .line 648
    :cond_19
    move/from16 v16, v4

    .line 649
    .line 650
    invoke-virtual/range {p4 .. p4}, LN8/i;->k()LM8/a1;

    .line 651
    .line 652
    .line 653
    move-result-object v2

    .line 654
    sget-object v4, LM8/a1;->s:LM8/a1;

    .line 655
    .line 656
    if-ne v2, v4, :cond_1f

    .line 657
    .line 658
    invoke-virtual/range {p4 .. p4}, LN8/i;->d()Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v2

    .line 662
    if-eqz v2, :cond_1f

    .line 663
    .line 664
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 665
    .line 666
    .line 667
    move-result v2

    .line 668
    if-nez v2, :cond_1a

    .line 669
    .line 670
    goto/16 :goto_f

    .line 671
    .line 672
    :cond_1a
    sget-object v2, LM8/V;->a:LM8/V;

    .line 673
    .line 674
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    move-result-object v4

    .line 678
    new-instance v7, Ljava/lang/StringBuilder;

    .line 679
    .line 680
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 681
    .line 682
    .line 683
    const-string v8, "Setting offer token for one-time product "

    .line 684
    .line 685
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 686
    .line 687
    .line 688
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 689
    .line 690
    .line 691
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 692
    .line 693
    .line 694
    move-result-object v4

    .line 695
    invoke-virtual {v2, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 696
    .line 697
    .line 698
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->d()Ljava/util/List;

    .line 699
    .line 700
    .line 701
    move-result-object v2

    .line 702
    if-eqz v2, :cond_1b

    .line 703
    .line 704
    new-instance v4, Ljava/util/ArrayList;

    .line 705
    .line 706
    invoke-static {v2, v15}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 707
    .line 708
    .line 709
    move-result v7

    .line 710
    invoke-direct {v4, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 711
    .line 712
    .line 713
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 714
    .line 715
    .line 716
    move-result-object v2

    .line 717
    :goto_e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 718
    .line 719
    .line 720
    move-result v7

    .line 721
    if-eqz v7, :cond_1c

    .line 722
    .line 723
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v7

    .line 727
    check-cast v7, Lcom/android/billingclient/api/i$b;

    .line 728
    .line 729
    invoke-virtual {v7}, Lcom/android/billingclient/api/i$b;->g()Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    move-result-object v7

    .line 733
    invoke-interface {v4, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 734
    .line 735
    .line 736
    goto :goto_e

    .line 737
    :cond_1b
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 738
    .line 739
    .line 740
    move-result-object v4

    .line 741
    :cond_1c
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 742
    .line 743
    .line 744
    move-result v2

    .line 745
    if-eqz v2, :cond_1d

    .line 746
    .line 747
    sget-object v0, LM8/V;->a:LM8/V;

    .line 748
    .line 749
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 750
    .line 751
    .line 752
    move-result-object v1

    .line 753
    new-instance v2, Ljava/lang/StringBuilder;

    .line 754
    .line 755
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 756
    .line 757
    .line 758
    const-string v3, "No one-time purchase offers available for "

    .line 759
    .line 760
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 761
    .line 762
    .line 763
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 764
    .line 765
    .line 766
    const-string v1, ", but offerToken was provided"

    .line 767
    .line 768
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 769
    .line 770
    .line 771
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 772
    .line 773
    .line 774
    move-result-object v1

    .line 775
    invoke-virtual {v0, v1, v6}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 776
    .line 777
    .line 778
    new-instance v3, LM8/T$B;

    .line 779
    .line 780
    invoke-direct {v3}, LM8/T$B;-><init>()V

    .line 781
    .line 782
    .line 783
    const/16 v5, 0x10

    .line 784
    .line 785
    const/4 v6, 0x0

    .line 786
    const/4 v4, 0x0

    .line 787
    move-object/from16 v0, p1

    .line 788
    .line 789
    move-object/from16 v1, p2

    .line 790
    .line 791
    move-object/from16 v2, p3

    .line 792
    .line 793
    invoke-static/range {v0 .. v6}, LM8/i0$P$a;->F(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;ZILjava/lang/Object;)V

    .line 794
    .line 795
    .line 796
    return-void

    .line 797
    :cond_1d
    invoke-virtual/range {p4 .. p4}, LN8/i;->d()Ljava/lang/String;

    .line 798
    .line 799
    .line 800
    move-result-object v2

    .line 801
    invoke-interface {v4, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 802
    .line 803
    .line 804
    move-result v2

    .line 805
    if-nez v2, :cond_1e

    .line 806
    .line 807
    sget-object v0, LM8/V;->a:LM8/V;

    .line 808
    .line 809
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 810
    .line 811
    .line 812
    move-result-object v1

    .line 813
    new-instance v2, Ljava/lang/StringBuilder;

    .line 814
    .line 815
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 816
    .line 817
    .line 818
    const-string v3, "Invalid one-time offer token for "

    .line 819
    .line 820
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 821
    .line 822
    .line 823
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 824
    .line 825
    .line 826
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 827
    .line 828
    .line 829
    move-result-object v1

    .line 830
    invoke-virtual {v0, v1, v6}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 831
    .line 832
    .line 833
    new-instance v3, LM8/T$B;

    .line 834
    .line 835
    invoke-direct {v3}, LM8/T$B;-><init>()V

    .line 836
    .line 837
    .line 838
    const/16 v5, 0x10

    .line 839
    .line 840
    const/4 v6, 0x0

    .line 841
    const/4 v4, 0x0

    .line 842
    move-object/from16 v0, p1

    .line 843
    .line 844
    move-object/from16 v1, p2

    .line 845
    .line 846
    move-object/from16 v2, p3

    .line 847
    .line 848
    invoke-static/range {v0 .. v6}, LM8/i0$P$a;->F(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;ZILjava/lang/Object;)V

    .line 849
    .line 850
    .line 851
    return-void

    .line 852
    :cond_1e
    move-object/from16 v2, p1

    .line 853
    .line 854
    invoke-virtual/range {p4 .. p4}, LN8/i;->d()Ljava/lang/String;

    .line 855
    .line 856
    .line 857
    move-result-object v4

    .line 858
    invoke-virtual {v12, v4}, Lcom/android/billingclient/api/d$b$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/d$b$a;

    .line 859
    .line 860
    .line 861
    goto :goto_10

    .line 862
    :cond_1f
    :goto_f
    move-object/from16 v2, p1

    .line 863
    .line 864
    :cond_20
    :goto_10
    invoke-virtual {v12}, Lcom/android/billingclient/api/d$b$a;->a()Lcom/android/billingclient/api/d$b;

    .line 865
    .line 866
    .line 867
    move-result-object v4

    .line 868
    invoke-interface {v0, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 869
    .line 870
    .line 871
    move v8, v9

    .line 872
    move/from16 v4, v16

    .line 873
    .line 874
    goto/16 :goto_2

    .line 875
    .line 876
    :cond_21
    move/from16 v16, v4

    .line 877
    .line 878
    invoke-static {}, Lcom/android/billingclient/api/d;->b()Lcom/android/billingclient/api/d$a;

    .line 879
    .line 880
    .line 881
    move-result-object v1

    .line 882
    invoke-virtual {v1, v0}, Lcom/android/billingclient/api/d$a;->e(Ljava/util/List;)Lcom/android/billingclient/api/d$a;

    .line 883
    .line 884
    .line 885
    move-result-object v1

    .line 886
    invoke-virtual/range {p4 .. p4}, LN8/i;->m()Ljava/lang/Boolean;

    .line 887
    .line 888
    .line 889
    move-result-object v3

    .line 890
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 891
    .line 892
    invoke-static {v3, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 893
    .line 894
    .line 895
    move-result v3

    .line 896
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/d$a;->b(Z)Lcom/android/billingclient/api/d$a;

    .line 897
    .line 898
    .line 899
    move-result-object v1

    .line 900
    const-string v3, "setIsOfferPersonalized(...)"

    .line 901
    .line 902
    invoke-static {v1, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 903
    .line 904
    .line 905
    invoke-virtual/range {p4 .. p4}, LN8/i;->b()Ljava/lang/String;

    .line 906
    .line 907
    .line 908
    move-result-object v3

    .line 909
    if-eqz v3, :cond_22

    .line 910
    .line 911
    invoke-virtual {v1, v3}, Lcom/android/billingclient/api/d$a;->c(Ljava/lang/String;)Lcom/android/billingclient/api/d$a;

    .line 912
    .line 913
    .line 914
    :cond_22
    invoke-virtual/range {p4 .. p4}, LN8/i;->l()Ljava/lang/Boolean;

    .line 915
    .line 916
    .line 917
    move-result-object v3

    .line 918
    invoke-static {v3, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 919
    .line 920
    .line 921
    move-result v3

    .line 922
    if-eqz v3, :cond_23

    .line 923
    .line 924
    sget-object v3, LM8/V;->a:LM8/V;

    .line 925
    .line 926
    const-string v4, "=== PURCHASE WITH ALTERNATIVE BILLING ==="

    .line 927
    .line 928
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 929
    .line 930
    .line 931
    const-string v4, "useAlternativeBilling flag: true"

    .line 932
    .line 933
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 934
    .line 935
    .line 936
    invoke-virtual/range {p4 .. p4}, LN8/i;->h()Ljava/util/List;

    .line 937
    .line 938
    .line 939
    move-result-object v4

    .line 940
    new-instance v7, Ljava/lang/StringBuilder;

    .line 941
    .line 942
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 943
    .line 944
    .line 945
    const-string v8, "Products: "

    .line 946
    .line 947
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 948
    .line 949
    .line 950
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 951
    .line 952
    .line 953
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 954
    .line 955
    .line 956
    move-result-object v4

    .line 957
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 958
    .line 959
    .line 960
    const-string v4, "Note: Alternative billing was configured during BillingClient initialization"

    .line 961
    .line 962
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 963
    .line 964
    .line 965
    const-string v4, "If alternative billing is not working, check:"

    .line 966
    .line 967
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 968
    .line 969
    .line 970
    const-string v4, "1. Google Play Console alternative billing setup"

    .line 971
    .line 972
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 973
    .line 974
    .line 975
    const-string v4, "2. App enrollment in alternative billing program"

    .line 976
    .line 977
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 978
    .line 979
    .line 980
    const-string v4, "3. Billing Library version (6.2+ required)"

    .line 981
    .line 982
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 983
    .line 984
    .line 985
    const-string v4, "=========================================="

    .line 986
    .line 987
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 988
    .line 989
    .line 990
    :cond_23
    invoke-virtual/range {p4 .. p4}, LN8/i;->f()Ljava/lang/String;

    .line 991
    .line 992
    .line 993
    move-result-object v3

    .line 994
    if-eqz v3, :cond_24

    .line 995
    .line 996
    invoke-static {v3}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 997
    .line 998
    .line 999
    move-result v3

    .line 1000
    if-eqz v3, :cond_25

    .line 1001
    .line 1002
    :cond_24
    invoke-virtual/range {p4 .. p4}, LN8/i;->e()Ljava/lang/String;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v3

    .line 1006
    if-eqz v3, :cond_26

    .line 1007
    .line 1008
    invoke-static {v3}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 1009
    .line 1010
    .line 1011
    move-result v3

    .line 1012
    if-eqz v3, :cond_25

    .line 1013
    .line 1014
    goto :goto_11

    .line 1015
    :cond_25
    move/from16 v3, v16

    .line 1016
    .line 1017
    goto :goto_12

    .line 1018
    :cond_26
    :goto_11
    const/4 v3, 0x0

    .line 1019
    :goto_12
    invoke-virtual/range {p4 .. p4}, LN8/i;->k()LM8/a1;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v4

    .line 1023
    sget-object v7, LM8/a1;->t:LM8/a1;

    .line 1024
    .line 1025
    const-string v8, "build(...)"

    .line 1026
    .line 1027
    if-ne v4, v7, :cond_2e

    .line 1028
    .line 1029
    if-eqz v3, :cond_2e

    .line 1030
    .line 1031
    sget-object v3, LM8/V;->a:LM8/V;

    .line 1032
    .line 1033
    const-string v4, "=== Subscription Upgrade Flow ==="

    .line 1034
    .line 1035
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 1036
    .line 1037
    .line 1038
    invoke-virtual/range {p4 .. p4}, LN8/i;->h()Ljava/util/List;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v4

    .line 1042
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1043
    .line 1044
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 1045
    .line 1046
    .line 1047
    const-string v9, "  - Target SKUs: "

    .line 1048
    .line 1049
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1050
    .line 1051
    .line 1052
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1053
    .line 1054
    .line 1055
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v4

    .line 1059
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 1060
    .line 1061
    .line 1062
    invoke-virtual/range {p4 .. p4}, LN8/i;->g()Ljava/lang/Integer;

    .line 1063
    .line 1064
    .line 1065
    move-result-object v4

    .line 1066
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1067
    .line 1068
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 1069
    .line 1070
    .line 1071
    const-string v9, "  - Replacement mode: "

    .line 1072
    .line 1073
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1074
    .line 1075
    .line 1076
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1077
    .line 1078
    .line 1079
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v4

    .line 1083
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 1084
    .line 1085
    .line 1086
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1087
    .line 1088
    .line 1089
    move-result v4

    .line 1090
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1091
    .line 1092
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 1093
    .line 1094
    .line 1095
    const-string v9, "  - Product Details Count: "

    .line 1096
    .line 1097
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1098
    .line 1099
    .line 1100
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1101
    .line 1102
    .line 1103
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v4

    .line 1107
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 1108
    .line 1109
    .line 1110
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v0

    .line 1114
    const/4 v3, 0x0

    .line 1115
    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1116
    .line 1117
    .line 1118
    move-result v4

    .line 1119
    if-eqz v4, :cond_27

    .line 1120
    .line 1121
    add-int/lit8 v4, v3, 0x1

    .line 1122
    .line 1123
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v7

    .line 1127
    check-cast v7, Lcom/android/billingclient/api/d$b;

    .line 1128
    .line 1129
    sget-object v7, LM8/V;->a:LM8/V;

    .line 1130
    .line 1131
    move-object/from16 v9, p8

    .line 1132
    .line 1133
    invoke-interface {v9, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v10

    .line 1137
    check-cast v10, Lcom/android/billingclient/api/i;

    .line 1138
    .line 1139
    invoke-virtual {v10}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v10

    .line 1143
    new-instance v11, Ljava/lang/StringBuilder;

    .line 1144
    .line 1145
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 1146
    .line 1147
    .line 1148
    const-string v12, "  - Product["

    .line 1149
    .line 1150
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1151
    .line 1152
    .line 1153
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1154
    .line 1155
    .line 1156
    const-string v3, "]: SKU="

    .line 1157
    .line 1158
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1159
    .line 1160
    .line 1161
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1162
    .line 1163
    .line 1164
    const-string v3, ", offerToken=..."

    .line 1165
    .line 1166
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1167
    .line 1168
    .line 1169
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v3

    .line 1173
    invoke-virtual {v7, v3, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 1174
    .line 1175
    .line 1176
    move v3, v4

    .line 1177
    goto :goto_13

    .line 1178
    :cond_27
    move-object/from16 v9, p8

    .line 1179
    .line 1180
    invoke-static {}, Lcom/android/billingclient/api/d$c;->a()Lcom/android/billingclient/api/d$c$a;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v0

    .line 1184
    const-string v3, "newBuilder(...)"

    .line 1185
    .line 1186
    invoke-static {v0, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1187
    .line 1188
    .line 1189
    invoke-virtual/range {p4 .. p4}, LN8/i;->f()Ljava/lang/String;

    .line 1190
    .line 1191
    .line 1192
    move-result-object v3

    .line 1193
    if-eqz v3, :cond_29

    .line 1194
    .line 1195
    invoke-static {v3}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 1196
    .line 1197
    .line 1198
    move-result v4

    .line 1199
    if-nez v4, :cond_28

    .line 1200
    .line 1201
    goto :goto_14

    .line 1202
    :cond_28
    const/4 v3, 0x0

    .line 1203
    :goto_14
    if-eqz v3, :cond_29

    .line 1204
    .line 1205
    invoke-virtual {v0, v3}, Lcom/android/billingclient/api/d$c$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/d$c$a;

    .line 1206
    .line 1207
    .line 1208
    :cond_29
    invoke-virtual/range {p4 .. p4}, LN8/i;->e()Ljava/lang/String;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v3

    .line 1212
    if-eqz v3, :cond_2b

    .line 1213
    .line 1214
    invoke-static {v3}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 1215
    .line 1216
    .line 1217
    move-result v4

    .line 1218
    if-nez v4, :cond_2a

    .line 1219
    .line 1220
    move-object v10, v3

    .line 1221
    goto :goto_15

    .line 1222
    :cond_2a
    const/4 v10, 0x0

    .line 1223
    :goto_15
    if-eqz v10, :cond_2b

    .line 1224
    .line 1225
    invoke-virtual {v0, v10}, Lcom/android/billingclient/api/d$c$a;->c(Ljava/lang/String;)Lcom/android/billingclient/api/d$c$a;

    .line 1226
    .line 1227
    .line 1228
    :cond_2b
    invoke-virtual/range {p4 .. p4}, LN8/i;->f()Ljava/lang/String;

    .line 1229
    .line 1230
    .line 1231
    move-result-object v3

    .line 1232
    invoke-virtual/range {p4 .. p4}, LN8/i;->e()Ljava/lang/String;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v4

    .line 1236
    invoke-virtual/range {p4 .. p4}, LN8/i;->g()Ljava/lang/Integer;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v7

    .line 1240
    invoke-virtual/range {p4 .. p4}, LN8/i;->j()LM8/L1;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v10

    .line 1244
    if-eqz v10, :cond_2c

    .line 1245
    .line 1246
    move/from16 v10, v16

    .line 1247
    .line 1248
    goto :goto_16

    .line 1249
    :cond_2c
    const/4 v10, 0x0

    .line 1250
    :goto_16
    invoke-static {v3, v4, v7, v10}, LN8/j;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)Ljava/lang/Integer;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v3

    .line 1254
    if-eqz v3, :cond_2d

    .line 1255
    .line 1256
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 1257
    .line 1258
    .line 1259
    move-result v3

    .line 1260
    invoke-virtual {v0, v3}, Lcom/android/billingclient/api/d$c$a;->d(I)Lcom/android/billingclient/api/d$c$a;

    .line 1261
    .line 1262
    .line 1263
    sget-object v4, LM8/V;->a:LM8/V;

    .line 1264
    .line 1265
    new-instance v7, Ljava/lang/StringBuilder;

    .line 1266
    .line 1267
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 1268
    .line 1269
    .line 1270
    const-string v10, "  - Final replacement mode: "

    .line 1271
    .line 1272
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1273
    .line 1274
    .line 1275
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1276
    .line 1277
    .line 1278
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v3

    .line 1282
    invoke-virtual {v4, v3, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 1283
    .line 1284
    .line 1285
    sget-object v3, LMa/D;->a:LMa/D;

    .line 1286
    .line 1287
    :cond_2d
    invoke-virtual {v0}, Lcom/android/billingclient/api/d$c$a;->a()Lcom/android/billingclient/api/d$c;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v0

    .line 1291
    invoke-static {v0, v8}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1292
    .line 1293
    .line 1294
    invoke-virtual {v1, v0}, Lcom/android/billingclient/api/d$a;->f(Lcom/android/billingclient/api/d$c;)Lcom/android/billingclient/api/d$a;

    .line 1295
    .line 1296
    .line 1297
    sget-object v0, LM8/V;->a:LM8/V;

    .line 1298
    .line 1299
    const-string v3, "=== Subscription Update Params Set ==="

    .line 1300
    .line 1301
    invoke-virtual {v0, v3, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 1302
    .line 1303
    .line 1304
    sget-object v0, LMa/D;->a:LMa/D;

    .line 1305
    .line 1306
    goto :goto_17

    .line 1307
    :cond_2e
    move-object/from16 v9, p8

    .line 1308
    .line 1309
    invoke-virtual/range {p4 .. p4}, LN8/i;->c()Ljava/lang/String;

    .line 1310
    .line 1311
    .line 1312
    move-result-object v0

    .line 1313
    if-eqz v0, :cond_2f

    .line 1314
    .line 1315
    sget-object v3, LM8/V;->a:LM8/V;

    .line 1316
    .line 1317
    const-string v4, "Setting obfuscatedProfileId for new purchase"

    .line 1318
    .line 1319
    invoke-virtual {v3, v4, v6}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 1320
    .line 1321
    .line 1322
    invoke-virtual {v1, v0}, Lcom/android/billingclient/api/d$a;->d(Ljava/lang/String;)Lcom/android/billingclient/api/d$a;

    .line 1323
    .line 1324
    .line 1325
    :cond_2f
    :goto_17
    invoke-virtual/range {p4 .. p4}, LN8/i;->a()LM8/p;

    .line 1326
    .line 1327
    .line 1328
    move-result-object v0

    .line 1329
    if-eqz v0, :cond_30

    .line 1330
    .line 1331
    invoke-static {v2, v1, v0}, LM8/i0;->C(LM8/i0;Lcom/android/billingclient/api/d$a;LM8/p;)V

    .line 1332
    .line 1333
    .line 1334
    sget-object v0, LMa/D;->a:LMa/D;

    .line 1335
    .line 1336
    :cond_30
    invoke-virtual {v1}, Lcom/android/billingclient/api/d$a;->a()Lcom/android/billingclient/api/d;

    .line 1337
    .line 1338
    .line 1339
    move-result-object v10

    .line 1340
    invoke-static {v10, v8}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1341
    .line 1342
    .line 1343
    new-instance v0, LM8/i0$P$a$b;

    .line 1344
    .line 1345
    move-object/from16 v1, p0

    .line 1346
    .line 1347
    move-object/from16 v3, p2

    .line 1348
    .line 1349
    move-object/from16 v4, p3

    .line 1350
    .line 1351
    move-object/from16 v6, p4

    .line 1352
    .line 1353
    move-object/from16 v7, p6

    .line 1354
    .line 1355
    move-object/from16 v11, p7

    .line 1356
    .line 1357
    move-object v8, v9

    .line 1358
    move-object/from16 v9, p5

    .line 1359
    .line 1360
    invoke-direct/range {v0 .. v11}, LM8/i0$P$a$b;-><init>(Lxc/m;LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Ljava/util/Map;LN8/i;Ljava/lang/String;Ljava/util/List;Landroid/app/Activity;Lcom/android/billingclient/api/d;Lxc/N;)V

    .line 1361
    .line 1362
    .line 1363
    invoke-virtual {v9, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 1364
    .line 1365
    .line 1366
    :cond_31
    :goto_18
    return-void
.end method

.method private static final E(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;Z)V
    .locals 7

    .line 1
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 2
    .line 3
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    move-object v1, p0

    .line 12
    move-object v2, p1

    .line 13
    move-object v3, p2

    .line 14
    move-object v5, p3

    .line 15
    move v6, p4

    .line 16
    invoke-static/range {v1 .. v6}, LM8/i0;->S(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LM8/T;Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method static synthetic F(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x10

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, LM8/i0$P$a;->E(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LM8/T;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final synthetic z(Lxc/m;LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LN8/i;Landroid/app/Activity;Ljava/lang/String;Lxc/N;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, LM8/i0$P$a;->D(Lxc/m;LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;LN8/i;Landroid/app/Activity;Ljava/lang/String;Lxc/N;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final C(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$P$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$P$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$P$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance v0, LM8/i0$P$a;

    .line 2
    .line 3
    iget-object v1, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 4
    .line 5
    iget-object v2, p0, LM8/i0$P$a;->E:LM8/u1;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, LM8/i0$P$a;-><init>(LM8/i0;LM8/u1;LQa/e;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LM8/i0$P$a;->C:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget-object v0, p0, LM8/i0$P$a;->C:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v11, v0

    .line 4
    check-cast v11, Lxc/N;

    .line 5
    .line 6
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, LM8/i0$P$a;->B:I

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LM8/i0$P$a;->y:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, LM8/i0;

    .line 20
    .line 21
    iget-object v0, p0, LM8/i0$P$a;->x:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Ljava/lang/String;

    .line 24
    .line 25
    iget-object v0, p0, LM8/i0$P$a;->w:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 28
    .line 29
    iget-object v0, p0, LM8/i0$P$a;->v:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, Landroid/app/Activity;

    .line 32
    .line 33
    iget-object v0, p0, LM8/i0$P$a;->u:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, LN8/i;

    .line 36
    .line 37
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-object p1

    .line 41
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p1

    .line 49
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 53
    .line 54
    invoke-static {p1}, LM8/i0;->T(LM8/i0;)LM8/c;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    sget-object v1, LM8/c;->s:LM8/c;

    .line 59
    .line 60
    if-eq p1, v1, :cond_13

    .line 61
    .line 62
    iget-object p1, p0, LM8/i0$P$a;->E:LM8/u1;

    .line 63
    .line 64
    invoke-static {p1}, LN8/j;->p(LM8/u1;)LN8/i;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    iget-object p1, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 69
    .line 70
    invoke-static {p1}, LM8/i0;->a0(LM8/i0;)Ljava/lang/ref/WeakReference;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Landroid/app/Activity;

    .line 81
    .line 82
    if-nez p1, :cond_2

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    :goto_0
    move-object v10, p1

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    :goto_1
    iget-object p1, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 88
    .line 89
    invoke-static {p1}, LM8/i0;->c0(LM8/i0;)Landroid/app/Activity;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    goto :goto_0

    .line 94
    :goto_2
    if-nez v10, :cond_4

    .line 95
    .line 96
    sget-object p1, LM8/T$l;->w:LM8/T$l;

    .line 97
    .line 98
    iget-object v0, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 99
    .line 100
    invoke-static {v0, p1}, LM8/i0;->P(LM8/i0;LM8/T;)V

    .line 101
    .line 102
    .line 103
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    return-object p1

    .line 108
    :cond_4
    iget-object p1, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 109
    .line 110
    invoke-static {p1}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    if-eqz v8, :cond_12

    .line 115
    .line 116
    invoke-virtual {v8}, Lcom/android/billingclient/api/a;->e()Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-nez p1, :cond_5

    .line 121
    .line 122
    goto/16 :goto_8

    .line 123
    .line 124
    :cond_5
    invoke-virtual {v5}, LN8/i;->h()Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-eqz p1, :cond_6

    .line 133
    .line 134
    sget-object p1, LM8/T$e;->w:LM8/T$e;

    .line 135
    .line 136
    iget-object v0, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 137
    .line 138
    invoke-static {v0, p1}, LM8/i0;->P(LM8/i0;LM8/T;)V

    .line 139
    .line 140
    .line 141
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    return-object p1

    .line 146
    :cond_6
    invoke-virtual {v5}, LN8/i;->h()Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    invoke-virtual {v5}, LN8/i;->j()LM8/L1;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    const/4 v3, 0x0

    .line 159
    if-eqz v1, :cond_7

    .line 160
    .line 161
    move v1, v2

    .line 162
    goto :goto_3

    .line 163
    :cond_7
    move v1, v3

    .line 164
    :goto_3
    invoke-static {p1, v1}, LN8/j;->f(IZ)Z

    .line 165
    .line 166
    .line 167
    move-result p1

    .line 168
    if-nez p1, :cond_8

    .line 169
    .line 170
    new-instance p1, LM8/T$d;

    .line 171
    .line 172
    const-string v0, "subscriptionProductReplacementParams requires exactly one target SKU"

    .line 173
    .line 174
    invoke-direct {p1, v0}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    iget-object v0, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 178
    .line 179
    invoke-static {v0, p1}, LM8/i0;->P(LM8/i0;LM8/T;)V

    .line 180
    .line 181
    .line 182
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    return-object p1

    .line 187
    :cond_8
    invoke-virtual {v5}, LN8/i;->f()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-virtual {v5}, LN8/i;->e()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-static {p1, v1}, LN8/j;->o(Ljava/lang/String;Ljava/lang/String;)I

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-le p1, v2, :cond_9

    .line 200
    .line 201
    new-instance p1, LM8/T$d;

    .line 202
    .line 203
    const-string v0, "purchaseToken and originalExternalTransactionId are mutually exclusive"

    .line 204
    .line 205
    invoke-direct {p1, v0}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    iget-object v0, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 209
    .line 210
    invoke-static {v0, p1}, LM8/i0;->P(LM8/i0;LM8/T;)V

    .line 211
    .line 212
    .line 213
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    return-object p1

    .line 218
    :cond_9
    invoke-virtual {v5}, LN8/i;->j()LM8/L1;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    if-eqz v1, :cond_a

    .line 223
    .line 224
    if-eq p1, v2, :cond_a

    .line 225
    .line 226
    new-instance p1, LM8/T$d;

    .line 227
    .line 228
    const-string v0, "subscriptionProductReplacementParams requires exactly one update source"

    .line 229
    .line 230
    invoke-direct {p1, v0}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    iget-object v0, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 234
    .line 235
    invoke-static {v0, p1}, LM8/i0;->P(LM8/i0;LM8/T;)V

    .line 236
    .line 237
    .line 238
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    return-object p1

    .line 243
    :cond_a
    invoke-virtual {v5}, LN8/i;->k()LM8/a1;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    sget-object v4, LM8/a1;->t:LM8/a1;

    .line 248
    .line 249
    if-ne v1, v4, :cond_b

    .line 250
    .line 251
    const-string v1, "subs"

    .line 252
    .line 253
    :goto_4
    move-object v7, v1

    .line 254
    move v1, v3

    .line 255
    goto :goto_5

    .line 256
    :cond_b
    const-string v1, "inapp"

    .line 257
    .line 258
    goto :goto_4

    .line 259
    :goto_5
    iget-object v3, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 260
    .line 261
    iput-object v11, p0, LM8/i0$P$a;->C:Ljava/lang/Object;

    .line 262
    .line 263
    iput-object v5, p0, LM8/i0$P$a;->u:Ljava/lang/Object;

    .line 264
    .line 265
    iput-object v10, p0, LM8/i0$P$a;->v:Ljava/lang/Object;

    .line 266
    .line 267
    iput-object v8, p0, LM8/i0$P$a;->w:Ljava/lang/Object;

    .line 268
    .line 269
    iput-object v7, p0, LM8/i0$P$a;->x:Ljava/lang/Object;

    .line 270
    .line 271
    iput-object v3, p0, LM8/i0$P$a;->y:Ljava/lang/Object;

    .line 272
    .line 273
    iput p1, p0, LM8/i0$P$a;->z:I

    .line 274
    .line 275
    iput v1, p0, LM8/i0$P$a;->A:I

    .line 276
    .line 277
    iput v2, p0, LM8/i0$P$a;->B:I

    .line 278
    .line 279
    new-instance v4, Lxc/o;

    .line 280
    .line 281
    invoke-static {p0}, LRa/b;->c(LQa/e;)LQa/e;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    invoke-direct {v4, p1, v2}, Lxc/o;-><init>(LQa/e;I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v4}, Lxc/o;->D()V

    .line 289
    .line 290
    .line 291
    new-instance p1, Lbb/D;

    .line 292
    .line 293
    invoke-direct {p1}, Lbb/D;-><init>()V

    .line 294
    .line 295
    .line 296
    new-instance v2, LM8/i0$P$a$d;

    .line 297
    .line 298
    invoke-direct {v2, p1, v3, v8}, LM8/i0$P$a$d;-><init>(Lbb/D;LM8/i0;Lcom/android/billingclient/api/a;)V

    .line 299
    .line 300
    .line 301
    invoke-static {v4, v2}, LN8/n;->a(Lxc/m;Lab/a;)LN8/m;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    new-instance v9, LM8/i0$P$a$c;

    .line 306
    .line 307
    invoke-direct {v9, v2}, LM8/i0$P$a$c;-><init>(LN8/m;)V

    .line 308
    .line 309
    .line 310
    iput-object v9, p1, Lbb/D;->q:Ljava/lang/Object;

    .line 311
    .line 312
    invoke-virtual {v5}, LN8/i;->h()Ljava/util/List;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    invoke-static {p1}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    invoke-static {v3, v8, p1, v7, v9}, LM8/i0;->j0(LM8/i0;Lcom/android/billingclient/api/a;Ljava/util/Set;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LM8/T;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    if-eqz p1, :cond_d

    .line 325
    .line 326
    sget-object v1, LM8/V;->a:LM8/V;

    .line 327
    .line 328
    invoke-virtual {p1}, LM8/T;->getMessage()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v5

    .line 332
    new-instance v6, Ljava/lang/StringBuilder;

    .line 333
    .line 334
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 335
    .line 336
    .line 337
    const-string v7, "requestPurchase rejected: "

    .line 338
    .line 339
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v5

    .line 349
    const-string v6, "OpenIapModule"

    .line 350
    .line 351
    invoke-virtual {v1, v5, v6}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    instance-of v1, p1, LM8/T$x;

    .line 355
    .line 356
    if-eqz v1, :cond_c

    .line 357
    .line 358
    invoke-static {v3, p1}, LM8/i0;->P(LM8/i0;LM8/T;)V

    .line 359
    .line 360
    .line 361
    :cond_c
    invoke-virtual {v2, p1}, LN8/m;->e(Ljava/lang/Throwable;)V

    .line 362
    .line 363
    .line 364
    goto :goto_7

    .line 365
    :cond_d
    invoke-interface {v4}, Lxc/m;->b()Z

    .line 366
    .line 367
    .line 368
    move-result p1

    .line 369
    if-nez p1, :cond_e

    .line 370
    .line 371
    invoke-static {v3, v8, v9}, LM8/i0;->L(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;)V

    .line 372
    .line 373
    .line 374
    goto :goto_7

    .line 375
    :cond_e
    invoke-virtual {v5}, LN8/i;->h()Ljava/util/List;

    .line 376
    .line 377
    .line 378
    move-result-object p1

    .line 379
    invoke-static {p1}, LNa/u;->c0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 380
    .line 381
    .line 382
    move-result-object v6

    .line 383
    new-instance p1, Ljava/util/ArrayList;

    .line 384
    .line 385
    const/16 v2, 0xa

    .line 386
    .line 387
    invoke-static {v6, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 388
    .line 389
    .line 390
    move-result v2

    .line 391
    invoke-direct {p1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 392
    .line 393
    .line 394
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 395
    .line 396
    .line 397
    move-result-object v2

    .line 398
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 399
    .line 400
    .line 401
    move-result v12

    .line 402
    if-eqz v12, :cond_f

    .line 403
    .line 404
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v12

    .line 408
    check-cast v12, Ljava/lang/String;

    .line 409
    .line 410
    invoke-static {}, Lcom/android/billingclient/api/j$b;->b()Lcom/android/billingclient/api/j$b$a;

    .line 411
    .line 412
    .line 413
    move-result-object v13

    .line 414
    invoke-virtual {v13, v12}, Lcom/android/billingclient/api/j$b$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/j$b$a;

    .line 415
    .line 416
    .line 417
    move-result-object v12

    .line 418
    invoke-virtual {v12, v7}, Lcom/android/billingclient/api/j$b$a;->c(Ljava/lang/String;)Lcom/android/billingclient/api/j$b$a;

    .line 419
    .line 420
    .line 421
    move-result-object v12

    .line 422
    invoke-virtual {v12}, Lcom/android/billingclient/api/j$b$a;->a()Lcom/android/billingclient/api/j$b;

    .line 423
    .line 424
    .line 425
    move-result-object v12

    .line 426
    invoke-interface {p1, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    goto :goto_6

    .line 430
    :cond_f
    invoke-static {}, Lcom/android/billingclient/api/j;->a()Lcom/android/billingclient/api/j$a;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    invoke-virtual {v2, p1}, Lcom/android/billingclient/api/j$a;->b(Ljava/util/List;)Lcom/android/billingclient/api/j$a;

    .line 435
    .line 436
    .line 437
    move-result-object p1

    .line 438
    invoke-virtual {p1}, Lcom/android/billingclient/api/j$a;->a()Lcom/android/billingclient/api/j;

    .line 439
    .line 440
    .line 441
    move-result-object p1

    .line 442
    const-string v2, "build(...)"

    .line 443
    .line 444
    invoke-static {p1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    new-instance v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 448
    .line 449
    invoke-direct {v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 450
    .line 451
    .line 452
    new-instance v1, LM8/i0$P$a$a;

    .line 453
    .line 454
    invoke-direct/range {v1 .. v11}, LM8/i0$P$a$a;-><init>(Ljava/util/concurrent/atomic/AtomicBoolean;LM8/i0;Lxc/m;LN8/i;Ljava/util/List;Ljava/lang/String;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;Lxc/N;)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {v8, p1, v1}, Lcom/android/billingclient/api/a;->h(Lcom/android/billingclient/api/j;Lx3/z;)V

    .line 458
    .line 459
    .line 460
    :goto_7
    invoke-virtual {v4}, Lxc/o;->w()Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object p1

    .line 464
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v1

    .line 468
    if-ne p1, v1, :cond_10

    .line 469
    .line 470
    invoke-static {p0}, LSa/h;->c(LQa/e;)V

    .line 471
    .line 472
    .line 473
    :cond_10
    if-ne p1, v0, :cond_11

    .line 474
    .line 475
    return-object v0

    .line 476
    :cond_11
    return-object p1

    .line 477
    :cond_12
    :goto_8
    sget-object p1, LM8/T$o;->w:LM8/T$o;

    .line 478
    .line 479
    iget-object v0, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 480
    .line 481
    invoke-static {v0, p1}, LM8/i0;->P(LM8/i0;LM8/T;)V

    .line 482
    .line 483
    .line 484
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 485
    .line 486
    .line 487
    move-result-object p1

    .line 488
    return-object p1

    .line 489
    :cond_13
    new-instance p1, LM8/T$f;

    .line 490
    .line 491
    const-string v0, "requestPurchase cannot run Alternative Billing Only automatically. Use the explicit deprecated sequence: check availability, show the information dialog, complete developer payment, create a reporting token, then report it from your backend."

    .line 492
    .line 493
    invoke-direct {p1, v0}, LM8/T$f;-><init>(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    iget-object v0, p0, LM8/i0$P$a;->D:LM8/i0;

    .line 497
    .line 498
    invoke-static {v0, p1}, LM8/i0;->P(LM8/i0;LM8/T;)V

    .line 499
    .line 500
    .line 501
    throw p1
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
    invoke-virtual {p0, p1, p2}, LM8/i0$P$a;->C(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
