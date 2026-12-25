.class public abstract LE/P;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method private static final a(LE/N;Landroidx/compose/ui/e;Lab/o;LG/m;II)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move/from16 v4, p4

    .line 6
    .line 7
    const v0, -0x62bc6cde

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p3

    .line 11
    .line 12
    invoke-interface {v2, v0}, LG/m;->j(I)LG/m;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    and-int/lit8 v2, p5, 0x1

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    or-int/lit8 v2, v4, 0x6

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v4, 0xe

    .line 24
    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    invoke-interface {v0, v1}, LG/m;->W(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v4

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v2, v4

    .line 39
    :goto_1
    and-int/lit8 v5, p5, 0x2

    .line 40
    .line 41
    if-eqz v5, :cond_4

    .line 42
    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 44
    .line 45
    :cond_3
    move-object/from16 v6, p1

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v6, v4, 0x70

    .line 49
    .line 50
    if-nez v6, :cond_3

    .line 51
    .line 52
    move-object/from16 v6, p1

    .line 53
    .line 54
    invoke-interface {v0, v6}, LG/m;->W(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    if-eqz v7, :cond_5

    .line 59
    .line 60
    const/16 v7, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v7, 0x10

    .line 64
    .line 65
    :goto_2
    or-int/2addr v2, v7

    .line 66
    :goto_3
    and-int/lit8 v7, p5, 0x4

    .line 67
    .line 68
    if-eqz v7, :cond_6

    .line 69
    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 71
    .line 72
    goto :goto_5

    .line 73
    :cond_6
    and-int/lit16 v7, v4, 0x380

    .line 74
    .line 75
    if-nez v7, :cond_8

    .line 76
    .line 77
    invoke-interface {v0, v3}, LG/m;->W(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    if-eqz v7, :cond_7

    .line 82
    .line 83
    const/16 v7, 0x100

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_7
    const/16 v7, 0x80

    .line 87
    .line 88
    :goto_4
    or-int/2addr v2, v7

    .line 89
    :cond_8
    :goto_5
    and-int/lit16 v7, v2, 0x2db

    .line 90
    .line 91
    xor-int/lit16 v7, v7, 0x92

    .line 92
    .line 93
    if-nez v7, :cond_a

    .line 94
    .line 95
    invoke-interface {v0}, LG/m;->k()Z

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-nez v7, :cond_9

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_9
    invoke-interface {v0}, LG/m;->M()V

    .line 103
    .line 104
    .line 105
    move-object v2, v6

    .line 106
    goto/16 :goto_d

    .line 107
    .line 108
    :cond_a
    :goto_6
    if-eqz v5, :cond_b

    .line 109
    .line 110
    sget-object v5, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 111
    .line 112
    goto :goto_7

    .line 113
    :cond_b
    move-object v5, v6

    .line 114
    :goto_7
    const v6, -0x384349

    .line 115
    .line 116
    .line 117
    invoke-interface {v0, v6}, LG/m;->B(I)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v0}, LG/m;->C()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    sget-object v7, LG/m;->a:LG/m$a;

    .line 125
    .line 126
    invoke-virtual {v7}, LG/m$a;->a()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    if-ne v6, v7, :cond_c

    .line 131
    .line 132
    new-instance v6, LE/A;

    .line 133
    .line 134
    invoke-direct {v6}, LE/A;-><init>()V

    .line 135
    .line 136
    .line 137
    invoke-interface {v0, v6}, LG/m;->u(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_c
    invoke-interface {v0}, LG/m;->V()V

    .line 141
    .line 142
    .line 143
    check-cast v6, LE/A;

    .line 144
    .line 145
    invoke-virtual {v6}, LE/A;->a()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    invoke-static {v1, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    const/4 v8, 0x0

    .line 154
    const/4 v9, 0x1

    .line 155
    if-nez v7, :cond_f

    .line 156
    .line 157
    invoke-virtual {v6, v1}, LE/A;->d(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v6}, LE/A;->b()Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    new-instance v10, Ljava/util/ArrayList;

    .line 165
    .line 166
    const/16 v11, 0xa

    .line 167
    .line 168
    invoke-static {v7, v11}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 169
    .line 170
    .line 171
    move-result v11

    .line 172
    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    :goto_8
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 180
    .line 181
    .line 182
    move-result v11

    .line 183
    if-eqz v11, :cond_d

    .line 184
    .line 185
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v11

    .line 189
    check-cast v11, LE/z;

    .line 190
    .line 191
    invoke-virtual {v11}, LE/z;->c()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v11

    .line 195
    invoke-static {v11}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    invoke-interface {v10, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    goto :goto_8

    .line 202
    :cond_d
    invoke-static {v10}, LNa/u;->W0(Ljava/util/Collection;)Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object v7

    .line 206
    invoke-interface {v7, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v10

    .line 210
    if-nez v10, :cond_e

    .line 211
    .line 212
    invoke-interface {v7, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    :cond_e
    invoke-virtual {v6}, LE/A;->b()Ljava/util/List;

    .line 216
    .line 217
    .line 218
    move-result-object v10

    .line 219
    invoke-interface {v10}, Ljava/util/List;->clear()V

    .line 220
    .line 221
    .line 222
    invoke-static {v7}, LNa/u;->g0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 223
    .line 224
    .line 225
    move-result-object v10

    .line 226
    invoke-virtual {v6}, LE/A;->b()Ljava/util/List;

    .line 227
    .line 228
    .line 229
    move-result-object v11

    .line 230
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 231
    .line 232
    .line 233
    move-result-object v10

    .line 234
    :goto_9
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 235
    .line 236
    .line 237
    move-result v12

    .line 238
    if-eqz v12, :cond_f

    .line 239
    .line 240
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v12

    .line 244
    invoke-static {v12}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    new-instance v12, LE/z;

    .line 248
    .line 249
    new-instance v13, LE/P$a;

    .line 250
    .line 251
    invoke-direct {v13, v8, v1, v7, v6}, LE/P$a;-><init>(LE/N;LE/N;Ljava/util/List;LE/A;)V

    .line 252
    .line 253
    .line 254
    const v14, -0x3abe2bc2

    .line 255
    .line 256
    .line 257
    invoke-static {v14, v9, v13}, LO/g;->c(IZLjava/lang/Object;)LO/b;

    .line 258
    .line 259
    .line 260
    move-result-object v13

    .line 261
    invoke-direct {v12, v8, v13}, LE/z;-><init>(Ljava/lang/Object;Lab/o;)V

    .line 262
    .line 263
    .line 264
    invoke-interface {v11, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    goto :goto_9

    .line 268
    :cond_f
    const v7, -0x76a43a57

    .line 269
    .line 270
    .line 271
    invoke-interface {v0, v7}, LG/m;->B(I)V

    .line 272
    .line 273
    .line 274
    sget-object v7, LT/d;->a:LT/d$a;

    .line 275
    .line 276
    invoke-virtual {v7}, LT/d$a;->n()LT/d;

    .line 277
    .line 278
    .line 279
    move-result-object v7

    .line 280
    const/4 v10, 0x0

    .line 281
    invoke-static {v7, v10, v0, v10}, Ly/f;->k(LT/d;ZLG/m;I)Lm0/s;

    .line 282
    .line 283
    .line 284
    move-result-object v7

    .line 285
    const v11, 0x520574f7

    .line 286
    .line 287
    .line 288
    invoke-interface {v0, v11}, LG/m;->B(I)V

    .line 289
    .line 290
    .line 291
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    .line 292
    .line 293
    .line 294
    move-result-object v11

    .line 295
    invoke-interface {v0, v11}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v11

    .line 299
    check-cast v11, LK0/d;

    .line 300
    .line 301
    invoke-static {}, Landroidx/compose/ui/platform/q0;->h()LG/W0;

    .line 302
    .line 303
    .line 304
    move-result-object v12

    .line 305
    invoke-interface {v0, v12}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v12

    .line 309
    check-cast v12, LK0/t;

    .line 310
    .line 311
    sget-object v13, Lo0/g;->k:Lo0/g$a;

    .line 312
    .line 313
    invoke-virtual {v13}, Lo0/g$a;->a()Lab/a;

    .line 314
    .line 315
    .line 316
    move-result-object v14

    .line 317
    invoke-static {v5}, Lm0/n;->a(Landroidx/compose/ui/e;)Lab/o;

    .line 318
    .line 319
    .line 320
    move-result-object v15

    .line 321
    invoke-interface {v0}, LG/m;->l()LG/d;

    .line 322
    .line 323
    .line 324
    move-result-object v16

    .line 325
    if-nez v16, :cond_10

    .line 326
    .line 327
    invoke-static {}, LG/h;->d()V

    .line 328
    .line 329
    .line 330
    :cond_10
    invoke-interface {v0}, LG/m;->J()V

    .line 331
    .line 332
    .line 333
    invoke-interface {v0}, LG/m;->g()Z

    .line 334
    .line 335
    .line 336
    move-result v16

    .line 337
    if-eqz v16, :cond_11

    .line 338
    .line 339
    invoke-interface {v0, v14}, LG/m;->b(Lab/a;)V

    .line 340
    .line 341
    .line 342
    goto :goto_a

    .line 343
    :cond_11
    invoke-interface {v0}, LG/m;->t()V

    .line 344
    .line 345
    .line 346
    :goto_a
    invoke-interface {v0}, LG/m;->K()V

    .line 347
    .line 348
    .line 349
    invoke-static {v0}, LG/g2;->a(LG/m;)LG/m;

    .line 350
    .line 351
    .line 352
    move-result-object v14

    .line 353
    invoke-virtual {v13}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    .line 354
    .line 355
    .line 356
    move-result-object v9

    .line 357
    invoke-static {v14, v7, v9}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v13}, Lo0/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 361
    .line 362
    .line 363
    move-result-object v7

    .line 364
    invoke-static {v14, v11, v7}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v13}, Lo0/g$a;->d()Lkotlin/jvm/functions/Function2;

    .line 368
    .line 369
    .line 370
    move-result-object v7

    .line 371
    invoke-static {v14, v12, v7}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 372
    .line 373
    .line 374
    invoke-interface {v0}, LG/m;->d()V

    .line 375
    .line 376
    .line 377
    invoke-static {v0}, LG/y1;->b(LG/m;)LG/m;

    .line 378
    .line 379
    .line 380
    move-result-object v7

    .line 381
    invoke-static {v7}, LG/y1;->a(LG/m;)LG/y1;

    .line 382
    .line 383
    .line 384
    move-result-object v7

    .line 385
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 386
    .line 387
    .line 388
    move-result-object v9

    .line 389
    invoke-interface {v15, v7, v0, v9}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    const v7, 0x7ab4aae9

    .line 393
    .line 394
    .line 395
    invoke-interface {v0, v7}, LG/m;->B(I)V

    .line 396
    .line 397
    .line 398
    const v7, -0x4ab8dd79

    .line 399
    .line 400
    .line 401
    invoke-interface {v0, v7}, LG/m;->B(I)V

    .line 402
    .line 403
    .line 404
    sget-object v7, Ly/k;->a:Ly/k;

    .line 405
    .line 406
    const v7, -0x3e99d3bf

    .line 407
    .line 408
    .line 409
    invoke-interface {v0, v7}, LG/m;->B(I)V

    .line 410
    .line 411
    .line 412
    invoke-static {v0, v10}, LG/h;->c(LG/m;I)LG/Y0;

    .line 413
    .line 414
    .line 415
    move-result-object v7

    .line 416
    invoke-virtual {v6, v7}, LE/A;->e(LG/Y0;)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v6}, LE/A;->b()Ljava/util/List;

    .line 420
    .line 421
    .line 422
    move-result-object v6

    .line 423
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 424
    .line 425
    .line 426
    move-result v7

    .line 427
    add-int/lit8 v7, v7, -0x1

    .line 428
    .line 429
    if-ltz v7, :cond_13

    .line 430
    .line 431
    :goto_b
    add-int/lit8 v9, v10, 0x1

    .line 432
    .line 433
    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v10

    .line 437
    check-cast v10, LE/z;

    .line 438
    .line 439
    invoke-virtual {v10}, LE/z;->a()Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v11

    .line 443
    invoke-static {v11}, Landroid/support/v4/media/session/b;->a(Ljava/lang/Object;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v10}, LE/z;->b()Lab/o;

    .line 447
    .line 448
    .line 449
    move-result-object v10

    .line 450
    const v11, -0xc6ead39

    .line 451
    .line 452
    .line 453
    invoke-interface {v0, v11, v8}, LG/m;->I(ILjava/lang/Object;)V

    .line 454
    .line 455
    .line 456
    new-instance v11, LE/P$b;

    .line 457
    .line 458
    invoke-direct {v11, v3, v8, v2}, LE/P$b;-><init>(Lab/o;LE/N;I)V

    .line 459
    .line 460
    .line 461
    const v12, -0x30deb414

    .line 462
    .line 463
    .line 464
    const/4 v13, 0x1

    .line 465
    invoke-static {v0, v12, v13, v11}, LO/g;->b(LG/m;IZLjava/lang/Object;)LO/b;

    .line 466
    .line 467
    .line 468
    move-result-object v11

    .line 469
    const/4 v12, 0x6

    .line 470
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 471
    .line 472
    .line 473
    move-result-object v12

    .line 474
    invoke-interface {v10, v11, v0, v12}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    invoke-interface {v0}, LG/m;->U()V

    .line 478
    .line 479
    .line 480
    if-le v9, v7, :cond_12

    .line 481
    .line 482
    goto :goto_c

    .line 483
    :cond_12
    move v10, v9

    .line 484
    goto :goto_b

    .line 485
    :cond_13
    :goto_c
    invoke-interface {v0}, LG/m;->V()V

    .line 486
    .line 487
    .line 488
    invoke-interface {v0}, LG/m;->V()V

    .line 489
    .line 490
    .line 491
    invoke-interface {v0}, LG/m;->V()V

    .line 492
    .line 493
    .line 494
    invoke-interface {v0}, LG/m;->w()V

    .line 495
    .line 496
    .line 497
    invoke-interface {v0}, LG/m;->V()V

    .line 498
    .line 499
    .line 500
    invoke-interface {v0}, LG/m;->V()V

    .line 501
    .line 502
    .line 503
    move-object v2, v5

    .line 504
    :goto_d
    invoke-interface {v0}, LG/m;->m()LG/w1;

    .line 505
    .line 506
    .line 507
    move-result-object v6

    .line 508
    if-nez v6, :cond_14

    .line 509
    .line 510
    return-void

    .line 511
    :cond_14
    new-instance v0, LE/P$c;

    .line 512
    .line 513
    move/from16 v5, p5

    .line 514
    .line 515
    invoke-direct/range {v0 .. v5}, LE/P$c;-><init>(LE/N;Landroidx/compose/ui/e;Lab/o;II)V

    .line 516
    .line 517
    .line 518
    invoke-interface {v6, v0}, LG/w1;->a(Lkotlin/jvm/functions/Function2;)V

    .line 519
    .line 520
    .line 521
    return-void
.end method

.method public static final b(LE/Q;Landroidx/compose/ui/e;Lab/o;LG/m;II)V
    .locals 7

    .line 1
    const-string v0, "hostState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x61053356

    .line 7
    .line 8
    .line 9
    invoke-interface {p3, v0}, LG/m;->j(I)LG/m;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    and-int/lit8 p3, p5, 0x1

    .line 14
    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    or-int/lit8 p3, p4, 0x6

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    and-int/lit8 p3, p4, 0xe

    .line 21
    .line 22
    if-nez p3, :cond_2

    .line 23
    .line 24
    invoke-interface {v4, p0}, LG/m;->W(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    if-eqz p3, :cond_1

    .line 29
    .line 30
    const/4 p3, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p3, 0x2

    .line 33
    :goto_0
    or-int/2addr p3, p4

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move p3, p4

    .line 36
    :goto_1
    and-int/lit8 v0, p5, 0x2

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    or-int/lit8 p3, p3, 0x30

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_3
    and-int/lit8 v1, p4, 0x70

    .line 44
    .line 45
    if-nez v1, :cond_5

    .line 46
    .line 47
    invoke-interface {v4, p1}, LG/m;->W(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    const/16 v1, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v1, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr p3, v1

    .line 59
    :cond_5
    :goto_3
    and-int/lit16 v1, p4, 0x380

    .line 60
    .line 61
    if-nez v1, :cond_7

    .line 62
    .line 63
    and-int/lit8 v1, p5, 0x4

    .line 64
    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    invoke-interface {v4, p2}, LG/m;->W(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_6

    .line 72
    .line 73
    const/16 v1, 0x100

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_6
    const/16 v1, 0x80

    .line 77
    .line 78
    :goto_4
    or-int/2addr p3, v1

    .line 79
    :cond_7
    and-int/lit16 v1, p3, 0x2db

    .line 80
    .line 81
    xor-int/lit16 v1, v1, 0x92

    .line 82
    .line 83
    if-nez v1, :cond_9

    .line 84
    .line 85
    invoke-interface {v4}, LG/m;->k()Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-nez v1, :cond_8

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_8
    invoke-interface {v4}, LG/m;->M()V

    .line 93
    .line 94
    .line 95
    move-object p3, p2

    .line 96
    move-object p2, p1

    .line 97
    goto :goto_9

    .line 98
    :cond_9
    :goto_5
    and-int/lit8 v1, p4, 0x1

    .line 99
    .line 100
    if-eqz v1, :cond_c

    .line 101
    .line 102
    invoke-interface {v4}, LG/m;->O()Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_a

    .line 107
    .line 108
    goto :goto_7

    .line 109
    :cond_a
    invoke-interface {v4}, LG/m;->i()V

    .line 110
    .line 111
    .line 112
    and-int/lit8 v0, p5, 0x4

    .line 113
    .line 114
    if-eqz v0, :cond_b

    .line 115
    .line 116
    and-int/lit16 p3, p3, -0x381

    .line 117
    .line 118
    :cond_b
    :goto_6
    move-object v2, p1

    .line 119
    move-object v3, p2

    .line 120
    goto :goto_8

    .line 121
    :cond_c
    :goto_7
    invoke-interface {v4}, LG/m;->H()V

    .line 122
    .line 123
    .line 124
    if-eqz v0, :cond_d

    .line 125
    .line 126
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 127
    .line 128
    :cond_d
    and-int/lit8 v0, p5, 0x4

    .line 129
    .line 130
    if-eqz v0, :cond_e

    .line 131
    .line 132
    sget-object p2, LE/h;->a:LE/h;

    .line 133
    .line 134
    invoke-virtual {p2}, LE/h;->a()Lab/o;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    and-int/lit16 p3, p3, -0x381

    .line 139
    .line 140
    :cond_e
    invoke-interface {v4}, LG/m;->x()V

    .line 141
    .line 142
    .line 143
    goto :goto_6

    .line 144
    :goto_8
    invoke-virtual {p0}, LE/Q;->a()LE/N;

    .line 145
    .line 146
    .line 147
    invoke-static {}, Landroidx/compose/ui/platform/q0;->c()LG/W0;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-interface {v4, p1}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    check-cast p1, Landroidx/compose/ui/platform/i;

    .line 156
    .line 157
    new-instance p2, LE/P$d;

    .line 158
    .line 159
    const/4 v0, 0x0

    .line 160
    invoke-direct {p2, v0, p1, v0}, LE/P$d;-><init>(LE/N;Landroidx/compose/ui/platform/i;LQa/e;)V

    .line 161
    .line 162
    .line 163
    const/4 p1, 0x0

    .line 164
    invoke-static {v0, p2, v4, p1}, LG/b0;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, LE/Q;->a()LE/N;

    .line 168
    .line 169
    .line 170
    and-int/lit16 v5, p3, 0x3f0

    .line 171
    .line 172
    const/4 v6, 0x0

    .line 173
    const/4 v1, 0x0

    .line 174
    invoke-static/range {v1 .. v6}, LE/P;->a(LE/N;Landroidx/compose/ui/e;Lab/o;LG/m;II)V

    .line 175
    .line 176
    .line 177
    move-object p2, v2

    .line 178
    move-object p3, v3

    .line 179
    :goto_9
    invoke-interface {v4}, LG/m;->m()LG/w1;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    if-nez v0, :cond_f

    .line 184
    .line 185
    return-void

    .line 186
    :cond_f
    move-object p1, p0

    .line 187
    new-instance p0, LE/P$e;

    .line 188
    .line 189
    invoke-direct/range {p0 .. p5}, LE/P$e;-><init>(LE/Q;Landroidx/compose/ui/e;Lab/o;II)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v0, p0}, LG/w1;->a(Lkotlin/jvm/functions/Function2;)V

    .line 193
    .line 194
    .line 195
    return-void
.end method

.method public static final synthetic c(LE/N;Landroidx/compose/ui/e;Lab/o;LG/m;II)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LE/P;->a(LE/N;Landroidx/compose/ui/e;Lab/o;LG/m;II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d(Ls/i;ZLab/a;LG/m;II)LG/c2;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LE/P;->f(Ls/i;ZLab/a;LG/m;II)LG/c2;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Ls/i;ZLG/m;I)LG/c2;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LE/P;->g(Ls/i;ZLG/m;I)LG/c2;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final f(Ls/i;ZLab/a;LG/m;II)LG/c2;
    .locals 6

    .line 1
    const v0, -0x2b9eb07c

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    and-int/lit8 p5, p5, 0x4

    .line 8
    .line 9
    if-eqz p5, :cond_0

    .line 10
    .line 11
    sget-object p2, LE/P$f;->r:LE/P$f;

    .line 12
    .line 13
    :cond_0
    move-object v4, p2

    .line 14
    const p2, -0x384349

    .line 15
    .line 16
    .line 17
    invoke-interface {p3, p2}, LG/m;->B(I)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p3}, LG/m;->C()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    sget-object p5, LG/m;->a:LG/m$a;

    .line 25
    .line 26
    invoke-virtual {p5}, LG/m$a;->a()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p5

    .line 30
    if-ne p2, p5, :cond_2

    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    const/high16 p5, 0x3f800000    # 1.0f

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move p5, p2

    .line 39
    :goto_0
    const/4 v0, 0x2

    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-static {p5, p2, v0, v1}, Ls/c;->b(FFILjava/lang/Object;)Ls/b;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-interface {p3, p2}, LG/m;->u(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    invoke-interface {p3}, LG/m;->V()V

    .line 49
    .line 50
    .line 51
    move-object v1, p2

    .line 52
    check-cast v1, Ls/b;

    .line 53
    .line 54
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    new-instance v0, LE/P$g;

    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    move-object v3, p0

    .line 62
    move v2, p1

    .line 63
    invoke-direct/range {v0 .. v5}, LE/P$g;-><init>(Ls/b;ZLs/i;Lab/a;LQa/e;)V

    .line 64
    .line 65
    .line 66
    shr-int/lit8 p0, p4, 0x3

    .line 67
    .line 68
    and-int/lit8 p0, p0, 0xe

    .line 69
    .line 70
    invoke-static {p2, v0, p3, p0}, LG/b0;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ls/b;->g()LG/c2;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-interface {p3}, LG/m;->V()V

    .line 78
    .line 79
    .line 80
    return-object p0
.end method

.method private static final g(Ls/i;ZLG/m;I)LG/c2;
    .locals 4

    .line 1
    const v0, -0x28d189f0

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, LG/m;->B(I)V

    .line 5
    .line 6
    .line 7
    const v0, -0x384349

    .line 8
    .line 9
    .line 10
    invoke-interface {p2, v0}, LG/m;->B(I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p2}, LG/m;->C()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, LG/m;->a:LG/m$a;

    .line 18
    .line 19
    invoke-virtual {v1}, LG/m$a;->a()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x0

    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    const/high16 v0, 0x3f800000    # 1.0f

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const v0, 0x3f4ccccd    # 0.8f

    .line 32
    .line 33
    .line 34
    :goto_0
    const/4 v1, 0x0

    .line 35
    const/4 v3, 0x2

    .line 36
    invoke-static {v0, v1, v3, v2}, Ls/c;->b(FFILjava/lang/Object;)Ls/b;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {p2, v0}, LG/m;->u(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-interface {p2}, LG/m;->V()V

    .line 44
    .line 45
    .line 46
    check-cast v0, Ls/b;

    .line 47
    .line 48
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    new-instance v3, LE/P$h;

    .line 53
    .line 54
    invoke-direct {v3, v0, p1, p0, v2}, LE/P$h;-><init>(Ls/b;ZLs/i;LQa/e;)V

    .line 55
    .line 56
    .line 57
    shr-int/lit8 p0, p3, 0x3

    .line 58
    .line 59
    and-int/lit8 p0, p0, 0xe

    .line 60
    .line 61
    invoke-static {v1, v3, p2, p0}, LG/b0;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Ls/b;->g()LG/c2;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-interface {p2}, LG/m;->V()V

    .line 69
    .line 70
    .line 71
    return-object p0
.end method
