.class public Lv6/z;
.super Lcom/facebook/react/uimanager/c;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/facebook/react/uimanager/BaseViewManager;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/c;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, -0x1

    .line 11
    sparse-switch v0, :sswitch_data_0

    .line 12
    .line 13
    .line 14
    goto/16 :goto_0

    .line 15
    .line 16
    :sswitch_0
    const-string v0, "topInsetEnabled"

    .line 17
    .line 18
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto/16 :goto_0

    .line 25
    .line 26
    :cond_0
    const/16 v3, 0x1b

    .line 27
    .line 28
    goto/16 :goto_0

    .line 29
    .line 30
    :sswitch_1
    const-string v0, "largeTitle"

    .line 31
    .line 32
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :cond_1
    const/16 v3, 0x1a

    .line 41
    .line 42
    goto/16 :goto_0

    .line 43
    .line 44
    :sswitch_2
    const-string v0, "largeTitleHideShadow"

    .line 45
    .line 46
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    goto/16 :goto_0

    .line 53
    .line 54
    :cond_2
    const/16 v3, 0x19

    .line 55
    .line 56
    goto/16 :goto_0

    .line 57
    .line 58
    :sswitch_3
    const-string v0, "titleFontSize"

    .line 59
    .line 60
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_3

    .line 65
    .line 66
    goto/16 :goto_0

    .line 67
    .line 68
    :cond_3
    const/16 v3, 0x18

    .line 69
    .line 70
    goto/16 :goto_0

    .line 71
    .line 72
    :sswitch_4
    const-string v0, "backTitle"

    .line 73
    .line 74
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-nez v0, :cond_4

    .line 79
    .line 80
    goto/16 :goto_0

    .line 81
    .line 82
    :cond_4
    const/16 v3, 0x17

    .line 83
    .line 84
    goto/16 :goto_0

    .line 85
    .line 86
    :sswitch_5
    const-string v0, "backgroundColor"

    .line 87
    .line 88
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-nez v0, :cond_5

    .line 93
    .line 94
    goto/16 :goto_0

    .line 95
    .line 96
    :cond_5
    const/16 v3, 0x16

    .line 97
    .line 98
    goto/16 :goto_0

    .line 99
    .line 100
    :sswitch_6
    const-string v0, "hideBackButton"

    .line 101
    .line 102
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-nez v0, :cond_6

    .line 107
    .line 108
    goto/16 :goto_0

    .line 109
    .line 110
    :cond_6
    const/16 v3, 0x15

    .line 111
    .line 112
    goto/16 :goto_0

    .line 113
    .line 114
    :sswitch_7
    const-string v0, "largeTitleFontWeight"

    .line 115
    .line 116
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-nez v0, :cond_7

    .line 121
    .line 122
    goto/16 :goto_0

    .line 123
    .line 124
    :cond_7
    const/16 v3, 0x14

    .line 125
    .line 126
    goto/16 :goto_0

    .line 127
    .line 128
    :sswitch_8
    const-string v0, "hideShadow"

    .line 129
    .line 130
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-nez v0, :cond_8

    .line 135
    .line 136
    goto/16 :goto_0

    .line 137
    .line 138
    :cond_8
    const/16 v3, 0x13

    .line 139
    .line 140
    goto/16 :goto_0

    .line 141
    .line 142
    :sswitch_9
    const-string v0, "backTitleFontFamily"

    .line 143
    .line 144
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-nez v0, :cond_9

    .line 149
    .line 150
    goto/16 :goto_0

    .line 151
    .line 152
    :cond_9
    const/16 v3, 0x12

    .line 153
    .line 154
    goto/16 :goto_0

    .line 155
    .line 156
    :sswitch_a
    const-string v0, "backTitleFontSize"

    .line 157
    .line 158
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-nez v0, :cond_a

    .line 163
    .line 164
    goto/16 :goto_0

    .line 165
    .line 166
    :cond_a
    const/16 v3, 0x11

    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :sswitch_b
    const-string v0, "title"

    .line 171
    .line 172
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-nez v0, :cond_b

    .line 177
    .line 178
    goto/16 :goto_0

    .line 179
    .line 180
    :cond_b
    const/16 v3, 0x10

    .line 181
    .line 182
    goto/16 :goto_0

    .line 183
    .line 184
    :sswitch_c
    const-string v0, "color"

    .line 185
    .line 186
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-nez v0, :cond_c

    .line 191
    .line 192
    goto/16 :goto_0

    .line 193
    .line 194
    :cond_c
    const/16 v3, 0xf

    .line 195
    .line 196
    goto/16 :goto_0

    .line 197
    .line 198
    :sswitch_d
    const-string v0, "largeTitleFontFamily"

    .line 199
    .line 200
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    if-nez v0, :cond_d

    .line 205
    .line 206
    goto/16 :goto_0

    .line 207
    .line 208
    :cond_d
    const/16 v3, 0xe

    .line 209
    .line 210
    goto/16 :goto_0

    .line 211
    .line 212
    :sswitch_e
    const-string v0, "backButtonInCustomView"

    .line 213
    .line 214
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-nez v0, :cond_e

    .line 219
    .line 220
    goto/16 :goto_0

    .line 221
    .line 222
    :cond_e
    const/16 v3, 0xd

    .line 223
    .line 224
    goto/16 :goto_0

    .line 225
    .line 226
    :sswitch_f
    const-string v0, "largeTitleBackgroundColor"

    .line 227
    .line 228
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-nez v0, :cond_f

    .line 233
    .line 234
    goto/16 :goto_0

    .line 235
    .line 236
    :cond_f
    const/16 v3, 0xc

    .line 237
    .line 238
    goto/16 :goto_0

    .line 239
    .line 240
    :sswitch_10
    const-string v0, "direction"

    .line 241
    .line 242
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-nez v0, :cond_10

    .line 247
    .line 248
    goto/16 :goto_0

    .line 249
    .line 250
    :cond_10
    const/16 v3, 0xb

    .line 251
    .line 252
    goto/16 :goto_0

    .line 253
    .line 254
    :sswitch_11
    const-string v0, "backTitleVisible"

    .line 255
    .line 256
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v0

    .line 260
    if-nez v0, :cond_11

    .line 261
    .line 262
    goto/16 :goto_0

    .line 263
    .line 264
    :cond_11
    const/16 v3, 0xa

    .line 265
    .line 266
    goto/16 :goto_0

    .line 267
    .line 268
    :sswitch_12
    const-string v0, "backButtonDisplayMode"

    .line 269
    .line 270
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-nez v0, :cond_12

    .line 275
    .line 276
    goto/16 :goto_0

    .line 277
    .line 278
    :cond_12
    const/16 v3, 0x9

    .line 279
    .line 280
    goto/16 :goto_0

    .line 281
    .line 282
    :sswitch_13
    const-string v0, "largeTitleFontSize"

    .line 283
    .line 284
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-nez v0, :cond_13

    .line 289
    .line 290
    goto/16 :goto_0

    .line 291
    .line 292
    :cond_13
    const/16 v3, 0x8

    .line 293
    .line 294
    goto/16 :goto_0

    .line 295
    .line 296
    :sswitch_14
    const-string v0, "hidden"

    .line 297
    .line 298
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v0

    .line 302
    if-nez v0, :cond_14

    .line 303
    .line 304
    goto :goto_0

    .line 305
    :cond_14
    const/4 v3, 0x7

    .line 306
    goto :goto_0

    .line 307
    :sswitch_15
    const-string v0, "titleFontWeight"

    .line 308
    .line 309
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    if-nez v0, :cond_15

    .line 314
    .line 315
    goto :goto_0

    .line 316
    :cond_15
    const/4 v3, 0x6

    .line 317
    goto :goto_0

    .line 318
    :sswitch_16
    const-string v0, "disableBackButtonMenu"

    .line 319
    .line 320
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    if-nez v0, :cond_16

    .line 325
    .line 326
    goto :goto_0

    .line 327
    :cond_16
    const/4 v3, 0x5

    .line 328
    goto :goto_0

    .line 329
    :sswitch_17
    const-string v0, "titleFontFamily"

    .line 330
    .line 331
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    if-nez v0, :cond_17

    .line 336
    .line 337
    goto :goto_0

    .line 338
    :cond_17
    const/4 v3, 0x4

    .line 339
    goto :goto_0

    .line 340
    :sswitch_18
    const-string v0, "largeTitleColor"

    .line 341
    .line 342
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 343
    .line 344
    .line 345
    move-result v0

    .line 346
    if-nez v0, :cond_18

    .line 347
    .line 348
    goto :goto_0

    .line 349
    :cond_18
    const/4 v3, 0x3

    .line 350
    goto :goto_0

    .line 351
    :sswitch_19
    const-string v0, "blurEffect"

    .line 352
    .line 353
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v0

    .line 357
    if-nez v0, :cond_19

    .line 358
    .line 359
    goto :goto_0

    .line 360
    :cond_19
    const/4 v3, 0x2

    .line 361
    goto :goto_0

    .line 362
    :sswitch_1a
    const-string v0, "titleColor"

    .line 363
    .line 364
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v0

    .line 368
    if-nez v0, :cond_1a

    .line 369
    .line 370
    goto :goto_0

    .line 371
    :cond_1a
    move v3, v1

    .line 372
    goto :goto_0

    .line 373
    :sswitch_1b
    const-string v0, "translucent"

    .line 374
    .line 375
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    if-nez v0, :cond_1b

    .line 380
    .line 381
    goto :goto_0

    .line 382
    :cond_1b
    move v3, v2

    .line 383
    :goto_0
    const/4 v0, 0x0

    .line 384
    packed-switch v3, :pswitch_data_0

    .line 385
    .line 386
    .line 387
    invoke-super {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/c;->a(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    .line 388
    .line 389
    .line 390
    return-void

    .line 391
    :pswitch_0
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 392
    .line 393
    check-cast p2, Lv6/A;

    .line 394
    .line 395
    if-nez p3, :cond_1c

    .line 396
    .line 397
    goto :goto_1

    .line 398
    :cond_1c
    check-cast p3, Ljava/lang/Boolean;

    .line 399
    .line 400
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    :goto_1
    invoke-interface {p2, p1, v2}, Lv6/A;->setTopInsetEnabled(Landroid/view/View;Z)V

    .line 405
    .line 406
    .line 407
    return-void

    .line 408
    :pswitch_1
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 409
    .line 410
    check-cast p2, Lv6/A;

    .line 411
    .line 412
    if-nez p3, :cond_1d

    .line 413
    .line 414
    goto :goto_2

    .line 415
    :cond_1d
    check-cast p3, Ljava/lang/Boolean;

    .line 416
    .line 417
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 418
    .line 419
    .line 420
    move-result v2

    .line 421
    :goto_2
    invoke-interface {p2, p1, v2}, Lv6/A;->setLargeTitle(Landroid/view/View;Z)V

    .line 422
    .line 423
    .line 424
    return-void

    .line 425
    :pswitch_2
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 426
    .line 427
    check-cast p2, Lv6/A;

    .line 428
    .line 429
    if-nez p3, :cond_1e

    .line 430
    .line 431
    goto :goto_3

    .line 432
    :cond_1e
    check-cast p3, Ljava/lang/Boolean;

    .line 433
    .line 434
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 435
    .line 436
    .line 437
    move-result v2

    .line 438
    :goto_3
    invoke-interface {p2, p1, v2}, Lv6/A;->setLargeTitleHideShadow(Landroid/view/View;Z)V

    .line 439
    .line 440
    .line 441
    return-void

    .line 442
    :pswitch_3
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 443
    .line 444
    check-cast p2, Lv6/A;

    .line 445
    .line 446
    if-nez p3, :cond_1f

    .line 447
    .line 448
    goto :goto_4

    .line 449
    :cond_1f
    check-cast p3, Ljava/lang/Double;

    .line 450
    .line 451
    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    .line 452
    .line 453
    .line 454
    move-result v2

    .line 455
    :goto_4
    invoke-interface {p2, p1, v2}, Lv6/A;->setTitleFontSize(Landroid/view/View;I)V

    .line 456
    .line 457
    .line 458
    return-void

    .line 459
    :pswitch_4
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 460
    .line 461
    check-cast p2, Lv6/A;

    .line 462
    .line 463
    if-nez p3, :cond_20

    .line 464
    .line 465
    goto :goto_5

    .line 466
    :cond_20
    move-object v0, p3

    .line 467
    check-cast v0, Ljava/lang/String;

    .line 468
    .line 469
    :goto_5
    invoke-interface {p2, p1, v0}, Lv6/A;->setBackTitle(Landroid/view/View;Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    return-void

    .line 473
    :pswitch_5
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 474
    .line 475
    check-cast p2, Lv6/A;

    .line 476
    .line 477
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    invoke-static {p3, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    .line 482
    .line 483
    .line 484
    move-result-object p3

    .line 485
    invoke-interface {p2, p1, p3}, Lv6/A;->setBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    .line 486
    .line 487
    .line 488
    return-void

    .line 489
    :pswitch_6
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 490
    .line 491
    check-cast p2, Lv6/A;

    .line 492
    .line 493
    if-nez p3, :cond_21

    .line 494
    .line 495
    goto :goto_6

    .line 496
    :cond_21
    check-cast p3, Ljava/lang/Boolean;

    .line 497
    .line 498
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 499
    .line 500
    .line 501
    move-result v2

    .line 502
    :goto_6
    invoke-interface {p2, p1, v2}, Lv6/A;->setHideBackButton(Landroid/view/View;Z)V

    .line 503
    .line 504
    .line 505
    return-void

    .line 506
    :pswitch_7
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 507
    .line 508
    check-cast p2, Lv6/A;

    .line 509
    .line 510
    if-nez p3, :cond_22

    .line 511
    .line 512
    goto :goto_7

    .line 513
    :cond_22
    move-object v0, p3

    .line 514
    check-cast v0, Ljava/lang/String;

    .line 515
    .line 516
    :goto_7
    invoke-interface {p2, p1, v0}, Lv6/A;->setLargeTitleFontWeight(Landroid/view/View;Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    return-void

    .line 520
    :pswitch_8
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 521
    .line 522
    check-cast p2, Lv6/A;

    .line 523
    .line 524
    if-nez p3, :cond_23

    .line 525
    .line 526
    goto :goto_8

    .line 527
    :cond_23
    check-cast p3, Ljava/lang/Boolean;

    .line 528
    .line 529
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 530
    .line 531
    .line 532
    move-result v2

    .line 533
    :goto_8
    invoke-interface {p2, p1, v2}, Lv6/A;->setHideShadow(Landroid/view/View;Z)V

    .line 534
    .line 535
    .line 536
    return-void

    .line 537
    :pswitch_9
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 538
    .line 539
    check-cast p2, Lv6/A;

    .line 540
    .line 541
    if-nez p3, :cond_24

    .line 542
    .line 543
    goto :goto_9

    .line 544
    :cond_24
    move-object v0, p3

    .line 545
    check-cast v0, Ljava/lang/String;

    .line 546
    .line 547
    :goto_9
    invoke-interface {p2, p1, v0}, Lv6/A;->setBackTitleFontFamily(Landroid/view/View;Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    return-void

    .line 551
    :pswitch_a
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 552
    .line 553
    check-cast p2, Lv6/A;

    .line 554
    .line 555
    if-nez p3, :cond_25

    .line 556
    .line 557
    goto :goto_a

    .line 558
    :cond_25
    check-cast p3, Ljava/lang/Double;

    .line 559
    .line 560
    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    .line 561
    .line 562
    .line 563
    move-result v2

    .line 564
    :goto_a
    invoke-interface {p2, p1, v2}, Lv6/A;->setBackTitleFontSize(Landroid/view/View;I)V

    .line 565
    .line 566
    .line 567
    return-void

    .line 568
    :pswitch_b
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 569
    .line 570
    check-cast p2, Lv6/A;

    .line 571
    .line 572
    if-nez p3, :cond_26

    .line 573
    .line 574
    goto :goto_b

    .line 575
    :cond_26
    move-object v0, p3

    .line 576
    check-cast v0, Ljava/lang/String;

    .line 577
    .line 578
    :goto_b
    invoke-interface {p2, p1, v0}, Lv6/A;->setTitle(Landroid/view/View;Ljava/lang/String;)V

    .line 579
    .line 580
    .line 581
    return-void

    .line 582
    :pswitch_c
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 583
    .line 584
    check-cast p2, Lv6/A;

    .line 585
    .line 586
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 587
    .line 588
    .line 589
    move-result-object v0

    .line 590
    invoke-static {p3, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    .line 591
    .line 592
    .line 593
    move-result-object p3

    .line 594
    invoke-interface {p2, p1, p3}, Lv6/A;->setColor(Landroid/view/View;Ljava/lang/Integer;)V

    .line 595
    .line 596
    .line 597
    return-void

    .line 598
    :pswitch_d
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 599
    .line 600
    check-cast p2, Lv6/A;

    .line 601
    .line 602
    if-nez p3, :cond_27

    .line 603
    .line 604
    goto :goto_c

    .line 605
    :cond_27
    move-object v0, p3

    .line 606
    check-cast v0, Ljava/lang/String;

    .line 607
    .line 608
    :goto_c
    invoke-interface {p2, p1, v0}, Lv6/A;->setLargeTitleFontFamily(Landroid/view/View;Ljava/lang/String;)V

    .line 609
    .line 610
    .line 611
    return-void

    .line 612
    :pswitch_e
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 613
    .line 614
    check-cast p2, Lv6/A;

    .line 615
    .line 616
    if-nez p3, :cond_28

    .line 617
    .line 618
    goto :goto_d

    .line 619
    :cond_28
    check-cast p3, Ljava/lang/Boolean;

    .line 620
    .line 621
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 622
    .line 623
    .line 624
    move-result v2

    .line 625
    :goto_d
    invoke-interface {p2, p1, v2}, Lv6/A;->setBackButtonInCustomView(Landroid/view/View;Z)V

    .line 626
    .line 627
    .line 628
    return-void

    .line 629
    :pswitch_f
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 630
    .line 631
    check-cast p2, Lv6/A;

    .line 632
    .line 633
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 634
    .line 635
    .line 636
    move-result-object v0

    .line 637
    invoke-static {p3, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    .line 638
    .line 639
    .line 640
    move-result-object p3

    .line 641
    invoke-interface {p2, p1, p3}, Lv6/A;->setLargeTitleBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    .line 642
    .line 643
    .line 644
    return-void

    .line 645
    :pswitch_10
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 646
    .line 647
    check-cast p2, Lv6/A;

    .line 648
    .line 649
    check-cast p3, Ljava/lang/String;

    .line 650
    .line 651
    invoke-interface {p2, p1, p3}, Lv6/A;->setDirection(Landroid/view/View;Ljava/lang/String;)V

    .line 652
    .line 653
    .line 654
    return-void

    .line 655
    :pswitch_11
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 656
    .line 657
    check-cast p2, Lv6/A;

    .line 658
    .line 659
    if-nez p3, :cond_29

    .line 660
    .line 661
    goto :goto_e

    .line 662
    :cond_29
    check-cast p3, Ljava/lang/Boolean;

    .line 663
    .line 664
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 665
    .line 666
    .line 667
    move-result v1

    .line 668
    :goto_e
    invoke-interface {p2, p1, v1}, Lv6/A;->setBackTitleVisible(Landroid/view/View;Z)V

    .line 669
    .line 670
    .line 671
    return-void

    .line 672
    :pswitch_12
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 673
    .line 674
    check-cast p2, Lv6/A;

    .line 675
    .line 676
    check-cast p3, Ljava/lang/String;

    .line 677
    .line 678
    invoke-interface {p2, p1, p3}, Lv6/A;->setBackButtonDisplayMode(Landroid/view/View;Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    return-void

    .line 682
    :pswitch_13
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 683
    .line 684
    check-cast p2, Lv6/A;

    .line 685
    .line 686
    if-nez p3, :cond_2a

    .line 687
    .line 688
    goto :goto_f

    .line 689
    :cond_2a
    check-cast p3, Ljava/lang/Double;

    .line 690
    .line 691
    invoke-virtual {p3}, Ljava/lang/Double;->intValue()I

    .line 692
    .line 693
    .line 694
    move-result v2

    .line 695
    :goto_f
    invoke-interface {p2, p1, v2}, Lv6/A;->setLargeTitleFontSize(Landroid/view/View;I)V

    .line 696
    .line 697
    .line 698
    return-void

    .line 699
    :pswitch_14
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 700
    .line 701
    check-cast p2, Lv6/A;

    .line 702
    .line 703
    if-nez p3, :cond_2b

    .line 704
    .line 705
    goto :goto_10

    .line 706
    :cond_2b
    check-cast p3, Ljava/lang/Boolean;

    .line 707
    .line 708
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 709
    .line 710
    .line 711
    move-result v2

    .line 712
    :goto_10
    invoke-interface {p2, p1, v2}, Lv6/A;->setHidden(Landroid/view/View;Z)V

    .line 713
    .line 714
    .line 715
    return-void

    .line 716
    :pswitch_15
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 717
    .line 718
    check-cast p2, Lv6/A;

    .line 719
    .line 720
    if-nez p3, :cond_2c

    .line 721
    .line 722
    goto :goto_11

    .line 723
    :cond_2c
    move-object v0, p3

    .line 724
    check-cast v0, Ljava/lang/String;

    .line 725
    .line 726
    :goto_11
    invoke-interface {p2, p1, v0}, Lv6/A;->setTitleFontWeight(Landroid/view/View;Ljava/lang/String;)V

    .line 727
    .line 728
    .line 729
    return-void

    .line 730
    :pswitch_16
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 731
    .line 732
    check-cast p2, Lv6/A;

    .line 733
    .line 734
    if-nez p3, :cond_2d

    .line 735
    .line 736
    goto :goto_12

    .line 737
    :cond_2d
    check-cast p3, Ljava/lang/Boolean;

    .line 738
    .line 739
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 740
    .line 741
    .line 742
    move-result v2

    .line 743
    :goto_12
    invoke-interface {p2, p1, v2}, Lv6/A;->setDisableBackButtonMenu(Landroid/view/View;Z)V

    .line 744
    .line 745
    .line 746
    return-void

    .line 747
    :pswitch_17
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 748
    .line 749
    check-cast p2, Lv6/A;

    .line 750
    .line 751
    if-nez p3, :cond_2e

    .line 752
    .line 753
    goto :goto_13

    .line 754
    :cond_2e
    move-object v0, p3

    .line 755
    check-cast v0, Ljava/lang/String;

    .line 756
    .line 757
    :goto_13
    invoke-interface {p2, p1, v0}, Lv6/A;->setTitleFontFamily(Landroid/view/View;Ljava/lang/String;)V

    .line 758
    .line 759
    .line 760
    return-void

    .line 761
    :pswitch_18
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 762
    .line 763
    check-cast p2, Lv6/A;

    .line 764
    .line 765
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 766
    .line 767
    .line 768
    move-result-object v0

    .line 769
    invoke-static {p3, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    .line 770
    .line 771
    .line 772
    move-result-object p3

    .line 773
    invoke-interface {p2, p1, p3}, Lv6/A;->setLargeTitleColor(Landroid/view/View;Ljava/lang/Integer;)V

    .line 774
    .line 775
    .line 776
    return-void

    .line 777
    :pswitch_19
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 778
    .line 779
    check-cast p2, Lv6/A;

    .line 780
    .line 781
    check-cast p3, Ljava/lang/String;

    .line 782
    .line 783
    invoke-interface {p2, p1, p3}, Lv6/A;->setBlurEffect(Landroid/view/View;Ljava/lang/String;)V

    .line 784
    .line 785
    .line 786
    return-void

    .line 787
    :pswitch_1a
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 788
    .line 789
    check-cast p2, Lv6/A;

    .line 790
    .line 791
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 792
    .line 793
    .line 794
    move-result-object v0

    .line 795
    invoke-static {p3, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    .line 796
    .line 797
    .line 798
    move-result-object p3

    .line 799
    invoke-interface {p2, p1, p3}, Lv6/A;->setTitleColor(Landroid/view/View;Ljava/lang/Integer;)V

    .line 800
    .line 801
    .line 802
    return-void

    .line 803
    :pswitch_1b
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 804
    .line 805
    check-cast p2, Lv6/A;

    .line 806
    .line 807
    if-nez p3, :cond_2f

    .line 808
    .line 809
    goto :goto_14

    .line 810
    :cond_2f
    check-cast p3, Ljava/lang/Boolean;

    .line 811
    .line 812
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 813
    .line 814
    .line 815
    move-result v2

    .line 816
    :goto_14
    invoke-interface {p2, p1, v2}, Lv6/A;->setTranslucent(Landroid/view/View;Z)V

    .line 817
    .line 818
    .line 819
    return-void

    .line 820
    nop

    :sswitch_data_0
    .sparse-switch
        -0x6ca400a7 -> :sswitch_1b
        -0x6b402c15 -> :sswitch_1a
        -0x6b085328 -> :sswitch_19
        -0x69c7227a -> :sswitch_18
        -0x663e72f5 -> :sswitch_17
        -0x59a25300 -> :sswitch_16
        -0x49058be1 -> :sswitch_15
        -0x48916256 -> :sswitch_14
        -0x413de413 -> :sswitch_13
        -0x41273734 -> :sswitch_12
        -0x3f5e367f -> :sswitch_11
        -0x395ff881 -> :sswitch_10
        -0x17336ac8 -> :sswitch_f
        -0x85931ac -> :sswitch_e
        0x54c50 -> :sswitch_d
        0x5a72f63 -> :sswitch_c
        0x6942258 -> :sswitch_b
        0xaf5e9c1 -> :sswitch_a
        0xe7cf524 -> :sswitch_9
        0x143bc902 -> :sswitch_8
        0x1d3e3364 -> :sswitch_7
        0x3dea1ddb -> :sswitch_6
        0x4cb7f6d5 -> :sswitch_5
        0x4ef525b1 -> :sswitch_4
        0x5a7d4f68 -> :sswitch_3
        0x5d4078bf -> :sswitch_2
        0x78fc43dd -> :sswitch_1
        0x7d247559 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
