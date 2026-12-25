.class final LM8/i0$u$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$u;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:LM8/i0;

.field final synthetic B:Ljava/util/List;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:Ljava/lang/Object;

.field x:Ljava/lang/Object;

.field y:Ljava/lang/Object;

.field z:I


# direct methods
.method constructor <init>(LM8/i0;Ljava/util/List;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$u$a;->A:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$u$a;->B:Ljava/util/List;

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


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance p1, LM8/i0$u$a;

    .line 2
    .line 3
    iget-object v0, p0, LM8/i0$u$a;->A:LM8/i0;

    .line 4
    .line 5
    iget-object v1, p0, LM8/i0$u$a;->B:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, LM8/i0$u$a;-><init>(LM8/i0;Ljava/util/List;LQa/e;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 37

    .line 1
    move-object/from16 v4, p0

    .line 2
    .line 3
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v7

    .line 7
    iget v0, v4, LM8/i0$u$a;->z:I

    .line 8
    .line 9
    const-string v8, "subs"

    .line 10
    .line 11
    const/4 v9, 0x2

    .line 12
    const/4 v1, 0x1

    .line 13
    const/16 v10, 0xa

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    if-ne v0, v9, :cond_0

    .line 20
    .line 21
    iget-object v0, v4, LM8/i0$u$a;->y:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Ljava/util/List;

    .line 24
    .line 25
    iget-object v0, v4, LM8/i0$u$a;->x:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v1, v0

    .line 28
    check-cast v1, Ljava/util/List;

    .line 29
    .line 30
    iget-object v0, v4, LM8/i0$u$a;->w:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Ljava/util/List;

    .line 33
    .line 34
    iget-object v0, v4, LM8/i0$u$a;->v:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Ljava/util/List;

    .line 37
    .line 38
    iget-object v0, v4, LM8/i0$u$a;->u:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 41
    .line 42
    :try_start_0
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LM8/T$x; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto/16 :goto_8

    .line 46
    .line 47
    :catch_0
    move-exception v0

    .line 48
    goto/16 :goto_a

    .line 49
    .line 50
    :catch_1
    move-exception v0

    .line 51
    goto/16 :goto_b

    .line 52
    .line 53
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0

    .line 61
    :cond_1
    iget-object v0, v4, LM8/i0$u$a;->u:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 64
    .line 65
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    move-object/from16 v1, p1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, v4, LM8/i0$u$a;->A:LM8/i0;

    .line 75
    .line 76
    invoke-static {v0}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_19

    .line 81
    .line 82
    iget-object v2, v4, LM8/i0$u$a;->A:LM8/i0;

    .line 83
    .line 84
    invoke-static {v2}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    iput-object v0, v4, LM8/i0$u$a;->u:Ljava/lang/Object;

    .line 89
    .line 90
    iput v1, v4, LM8/i0$u$a;->z:I

    .line 91
    .line 92
    move-object v1, v2

    .line 93
    const-string v2, "subs"

    .line 94
    .line 95
    const/4 v3, 0x0

    .line 96
    const/16 v5, 0x8

    .line 97
    .line 98
    const/4 v6, 0x0

    .line 99
    invoke-static/range {v0 .. v6}, LN8/r;->i(Lcom/android/billingclient/api/a;LN8/h;Ljava/lang/String;ZLQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-ne v1, v7, :cond_3

    .line 104
    .line 105
    goto/16 :goto_7

    .line 106
    .line 107
    :cond_3
    :goto_0
    check-cast v1, Ljava/lang/Iterable;

    .line 108
    .line 109
    new-instance v2, Ljava/util/ArrayList;

    .line 110
    .line 111
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 112
    .line 113
    .line 114
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    :cond_4
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    if-eqz v3, :cond_5

    .line 123
    .line 124
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    instance-of v5, v3, LM8/i1;

    .line 129
    .line 130
    if-eqz v5, :cond_4

    .line 131
    .line 132
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_5
    new-instance v1, Ljava/util/ArrayList;

    .line 137
    .line 138
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    :cond_6
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-eqz v3, :cond_7

    .line 150
    .line 151
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    move-object v5, v3

    .line 156
    check-cast v5, LM8/i1;

    .line 157
    .line 158
    invoke-virtual {v5}, LM8/i1;->j()LM8/m1;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    sget-object v6, LM8/m1;->t:LM8/m1;

    .line 163
    .line 164
    if-ne v5, v6, :cond_6

    .line 165
    .line 166
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_7
    iget-object v2, v4, LM8/i0$u$a;->B:Ljava/util/List;

    .line 171
    .line 172
    if-nez v2, :cond_8

    .line 173
    .line 174
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    :cond_8
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-eqz v3, :cond_9

    .line 183
    .line 184
    move-object v6, v1

    .line 185
    goto :goto_4

    .line 186
    :cond_9
    new-instance v3, Ljava/util/ArrayList;

    .line 187
    .line 188
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 189
    .line 190
    .line 191
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    :cond_a
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 196
    .line 197
    .line 198
    move-result v6

    .line 199
    if-eqz v6, :cond_e

    .line 200
    .line 201
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    move-object v11, v6

    .line 206
    check-cast v11, LM8/i1;

    .line 207
    .line 208
    invoke-virtual {v11}, LM8/i1;->b()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v12

    .line 212
    invoke-static {v12}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 213
    .line 214
    .line 215
    move-result-object v12

    .line 216
    invoke-virtual {v11}, LM8/i1;->h()Ljava/util/List;

    .line 217
    .line 218
    .line 219
    move-result-object v11

    .line 220
    if-nez v11, :cond_b

    .line 221
    .line 222
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 223
    .line 224
    .line 225
    move-result-object v11

    .line 226
    :cond_b
    invoke-static {v12, v11}, LNa/u;->F0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 227
    .line 228
    .line 229
    move-result-object v11

    .line 230
    if-eqz v11, :cond_c

    .line 231
    .line 232
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    .line 233
    .line 234
    .line 235
    move-result v12

    .line 236
    if-eqz v12, :cond_c

    .line 237
    .line 238
    goto :goto_3

    .line 239
    :cond_c
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 240
    .line 241
    .line 242
    move-result-object v11

    .line 243
    :cond_d
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 244
    .line 245
    .line 246
    move-result v12

    .line 247
    if-eqz v12, :cond_a

    .line 248
    .line 249
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v12

    .line 253
    check-cast v12, Ljava/lang/String;

    .line 254
    .line 255
    invoke-interface {v2, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v12

    .line 259
    if-eqz v12, :cond_d

    .line 260
    .line 261
    invoke-interface {v3, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    goto :goto_3

    .line 265
    :cond_e
    move-object v6, v3

    .line 266
    :goto_4
    new-instance v3, Ljava/util/ArrayList;

    .line 267
    .line 268
    invoke-static {v6, v10}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 269
    .line 270
    .line 271
    move-result v5

    .line 272
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 273
    .line 274
    .line 275
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 276
    .line 277
    .line 278
    move-result-object v5

    .line 279
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 280
    .line 281
    .line 282
    move-result v11

    .line 283
    if-eqz v11, :cond_f

    .line 284
    .line 285
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v11

    .line 289
    check-cast v11, LM8/i1;

    .line 290
    .line 291
    invoke-virtual {v11}, LM8/i1;->b()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v11

    .line 295
    invoke-interface {v3, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    goto :goto_5

    .line 299
    :cond_f
    invoke-static {v3}, LNa/u;->c0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    iget-object v5, v4, LM8/i0$u$a;->A:LM8/i0;

    .line 304
    .line 305
    move-object v11, v3

    .line 306
    new-instance v3, Ljava/util/ArrayList;

    .line 307
    .line 308
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 309
    .line 310
    .line 311
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 312
    .line 313
    .line 314
    move-result-object v11

    .line 315
    :cond_10
    :goto_6
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 316
    .line 317
    .line 318
    move-result v12

    .line 319
    if-eqz v12, :cond_11

    .line 320
    .line 321
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v12

    .line 325
    move-object v13, v12

    .line 326
    check-cast v13, Ljava/lang/String;

    .line 327
    .line 328
    invoke-static {v5}, LM8/i0;->f0(LM8/i0;)LN8/v;

    .line 329
    .line 330
    .line 331
    move-result-object v14

    .line 332
    invoke-virtual {v14, v13, v8}, LN8/v;->f(Ljava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/i;

    .line 333
    .line 334
    .line 335
    move-result-object v13

    .line 336
    if-nez v13, :cond_10

    .line 337
    .line 338
    invoke-interface {v3, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    goto :goto_6

    .line 342
    :cond_11
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 343
    .line 344
    .line 345
    move-result v5

    .line 346
    if-nez v5, :cond_13

    .line 347
    .line 348
    :try_start_1
    iget-object v5, v4, LM8/i0$u$a;->A:LM8/i0;

    .line 349
    .line 350
    invoke-static {v5}, LM8/i0;->f0(LM8/i0;)LN8/v;

    .line 351
    .line 352
    .line 353
    move-result-object v5

    .line 354
    iget-object v11, v4, LM8/i0$u$a;->A:LM8/i0;

    .line 355
    .line 356
    invoke-static {v11}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 357
    .line 358
    .line 359
    move-result-object v11

    .line 360
    const-string v12, "subs"

    .line 361
    .line 362
    invoke-static {v0}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v13

    .line 366
    iput-object v13, v4, LM8/i0$u$a;->u:Ljava/lang/Object;

    .line 367
    .line 368
    invoke-static {v1}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v1

    .line 372
    iput-object v1, v4, LM8/i0$u$a;->v:Ljava/lang/Object;

    .line 373
    .line 374
    invoke-static {v2}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    iput-object v1, v4, LM8/i0$u$a;->w:Ljava/lang/Object;

    .line 379
    .line 380
    iput-object v6, v4, LM8/i0$u$a;->x:Ljava/lang/Object;

    .line 381
    .line 382
    invoke-static {v3}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    iput-object v1, v4, LM8/i0$u$a;->y:Ljava/lang/Object;

    .line 387
    .line 388
    iput v9, v4, LM8/i0$u$a;->z:I
    :try_end_1
    .catch LM8/T$x; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_4

    .line 389
    .line 390
    move-object v1, v5

    .line 391
    move-object v2, v11

    .line 392
    move-object v5, v4

    .line 393
    move-object v4, v12

    .line 394
    :try_start_2
    invoke-static/range {v0 .. v5}, LN8/r;->f(Lcom/android/billingclient/api/a;LN8/v;LN8/h;Ljava/util/List;Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v0
    :try_end_2
    .catch LM8/T$x; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 398
    move-object v4, v5

    .line 399
    if-ne v0, v7, :cond_12

    .line 400
    .line 401
    :goto_7
    return-object v7

    .line 402
    :cond_12
    move-object v1, v6

    .line 403
    :goto_8
    move-object v6, v1

    .line 404
    goto :goto_c

    .line 405
    :catch_2
    move-exception v0

    .line 406
    move-object v4, v5

    .line 407
    :goto_9
    move-object v1, v6

    .line 408
    goto :goto_a

    .line 409
    :catch_3
    move-exception v0

    .line 410
    move-object v4, v5

    .line 411
    goto :goto_b

    .line 412
    :catch_4
    move-exception v0

    .line 413
    goto :goto_9

    .line 414
    :goto_a
    sget-object v2, LM8/V;->a:LM8/V;

    .line 415
    .line 416
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v0

    .line 420
    new-instance v3, Ljava/lang/StringBuilder;

    .line 421
    .line 422
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 423
    .line 424
    .line 425
    const-string v5, "Failed to query ProductDetails for missing products: "

    .line 426
    .line 427
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    const-string v3, "OpenIapModule"

    .line 438
    .line 439
    invoke-virtual {v2, v0, v3}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    goto :goto_8

    .line 443
    :goto_b
    throw v0

    .line 444
    :cond_13
    :goto_c
    iget-object v0, v4, LM8/i0$u$a;->A:LM8/i0;

    .line 445
    .line 446
    new-instance v1, Ljava/util/ArrayList;

    .line 447
    .line 448
    invoke-static {v6, v10}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 453
    .line 454
    .line 455
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    :goto_d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 460
    .line 461
    .line 462
    move-result v3

    .line 463
    if-eqz v3, :cond_18

    .line 464
    .line 465
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v3

    .line 469
    move-object v11, v3

    .line 470
    check-cast v11, LM8/i1;

    .line 471
    .line 472
    invoke-static {v0}, LM8/i0;->f0(LM8/i0;)LN8/v;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    invoke-virtual {v11}, LM8/i1;->b()Ljava/lang/String;

    .line 477
    .line 478
    .line 479
    move-result-object v5

    .line 480
    invoke-virtual {v3, v5, v8}, LN8/v;->f(Ljava/lang/String;Ljava/lang/String;)Lcom/android/billingclient/api/i;

    .line 481
    .line 482
    .line 483
    move-result-object v3

    .line 484
    const/4 v5, 0x0

    .line 485
    if-eqz v3, :cond_14

    .line 486
    .line 487
    invoke-virtual {v3}, Lcom/android/billingclient/api/i;->g()Ljava/util/List;

    .line 488
    .line 489
    .line 490
    move-result-object v3

    .line 491
    goto :goto_e

    .line 492
    :cond_14
    move-object v3, v5

    .line 493
    :goto_e
    if-nez v3, :cond_15

    .line 494
    .line 495
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 496
    .line 497
    .line 498
    move-result-object v3

    .line 499
    :cond_15
    new-instance v6, Ljava/util/ArrayList;

    .line 500
    .line 501
    invoke-static {v3, v10}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 502
    .line 503
    .line 504
    move-result v7

    .line 505
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 506
    .line 507
    .line 508
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 509
    .line 510
    .line 511
    move-result-object v3

    .line 512
    :goto_f
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 513
    .line 514
    .line 515
    move-result v7

    .line 516
    if-eqz v7, :cond_16

    .line 517
    .line 518
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object v7

    .line 522
    check-cast v7, Lcom/android/billingclient/api/i$e;

    .line 523
    .line 524
    new-instance v9, LN8/x;

    .line 525
    .line 526
    invoke-virtual {v7}, Lcom/android/billingclient/api/i$e;->e()Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v12

    .line 530
    invoke-virtual {v7}, Lcom/android/billingclient/api/i$e;->a()Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v7

    .line 534
    invoke-direct {v9, v12, v7}, LN8/x;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 535
    .line 536
    .line 537
    invoke-interface {v6, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 538
    .line 539
    .line 540
    goto :goto_f

    .line 541
    :cond_16
    invoke-static {v6, v5}, LN8/r;->l(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v13

    .line 545
    if-eqz v13, :cond_17

    .line 546
    .line 547
    invoke-virtual {v11}, LM8/i1;->g()Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v3

    .line 551
    if-nez v3, :cond_17

    .line 552
    .line 553
    const v35, 0x3ffffd

    .line 554
    .line 555
    .line 556
    const/16 v36, 0x0

    .line 557
    .line 558
    const/4 v12, 0x0

    .line 559
    const/4 v14, 0x0

    .line 560
    const/4 v15, 0x0

    .line 561
    const/16 v16, 0x0

    .line 562
    .line 563
    const/16 v17, 0x0

    .line 564
    .line 565
    const/16 v18, 0x0

    .line 566
    .line 567
    const/16 v19, 0x0

    .line 568
    .line 569
    const/16 v20, 0x0

    .line 570
    .line 571
    const/16 v21, 0x0

    .line 572
    .line 573
    const/16 v22, 0x0

    .line 574
    .line 575
    const/16 v23, 0x0

    .line 576
    .line 577
    const/16 v24, 0x0

    .line 578
    .line 579
    const/16 v25, 0x0

    .line 580
    .line 581
    const/16 v26, 0x0

    .line 582
    .line 583
    const/16 v27, 0x0

    .line 584
    .line 585
    const/16 v28, 0x0

    .line 586
    .line 587
    const/16 v29, 0x0

    .line 588
    .line 589
    const/16 v30, 0x0

    .line 590
    .line 591
    const/16 v31, 0x0

    .line 592
    .line 593
    const-wide/16 v32, 0x0

    .line 594
    .line 595
    const/16 v34, 0x0

    .line 596
    .line 597
    invoke-static/range {v11 .. v36}, LM8/i1;->e(LM8/i1;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM8/R0;LM8/F;Ljava/lang/String;LM8/m1;Ljava/lang/String;ILjava/lang/String;LM8/G;DLjava/lang/String;ILjava/lang/Object;)LM8/i1;

    .line 598
    .line 599
    .line 600
    move-result-object v3

    .line 601
    invoke-static {v3}, LP8/b;->b(LM8/i1;)LM8/a;

    .line 602
    .line 603
    .line 604
    move-result-object v3

    .line 605
    goto :goto_10

    .line 606
    :cond_17
    invoke-static {v11}, LP8/b;->b(LM8/i1;)LM8/a;

    .line 607
    .line 608
    .line 609
    move-result-object v3

    .line 610
    :goto_10
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 611
    .line 612
    .line 613
    goto/16 :goto_d

    .line 614
    .line 615
    :cond_18
    return-object v1

    .line 616
    :cond_19
    sget-object v0, LM8/T$o;->w:LM8/T$o;

    .line 617
    .line 618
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
    invoke-virtual {p0, p1, p2}, LM8/i0$u$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LM8/i0$u$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$u$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$u$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
