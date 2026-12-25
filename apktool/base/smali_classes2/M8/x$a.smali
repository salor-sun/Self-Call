.class public final LM8/x$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM8/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM8/x$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)LM8/x;
    .locals 3

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sparse-switch v0, :sswitch_data_0

    .line 11
    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :sswitch_0
    const-string v0, "BillingResponseJsonParseError"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    sget-object p1, LM8/x;->J:LM8/x;

    .line 24
    .line 25
    return-object p1

    .line 26
    :sswitch_1
    const-string v0, "IapNotAvailable"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    sget-object p1, LM8/x;->M:LM8/x;

    .line 35
    .line 36
    return-object p1

    .line 37
    :sswitch_2
    const-string v0, "DeferredPayment"

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    sget-object p1, LM8/x;->K:LM8/x;

    .line 46
    .line 47
    return-object p1

    .line 48
    :sswitch_3
    const-string v0, "purchase-verification-finish-failed"

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    sget-object p1, LM8/x;->E:LM8/x;

    .line 57
    .line 58
    return-object p1

    .line 59
    :sswitch_4
    const-string v0, "sku-not-found"

    .line 60
    .line 61
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_0

    .line 66
    .line 67
    sget-object p1, LM8/x;->Y:LM8/x;

    .line 68
    .line 69
    return-object p1

    .line 70
    :sswitch_5
    const-string v0, "already-owned"

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_0

    .line 77
    .line 78
    sget-object p1, LM8/x;->H:LM8/x;

    .line 79
    .line 80
    return-object p1

    .line 81
    :sswitch_6
    const-string v0, "transaction-validation-failed"

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_0

    .line 88
    .line 89
    sget-object p1, LM8/x;->P:LM8/x;

    .line 90
    .line 91
    return-object p1

    .line 92
    :sswitch_7
    const-string v0, "NotEnded"

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_0

    .line 99
    .line 100
    sget-object p1, LM8/x;->G:LM8/x;

    .line 101
    .line 102
    return-object p1

    .line 103
    :sswitch_8
    const-string v0, "FeatureNotSupported"

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_0

    .line 110
    .line 111
    sget-object p1, LM8/x;->c0:LM8/x;

    .line 112
    .line 113
    return-object p1

    .line 114
    :sswitch_9
    const-string v0, "already-prepared"

    .line 115
    .line 116
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_0

    .line 121
    .line 122
    sget-object p1, LM8/x;->R:LM8/x;

    .line 123
    .line 124
    return-object p1

    .line 125
    :sswitch_a
    const-string v0, "PurchaseVerificationFinished"

    .line 126
    .line 127
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_0

    .line 132
    .line 133
    sget-object p1, LM8/x;->D:LM8/x;

    .line 134
    .line 135
    return-object p1

    .line 136
    :sswitch_b
    const-string v0, "duplicate-purchase"

    .line 137
    .line 138
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_0

    .line 143
    .line 144
    sget-object p1, LM8/x;->e0:LM8/x;

    .line 145
    .line 146
    return-object p1

    .line 147
    :sswitch_c
    const-string v0, "not-prepared"

    .line 148
    .line 149
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_0

    .line 154
    .line 155
    sget-object p1, LM8/x;->F:LM8/x;

    .line 156
    .line 157
    return-object p1

    .line 158
    :sswitch_d
    const-string v0, "Unknown"

    .line 159
    .line 160
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-eqz v0, :cond_0

    .line 165
    .line 166
    sget-object p1, LM8/x;->s:LM8/x;

    .line 167
    .line 168
    return-object p1

    .line 169
    :sswitch_e
    const-string v0, "ActivityUnavailable"

    .line 170
    .line 171
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-eqz v0, :cond_0

    .line 176
    .line 177
    sget-object p1, LM8/x;->Q:LM8/x;

    .line 178
    .line 179
    return-object p1

    .line 180
    :sswitch_f
    const-string v0, "connection-closed"

    .line 181
    .line 182
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-eqz v0, :cond_0

    .line 187
    .line 188
    sget-object p1, LM8/x;->T:LM8/x;

    .line 189
    .line 190
    return-object p1

    .line 191
    :sswitch_10
    const-string v0, "QueryProduct"

    .line 192
    .line 193
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_0

    .line 198
    .line 199
    sget-object p1, LM8/x;->X:LM8/x;

    .line 200
    .line 201
    return-object p1

    .line 202
    :sswitch_11
    const-string v0, "BillingUnavailable"

    .line 203
    .line 204
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_0

    .line 209
    .line 210
    sget-object p1, LM8/x;->b0:LM8/x;

    .line 211
    .line 212
    return-object p1

    .line 213
    :sswitch_12
    const-string v0, "service-error"

    .line 214
    .line 215
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_0

    .line 220
    .line 221
    sget-object p1, LM8/x;->y:LM8/x;

    .line 222
    .line 223
    return-object p1

    .line 224
    :sswitch_13
    const-string v0, "sku-offer-mismatch"

    .line 225
    .line 226
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    if-eqz v0, :cond_0

    .line 231
    .line 232
    sget-object p1, LM8/x;->Z:LM8/x;

    .line 233
    .line 234
    return-object p1

    .line 235
    :sswitch_14
    const-string v0, "receipt-finished"

    .line 236
    .line 237
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    if-eqz v0, :cond_0

    .line 242
    .line 243
    sget-object p1, LM8/x;->A:LM8/x;

    .line 244
    .line 245
    return-object p1

    .line 246
    :sswitch_15
    const-string v0, "PurchaseVerificationFinishFailed"

    .line 247
    .line 248
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    if-eqz v0, :cond_0

    .line 253
    .line 254
    sget-object p1, LM8/x;->E:LM8/x;

    .line 255
    .line 256
    return-object p1

    .line 257
    :sswitch_16
    const-string v0, "sync-error"

    .line 258
    .line 259
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    if-eqz v0, :cond_0

    .line 264
    .line 265
    sget-object p1, LM8/x;->O:LM8/x;

    .line 266
    .line 267
    return-object p1

    .line 268
    :sswitch_17
    const-string v0, "Pending"

    .line 269
    .line 270
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-eqz v0, :cond_0

    .line 275
    .line 276
    sget-object p1, LM8/x;->S:LM8/x;

    .line 277
    .line 278
    return-object p1

    .line 279
    :sswitch_18
    const-string v0, "service-timeout"

    .line 280
    .line 281
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    if-eqz v0, :cond_0

    .line 286
    .line 287
    sget-object p1, LM8/x;->W:LM8/x;

    .line 288
    .line 289
    return-object p1

    .line 290
    :sswitch_19
    const-string v0, "init-connection"

    .line 291
    .line 292
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    if-eqz v0, :cond_0

    .line 297
    .line 298
    sget-object p1, LM8/x;->U:LM8/x;

    .line 299
    .line 300
    return-object p1

    .line 301
    :sswitch_1a
    const-string v0, "receipt-finished-failed"

    .line 302
    .line 303
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    if-eqz v0, :cond_0

    .line 308
    .line 309
    sget-object p1, LM8/x;->B:LM8/x;

    .line 310
    .line 311
    return-object p1

    .line 312
    :sswitch_1b
    const-string v0, "NotPrepared"

    .line 313
    .line 314
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    if-eqz v0, :cond_0

    .line 319
    .line 320
    sget-object p1, LM8/x;->F:LM8/x;

    .line 321
    .line 322
    return-object p1

    .line 323
    :sswitch_1c
    const-string v0, "ReceiptFinished"

    .line 324
    .line 325
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v0

    .line 329
    if-eqz v0, :cond_0

    .line 330
    .line 331
    sget-object p1, LM8/x;->A:LM8/x;

    .line 332
    .line 333
    return-object p1

    .line 334
    :sswitch_1d
    const-string v0, "ServiceDisconnected"

    .line 335
    .line 336
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v0

    .line 340
    if-eqz v0, :cond_0

    .line 341
    .line 342
    sget-object p1, LM8/x;->V:LM8/x;

    .line 343
    .line 344
    return-object p1

    .line 345
    :sswitch_1e
    const-string v0, "item-not-owned"

    .line 346
    .line 347
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    if-eqz v0, :cond_0

    .line 352
    .line 353
    sget-object p1, LM8/x;->a0:LM8/x;

    .line 354
    .line 355
    return-object p1

    .line 356
    :sswitch_1f
    const-string v0, "ServiceError"

    .line 357
    .line 358
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v0

    .line 362
    if-eqz v0, :cond_0

    .line 363
    .line 364
    sget-object p1, LM8/x;->y:LM8/x;

    .line 365
    .line 366
    return-object p1

    .line 367
    :sswitch_20
    const-string v0, "user-error"

    .line 368
    .line 369
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    if-eqz v0, :cond_0

    .line 374
    .line 375
    sget-object p1, LM8/x;->u:LM8/x;

    .line 376
    .line 377
    return-object p1

    .line 378
    :sswitch_21
    const-string v0, "ReceiptFailed"

    .line 379
    .line 380
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    move-result v0

    .line 384
    if-eqz v0, :cond_0

    .line 385
    .line 386
    sget-object p1, LM8/x;->z:LM8/x;

    .line 387
    .line 388
    return-object p1

    .line 389
    :sswitch_22
    const-string v0, "purchase-error"

    .line 390
    .line 391
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    move-result v0

    .line 395
    if-eqz v0, :cond_0

    .line 396
    .line 397
    sget-object p1, LM8/x;->N:LM8/x;

    .line 398
    .line 399
    return-object p1

    .line 400
    :sswitch_23
    const-string v0, "feature-not-supported"

    .line 401
    .line 402
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    move-result v0

    .line 406
    if-eqz v0, :cond_0

    .line 407
    .line 408
    sget-object p1, LM8/x;->c0:LM8/x;

    .line 409
    .line 410
    return-object p1

    .line 411
    :sswitch_24
    const-string v0, "item-unavailable"

    .line 412
    .line 413
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result v0

    .line 417
    if-eqz v0, :cond_0

    .line 418
    .line 419
    sget-object p1, LM8/x;->v:LM8/x;

    .line 420
    .line 421
    return-object p1

    .line 422
    :sswitch_25
    const-string v0, "purchase-verification-failed"

    .line 423
    .line 424
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    move-result v0

    .line 428
    if-eqz v0, :cond_0

    .line 429
    .line 430
    sget-object p1, LM8/x;->C:LM8/x;

    .line 431
    .line 432
    return-object p1

    .line 433
    :sswitch_26
    const-string v0, "ReceiptFinishedFailed"

    .line 434
    .line 435
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-result v0

    .line 439
    if-eqz v0, :cond_0

    .line 440
    .line 441
    sget-object p1, LM8/x;->B:LM8/x;

    .line 442
    .line 443
    return-object p1

    .line 444
    :sswitch_27
    const-string v0, "SkuOfferMismatch"

    .line 445
    .line 446
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 447
    .line 448
    .line 449
    move-result v0

    .line 450
    if-eqz v0, :cond_0

    .line 451
    .line 452
    sget-object p1, LM8/x;->Z:LM8/x;

    .line 453
    .line 454
    return-object p1

    .line 455
    :sswitch_28
    const-string v0, "not-ended"

    .line 456
    .line 457
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 458
    .line 459
    .line 460
    move-result v0

    .line 461
    if-eqz v0, :cond_0

    .line 462
    .line 463
    sget-object p1, LM8/x;->G:LM8/x;

    .line 464
    .line 465
    return-object p1

    .line 466
    :sswitch_29
    const-string v0, "NetworkError"

    .line 467
    .line 468
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    move-result v0

    .line 472
    if-eqz v0, :cond_0

    .line 473
    .line 474
    sget-object p1, LM8/x;->x:LM8/x;

    .line 475
    .line 476
    return-object p1

    .line 477
    :sswitch_2a
    const-string v0, "AlreadyPrepared"

    .line 478
    .line 479
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v0

    .line 483
    if-eqz v0, :cond_0

    .line 484
    .line 485
    sget-object p1, LM8/x;->R:LM8/x;

    .line 486
    .line 487
    return-object p1

    .line 488
    :sswitch_2b
    const-string v0, "ServiceTimeout"

    .line 489
    .line 490
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    move-result v0

    .line 494
    if-eqz v0, :cond_0

    .line 495
    .line 496
    sget-object p1, LM8/x;->W:LM8/x;

    .line 497
    .line 498
    return-object p1

    .line 499
    :sswitch_2c
    const-string v0, "DuplicatePurchase"

    .line 500
    .line 501
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 502
    .line 503
    .line 504
    move-result v0

    .line 505
    if-eqz v0, :cond_0

    .line 506
    .line 507
    sget-object p1, LM8/x;->e0:LM8/x;

    .line 508
    .line 509
    return-object p1

    .line 510
    :sswitch_2d
    const-string v0, "Interrupted"

    .line 511
    .line 512
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    if-eqz v0, :cond_0

    .line 517
    .line 518
    sget-object p1, LM8/x;->L:LM8/x;

    .line 519
    .line 520
    return-object p1

    .line 521
    :sswitch_2e
    const-string v0, "unknown"

    .line 522
    .line 523
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    move-result v0

    .line 527
    if-eqz v0, :cond_0

    .line 528
    .line 529
    sget-object p1, LM8/x;->s:LM8/x;

    .line 530
    .line 531
    return-object p1

    .line 532
    :sswitch_2f
    const-string v0, "RemoteError"

    .line 533
    .line 534
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 535
    .line 536
    .line 537
    move-result v0

    .line 538
    if-eqz v0, :cond_0

    .line 539
    .line 540
    sget-object p1, LM8/x;->w:LM8/x;

    .line 541
    .line 542
    return-object p1

    .line 543
    :sswitch_30
    const-string v0, "ConnectionClosed"

    .line 544
    .line 545
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 546
    .line 547
    .line 548
    move-result v0

    .line 549
    if-eqz v0, :cond_0

    .line 550
    .line 551
    sget-object p1, LM8/x;->T:LM8/x;

    .line 552
    .line 553
    return-object p1

    .line 554
    :sswitch_31
    const-string v0, "AlreadyOwned"

    .line 555
    .line 556
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 557
    .line 558
    .line 559
    move-result v0

    .line 560
    if-eqz v0, :cond_0

    .line 561
    .line 562
    sget-object p1, LM8/x;->H:LM8/x;

    .line 563
    .line 564
    return-object p1

    .line 565
    :sswitch_32
    const-string v0, "service-disconnected"

    .line 566
    .line 567
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 568
    .line 569
    .line 570
    move-result v0

    .line 571
    if-eqz v0, :cond_0

    .line 572
    .line 573
    sget-object p1, LM8/x;->V:LM8/x;

    .line 574
    .line 575
    return-object p1

    .line 576
    :sswitch_33
    const-string v0, "PurchaseError"

    .line 577
    .line 578
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 579
    .line 580
    .line 581
    move-result v0

    .line 582
    if-eqz v0, :cond_0

    .line 583
    .line 584
    sget-object p1, LM8/x;->N:LM8/x;

    .line 585
    .line 586
    return-object p1

    .line 587
    :sswitch_34
    const-string v0, "pending"

    .line 588
    .line 589
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 590
    .line 591
    .line 592
    move-result v0

    .line 593
    if-eqz v0, :cond_0

    .line 594
    .line 595
    sget-object p1, LM8/x;->S:LM8/x;

    .line 596
    .line 597
    return-object p1

    .line 598
    :sswitch_35
    const-string v0, "DeveloperError"

    .line 599
    .line 600
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 601
    .line 602
    .line 603
    move-result v0

    .line 604
    if-eqz v0, :cond_0

    .line 605
    .line 606
    sget-object p1, LM8/x;->I:LM8/x;

    .line 607
    .line 608
    return-object p1

    .line 609
    :sswitch_36
    const-string v0, "InitConnection"

    .line 610
    .line 611
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 612
    .line 613
    .line 614
    move-result v0

    .line 615
    if-eqz v0, :cond_0

    .line 616
    .line 617
    sget-object p1, LM8/x;->U:LM8/x;

    .line 618
    .line 619
    return-object p1

    .line 620
    :sswitch_37
    const-string v0, "user-cancelled"

    .line 621
    .line 622
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 623
    .line 624
    .line 625
    move-result v0

    .line 626
    if-eqz v0, :cond_0

    .line 627
    .line 628
    sget-object p1, LM8/x;->t:LM8/x;

    .line 629
    .line 630
    return-object p1

    .line 631
    :sswitch_38
    const-string v0, "deferred-payment"

    .line 632
    .line 633
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 634
    .line 635
    .line 636
    move-result v0

    .line 637
    if-eqz v0, :cond_0

    .line 638
    .line 639
    sget-object p1, LM8/x;->K:LM8/x;

    .line 640
    .line 641
    return-object p1

    .line 642
    :sswitch_39
    const-string v0, "UserCancelled"

    .line 643
    .line 644
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 645
    .line 646
    .line 647
    move-result v0

    .line 648
    if-eqz v0, :cond_0

    .line 649
    .line 650
    sget-object p1, LM8/x;->t:LM8/x;

    .line 651
    .line 652
    return-object p1

    .line 653
    :sswitch_3a
    const-string v0, "remote-error"

    .line 654
    .line 655
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 656
    .line 657
    .line 658
    move-result v0

    .line 659
    if-eqz v0, :cond_0

    .line 660
    .line 661
    sget-object p1, LM8/x;->w:LM8/x;

    .line 662
    .line 663
    return-object p1

    .line 664
    :sswitch_3b
    const-string v0, "PurchaseVerificationFailed"

    .line 665
    .line 666
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 667
    .line 668
    .line 669
    move-result v0

    .line 670
    if-eqz v0, :cond_0

    .line 671
    .line 672
    sget-object p1, LM8/x;->C:LM8/x;

    .line 673
    .line 674
    return-object p1

    .line 675
    :sswitch_3c
    const-string v0, "billing-response-json-parse-error"

    .line 676
    .line 677
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 678
    .line 679
    .line 680
    move-result v0

    .line 681
    if-eqz v0, :cond_0

    .line 682
    .line 683
    sget-object p1, LM8/x;->J:LM8/x;

    .line 684
    .line 685
    return-object p1

    .line 686
    :sswitch_3d
    const-string v0, "developer-error"

    .line 687
    .line 688
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 689
    .line 690
    .line 691
    move-result v0

    .line 692
    if-eqz v0, :cond_0

    .line 693
    .line 694
    sget-object p1, LM8/x;->I:LM8/x;

    .line 695
    .line 696
    return-object p1

    .line 697
    :sswitch_3e
    const-string v0, "iap-not-available"

    .line 698
    .line 699
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 700
    .line 701
    .line 702
    move-result v0

    .line 703
    if-eqz v0, :cond_0

    .line 704
    .line 705
    sget-object p1, LM8/x;->M:LM8/x;

    .line 706
    .line 707
    return-object p1

    .line 708
    :sswitch_3f
    const-string v0, "billing-unavailable"

    .line 709
    .line 710
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 711
    .line 712
    .line 713
    move-result v0

    .line 714
    if-eqz v0, :cond_0

    .line 715
    .line 716
    sget-object p1, LM8/x;->b0:LM8/x;

    .line 717
    .line 718
    return-object p1

    .line 719
    :sswitch_40
    const-string v0, "purchase-verification-finished"

    .line 720
    .line 721
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 722
    .line 723
    .line 724
    move-result v0

    .line 725
    if-eqz v0, :cond_0

    .line 726
    .line 727
    sget-object p1, LM8/x;->D:LM8/x;

    .line 728
    .line 729
    return-object p1

    .line 730
    :sswitch_41
    const-string v0, "query-product"

    .line 731
    .line 732
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 733
    .line 734
    .line 735
    move-result v0

    .line 736
    if-eqz v0, :cond_0

    .line 737
    .line 738
    sget-object p1, LM8/x;->X:LM8/x;

    .line 739
    .line 740
    return-object p1

    .line 741
    :sswitch_42
    const-string v0, "empty-sku-list"

    .line 742
    .line 743
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 744
    .line 745
    .line 746
    move-result v0

    .line 747
    if-eqz v0, :cond_0

    .line 748
    .line 749
    sget-object p1, LM8/x;->d0:LM8/x;

    .line 750
    .line 751
    return-object p1

    .line 752
    :sswitch_43
    const-string v0, "ItemUnavailable"

    .line 753
    .line 754
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 755
    .line 756
    .line 757
    move-result v0

    .line 758
    if-eqz v0, :cond_0

    .line 759
    .line 760
    sget-object p1, LM8/x;->v:LM8/x;

    .line 761
    .line 762
    return-object p1

    .line 763
    :sswitch_44
    const-string v0, "SyncError"

    .line 764
    .line 765
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 766
    .line 767
    .line 768
    move-result v0

    .line 769
    if-eqz v0, :cond_0

    .line 770
    .line 771
    sget-object p1, LM8/x;->O:LM8/x;

    .line 772
    .line 773
    return-object p1

    .line 774
    :sswitch_45
    const-string v0, "activity-unavailable"

    .line 775
    .line 776
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 777
    .line 778
    .line 779
    move-result v0

    .line 780
    if-eqz v0, :cond_0

    .line 781
    .line 782
    sget-object p1, LM8/x;->Q:LM8/x;

    .line 783
    .line 784
    return-object p1

    .line 785
    :sswitch_46
    const-string v0, "ItemNotOwned"

    .line 786
    .line 787
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 788
    .line 789
    .line 790
    move-result v0

    .line 791
    if-eqz v0, :cond_0

    .line 792
    .line 793
    sget-object p1, LM8/x;->a0:LM8/x;

    .line 794
    .line 795
    return-object p1

    .line 796
    :sswitch_47
    const-string v0, "interrupted"

    .line 797
    .line 798
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 799
    .line 800
    .line 801
    move-result v0

    .line 802
    if-eqz v0, :cond_0

    .line 803
    .line 804
    sget-object p1, LM8/x;->L:LM8/x;

    .line 805
    .line 806
    return-object p1

    .line 807
    :sswitch_48
    const-string v0, "UserError"

    .line 808
    .line 809
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 810
    .line 811
    .line 812
    move-result v0

    .line 813
    if-eqz v0, :cond_0

    .line 814
    .line 815
    sget-object p1, LM8/x;->u:LM8/x;

    .line 816
    .line 817
    return-object p1

    .line 818
    :sswitch_49
    const-string v0, "receipt-failed"

    .line 819
    .line 820
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 821
    .line 822
    .line 823
    move-result v0

    .line 824
    if-eqz v0, :cond_0

    .line 825
    .line 826
    sget-object p1, LM8/x;->z:LM8/x;

    .line 827
    .line 828
    return-object p1

    .line 829
    :sswitch_4a
    const-string v0, "network-error"

    .line 830
    .line 831
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 832
    .line 833
    .line 834
    move-result v0

    .line 835
    if-eqz v0, :cond_0

    .line 836
    .line 837
    sget-object p1, LM8/x;->x:LM8/x;

    .line 838
    .line 839
    return-object p1

    .line 840
    :sswitch_4b
    const-string v0, "EmptySkuList"

    .line 841
    .line 842
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 843
    .line 844
    .line 845
    move-result v0

    .line 846
    if-eqz v0, :cond_0

    .line 847
    .line 848
    sget-object p1, LM8/x;->d0:LM8/x;

    .line 849
    .line 850
    return-object p1

    .line 851
    :sswitch_4c
    const-string v0, "SkuNotFound"

    .line 852
    .line 853
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 854
    .line 855
    .line 856
    move-result v0

    .line 857
    if-eqz v0, :cond_0

    .line 858
    .line 859
    sget-object p1, LM8/x;->Y:LM8/x;

    .line 860
    .line 861
    return-object p1

    .line 862
    :sswitch_4d
    const-string v0, "TransactionValidationFailed"

    .line 863
    .line 864
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 865
    .line 866
    .line 867
    move-result v0

    .line 868
    if-eqz v0, :cond_0

    .line 869
    .line 870
    sget-object p1, LM8/x;->P:LM8/x;

    .line 871
    .line 872
    return-object p1

    .line 873
    :cond_0
    :goto_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 874
    .line 875
    new-instance v1, Ljava/lang/StringBuilder;

    .line 876
    .line 877
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 878
    .line 879
    .line 880
    const-string v2, "Unknown ErrorCode value: "

    .line 881
    .line 882
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 883
    .line 884
    .line 885
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 886
    .line 887
    .line 888
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object p1

    .line 892
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 893
    .line 894
    .line 895
    throw v0

    .line 896
    nop

    .line 897
    :sswitch_data_0
    .sparse-switch
        -0x7eb3b30c -> :sswitch_4d
        -0x7b70db74 -> :sswitch_4c
        -0x7b5bae92 -> :sswitch_4b
        -0x7a1c9a57 -> :sswitch_4a
        -0x7775e28e -> :sswitch_49
        -0x75c04323 -> :sswitch_48
        -0x7416d1be -> :sswitch_47
        -0x73a76c1b -> :sswitch_46
        -0x6fcb416e -> :sswitch_45
        -0x6c82aff3 -> :sswitch_44
        -0x6bdadce3 -> :sswitch_43
        -0x68e89c32 -> :sswitch_42
        -0x688f7f16 -> :sswitch_41
        -0x66db37e8 -> :sswitch_40
        -0x622ad402 -> :sswitch_3f
        -0x5ef50666 -> :sswitch_3e
        -0x591eb1bb -> :sswitch_3d
        -0x58e307bd -> :sswitch_3c
        -0x55996ac7 -> :sswitch_3b
        -0x444bee3f -> :sswitch_3a
        -0x3ee85e5a -> :sswitch_39
        -0x3d0b31e8 -> :sswitch_38
        -0x3c880a31 -> :sswitch_37
        -0x336087d2 -> :sswitch_36
        -0x2cbceb82 -> :sswitch_35
        -0x28af7669 -> :sswitch_34
        -0x20b7fa99 -> :sswitch_33
        -0x1af0a5ad -> :sswitch_32
        -0x1a68e2b3 -> :sswitch_31
        -0x1a2b8df6 -> :sswitch_30
        -0x195132be -> :sswitch_2f
        -0x10fa53b6 -> :sswitch_2e
        -0x10ad29de -> :sswitch_2d
        -0xd8444f4 -> :sswitch_2c
        -0x38b1af4 -> :sswitch_2b
        -0x303776b -> :sswitch_2a
        0x733089a -> :sswitch_29
        0xae9df40 -> :sswitch_28
        0xcbaa24d -> :sswitch_27
        0x1144ef87 -> :sswitch_26
        0x136c4d63 -> :sswitch_25
        0x191a6096 -> :sswitch_24
        0x1948bb9d -> :sswitch_23
        0x1bc6663c -> :sswitch_22
        0x1c5c9875 -> :sswitch_21
        0x1d3a8d86 -> :sswitch_20
        0x1dd25873 -> :sswitch_1f
        0x2230e8f1 -> :sswitch_1e
        0x25972970 -> :sswitch_1d
        0x272e96aa -> :sswitch_1c
        0x301ec810 -> :sswitch_1b
        0x364f3c63 -> :sswitch_1a
        0x367fbbbb -> :sswitch_19
        0x39c47249 -> :sswitch_18
        0x3a892177 -> :sswitch_17
        0x3baf6056 -> :sswitch_16
        0x3c5266ac -> :sswitch_15
        0x3e0ed067 -> :sswitch_14
        0x3e9b54cf -> :sswitch_13
        0x432e10f0 -> :sswitch_12
        0x49e04ef5 -> :sswitch_11
        0x4d62af27 -> :sswitch_10
        0x4ea4f73b -> :sswitch_f
        0x4faa25a1 -> :sswitch_e
        0x523e442a -> :sswitch_d
        0x5288e9f7 -> :sswitch_c
        0x5a7eb783 -> :sswitch_b
        0x5aac726e -> :sswitch_a
        0x5d6a4a12 -> :sswitch_9
        0x5f2c9d11 -> :sswitch_8
        0x60615fc7 -> :sswitch_7
        0x620ac2e2 -> :sswitch_6
        0x633c14f0 -> :sswitch_5
        0x64834b58 -> :sswitch_4
        0x662186d1 -> :sswitch_3
        0x69e9b107 -> :sswitch_2
        0x72325b8e -> :sswitch_1
        0x7a9c80f9 -> :sswitch_0
    .end sparse-switch
.end method
