.class public Lv6/s;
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
    const-string v0, "tabBarItemBadgeTextColor"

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
    const/16 v3, 0x12

    .line 27
    .line 28
    goto/16 :goto_0

    .line 29
    .line 30
    :sswitch_1
    const-string v0, "tabBarItemBadgeBackgroundColor"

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
    const/16 v3, 0x11

    .line 41
    .line 42
    goto/16 :goto_0

    .line 43
    .line 44
    :sswitch_2
    const-string v0, "iconResource"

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
    const/16 v3, 0x10

    .line 55
    .line 56
    goto/16 :goto_0

    .line 57
    .line 58
    :sswitch_3
    const-string v0, "badgeValue"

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
    const/16 v3, 0xf

    .line 69
    .line 70
    goto/16 :goto_0

    .line 71
    .line 72
    :sswitch_4
    const-string v0, "selectedIconImageSource"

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
    const/16 v3, 0xe

    .line 83
    .line 84
    goto/16 :goto_0

    .line 85
    .line 86
    :sswitch_5
    const-string v0, "systemItem"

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
    const/16 v3, 0xd

    .line 97
    .line 98
    goto/16 :goto_0

    .line 99
    .line 100
    :sswitch_6
    const-string v0, "iconSfSymbolName"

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
    const/16 v3, 0xc

    .line 111
    .line 112
    goto/16 :goto_0

    .line 113
    .line 114
    :sswitch_7
    const-string v0, "title"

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
    const/16 v3, 0xb

    .line 125
    .line 126
    goto/16 :goto_0

    .line 127
    .line 128
    :sswitch_8
    const-string v0, "standardAppearance"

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
    const/16 v3, 0xa

    .line 139
    .line 140
    goto/16 :goto_0

    .line 141
    .line 142
    :sswitch_9
    const-string v0, "scrollEdgeAppearance"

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
    const/16 v3, 0x9

    .line 153
    .line 154
    goto/16 :goto_0

    .line 155
    .line 156
    :sswitch_a
    const-string v0, "selectedIconSfSymbolName"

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
    const/16 v3, 0x8

    .line 167
    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :sswitch_b
    const-string v0, "iconType"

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
    goto :goto_0

    .line 179
    :cond_b
    const/4 v3, 0x7

    .line 180
    goto :goto_0

    .line 181
    :sswitch_c
    const-string v0, "iconImageSource"

    .line 182
    .line 183
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-nez v0, :cond_c

    .line 188
    .line 189
    goto :goto_0

    .line 190
    :cond_c
    const/4 v3, 0x6

    .line 191
    goto :goto_0

    .line 192
    :sswitch_d
    const-string v0, "tabKey"

    .line 193
    .line 194
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-nez v0, :cond_d

    .line 199
    .line 200
    goto :goto_0

    .line 201
    :cond_d
    const/4 v3, 0x5

    .line 202
    goto :goto_0

    .line 203
    :sswitch_e
    const-string v0, "overrideScrollViewContentInsetAdjustmentBehavior"

    .line 204
    .line 205
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-nez v0, :cond_e

    .line 210
    .line 211
    goto :goto_0

    .line 212
    :cond_e
    const/4 v3, 0x4

    .line 213
    goto :goto_0

    .line 214
    :sswitch_f
    const-string v0, "isFocused"

    .line 215
    .line 216
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-nez v0, :cond_f

    .line 221
    .line 222
    goto :goto_0

    .line 223
    :cond_f
    const/4 v3, 0x3

    .line 224
    goto :goto_0

    .line 225
    :sswitch_10
    const-string v0, "orientation"

    .line 226
    .line 227
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    if-nez v0, :cond_10

    .line 232
    .line 233
    goto :goto_0

    .line 234
    :cond_10
    const/4 v3, 0x2

    .line 235
    goto :goto_0

    .line 236
    :sswitch_11
    const-string v0, "iconResourceName"

    .line 237
    .line 238
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-nez v0, :cond_11

    .line 243
    .line 244
    goto :goto_0

    .line 245
    :cond_11
    move v3, v1

    .line 246
    goto :goto_0

    .line 247
    :sswitch_12
    const-string v0, "specialEffects"

    .line 248
    .line 249
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-nez v0, :cond_12

    .line 254
    .line 255
    goto :goto_0

    .line 256
    :cond_12
    move v3, v2

    .line 257
    :goto_0
    const/4 v0, 0x0

    .line 258
    packed-switch v3, :pswitch_data_0

    .line 259
    .line 260
    .line 261
    invoke-super {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/c;->a(Landroid/view/View;Ljava/lang/String;Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    return-void

    .line 265
    :pswitch_0
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 266
    .line 267
    check-cast p2, Lv6/t;

    .line 268
    .line 269
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    invoke-static {p3, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    .line 274
    .line 275
    .line 276
    move-result-object p3

    .line 277
    invoke-interface {p2, p1, p3}, Lv6/t;->setTabBarItemBadgeTextColor(Landroid/view/View;Ljava/lang/Integer;)V

    .line 278
    .line 279
    .line 280
    return-void

    .line 281
    :pswitch_1
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 282
    .line 283
    check-cast p2, Lv6/t;

    .line 284
    .line 285
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    invoke-static {p3, v0}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    .line 290
    .line 291
    .line 292
    move-result-object p3

    .line 293
    invoke-interface {p2, p1, p3}, Lv6/t;->setTabBarItemBadgeBackgroundColor(Landroid/view/View;Ljava/lang/Integer;)V

    .line 294
    .line 295
    .line 296
    return-void

    .line 297
    :pswitch_2
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 298
    .line 299
    check-cast p2, Lv6/t;

    .line 300
    .line 301
    check-cast p3, Lcom/facebook/react/bridge/ReadableMap;

    .line 302
    .line 303
    invoke-interface {p2, p1, p3}, Lv6/t;->setIconResource(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 304
    .line 305
    .line 306
    return-void

    .line 307
    :pswitch_3
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 308
    .line 309
    check-cast p2, Lv6/t;

    .line 310
    .line 311
    if-nez p3, :cond_13

    .line 312
    .line 313
    goto :goto_1

    .line 314
    :cond_13
    move-object v0, p3

    .line 315
    check-cast v0, Ljava/lang/String;

    .line 316
    .line 317
    :goto_1
    invoke-interface {p2, p1, v0}, Lv6/t;->setBadgeValue(Landroid/view/View;Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    return-void

    .line 321
    :pswitch_4
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 322
    .line 323
    check-cast p2, Lv6/t;

    .line 324
    .line 325
    check-cast p3, Lcom/facebook/react/bridge/ReadableMap;

    .line 326
    .line 327
    invoke-interface {p2, p1, p3}, Lv6/t;->setSelectedIconImageSource(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 328
    .line 329
    .line 330
    return-void

    .line 331
    :pswitch_5
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 332
    .line 333
    check-cast p2, Lv6/t;

    .line 334
    .line 335
    check-cast p3, Ljava/lang/String;

    .line 336
    .line 337
    invoke-interface {p2, p1, p3}, Lv6/t;->setSystemItem(Landroid/view/View;Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    return-void

    .line 341
    :pswitch_6
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 342
    .line 343
    check-cast p2, Lv6/t;

    .line 344
    .line 345
    if-nez p3, :cond_14

    .line 346
    .line 347
    goto :goto_2

    .line 348
    :cond_14
    move-object v0, p3

    .line 349
    check-cast v0, Ljava/lang/String;

    .line 350
    .line 351
    :goto_2
    invoke-interface {p2, p1, v0}, Lv6/t;->setIconSfSymbolName(Landroid/view/View;Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    return-void

    .line 355
    :pswitch_7
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 356
    .line 357
    check-cast p2, Lv6/t;

    .line 358
    .line 359
    if-nez p3, :cond_15

    .line 360
    .line 361
    goto :goto_3

    .line 362
    :cond_15
    move-object v0, p3

    .line 363
    check-cast v0, Ljava/lang/String;

    .line 364
    .line 365
    :goto_3
    invoke-interface {p2, p1, v0}, Lv6/t;->setTitle(Landroid/view/View;Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    return-void

    .line 369
    :pswitch_8
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 370
    .line 371
    check-cast p2, Lv6/t;

    .line 372
    .line 373
    new-instance v0, Lcom/facebook/react/bridge/DynamicFromObject;

    .line 374
    .line 375
    invoke-direct {v0, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    .line 376
    .line 377
    .line 378
    invoke-interface {p2, p1, v0}, Lv6/t;->setStandardAppearance(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    .line 379
    .line 380
    .line 381
    return-void

    .line 382
    :pswitch_9
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 383
    .line 384
    check-cast p2, Lv6/t;

    .line 385
    .line 386
    new-instance v0, Lcom/facebook/react/bridge/DynamicFromObject;

    .line 387
    .line 388
    invoke-direct {v0, p3}, Lcom/facebook/react/bridge/DynamicFromObject;-><init>(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    invoke-interface {p2, p1, v0}, Lv6/t;->setScrollEdgeAppearance(Landroid/view/View;Lcom/facebook/react/bridge/Dynamic;)V

    .line 392
    .line 393
    .line 394
    return-void

    .line 395
    :pswitch_a
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 396
    .line 397
    check-cast p2, Lv6/t;

    .line 398
    .line 399
    if-nez p3, :cond_16

    .line 400
    .line 401
    goto :goto_4

    .line 402
    :cond_16
    move-object v0, p3

    .line 403
    check-cast v0, Ljava/lang/String;

    .line 404
    .line 405
    :goto_4
    invoke-interface {p2, p1, v0}, Lv6/t;->setSelectedIconSfSymbolName(Landroid/view/View;Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    return-void

    .line 409
    :pswitch_b
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 410
    .line 411
    check-cast p2, Lv6/t;

    .line 412
    .line 413
    check-cast p3, Ljava/lang/String;

    .line 414
    .line 415
    invoke-interface {p2, p1, p3}, Lv6/t;->setIconType(Landroid/view/View;Ljava/lang/String;)V

    .line 416
    .line 417
    .line 418
    return-void

    .line 419
    :pswitch_c
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 420
    .line 421
    check-cast p2, Lv6/t;

    .line 422
    .line 423
    check-cast p3, Lcom/facebook/react/bridge/ReadableMap;

    .line 424
    .line 425
    invoke-interface {p2, p1, p3}, Lv6/t;->setIconImageSource(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 426
    .line 427
    .line 428
    return-void

    .line 429
    :pswitch_d
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 430
    .line 431
    check-cast p2, Lv6/t;

    .line 432
    .line 433
    if-nez p3, :cond_17

    .line 434
    .line 435
    goto :goto_5

    .line 436
    :cond_17
    move-object v0, p3

    .line 437
    check-cast v0, Ljava/lang/String;

    .line 438
    .line 439
    :goto_5
    invoke-interface {p2, p1, v0}, Lv6/t;->setTabKey(Landroid/view/View;Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    return-void

    .line 443
    :pswitch_e
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 444
    .line 445
    check-cast p2, Lv6/t;

    .line 446
    .line 447
    if-nez p3, :cond_18

    .line 448
    .line 449
    goto :goto_6

    .line 450
    :cond_18
    check-cast p3, Ljava/lang/Boolean;

    .line 451
    .line 452
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 453
    .line 454
    .line 455
    move-result v1

    .line 456
    :goto_6
    invoke-interface {p2, p1, v1}, Lv6/t;->setOverrideScrollViewContentInsetAdjustmentBehavior(Landroid/view/View;Z)V

    .line 457
    .line 458
    .line 459
    return-void

    .line 460
    :pswitch_f
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 461
    .line 462
    check-cast p2, Lv6/t;

    .line 463
    .line 464
    if-nez p3, :cond_19

    .line 465
    .line 466
    goto :goto_7

    .line 467
    :cond_19
    check-cast p3, Ljava/lang/Boolean;

    .line 468
    .line 469
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 470
    .line 471
    .line 472
    move-result v2

    .line 473
    :goto_7
    invoke-interface {p2, p1, v2}, Lv6/t;->setIsFocused(Landroid/view/View;Z)V

    .line 474
    .line 475
    .line 476
    return-void

    .line 477
    :pswitch_10
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 478
    .line 479
    check-cast p2, Lv6/t;

    .line 480
    .line 481
    check-cast p3, Ljava/lang/String;

    .line 482
    .line 483
    invoke-interface {p2, p1, p3}, Lv6/t;->setOrientation(Landroid/view/View;Ljava/lang/String;)V

    .line 484
    .line 485
    .line 486
    return-void

    .line 487
    :pswitch_11
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 488
    .line 489
    check-cast p2, Lv6/t;

    .line 490
    .line 491
    if-nez p3, :cond_1a

    .line 492
    .line 493
    goto :goto_8

    .line 494
    :cond_1a
    move-object v0, p3

    .line 495
    check-cast v0, Ljava/lang/String;

    .line 496
    .line 497
    :goto_8
    invoke-interface {p2, p1, v0}, Lv6/t;->setIconResourceName(Landroid/view/View;Ljava/lang/String;)V

    .line 498
    .line 499
    .line 500
    return-void

    .line 501
    :pswitch_12
    iget-object p2, p0, Lcom/facebook/react/uimanager/c;->a:Lcom/facebook/react/uimanager/BaseViewManager;

    .line 502
    .line 503
    check-cast p2, Lv6/t;

    .line 504
    .line 505
    check-cast p3, Lcom/facebook/react/bridge/ReadableMap;

    .line 506
    .line 507
    invoke-interface {p2, p1, p3}, Lv6/t;->setSpecialEffects(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 508
    .line 509
    .line 510
    return-void

    .line 511
    :sswitch_data_0
    .sparse-switch
        -0x698ec1f7 -> :sswitch_12
        -0x5cfb612e -> :sswitch_11
        -0x55cd0a30 -> :sswitch_10
        -0x4bbf2d13 -> :sswitch_f
        -0x46b8123f -> :sswitch_e
        -0x34893d76 -> :sswitch_d
        -0x2e499ce3 -> :sswitch_c
        -0x2bfba4ad -> :sswitch_b
        -0x21f78536 -> :sswitch_a
        -0x101cf9d2 -> :sswitch_9
        0x1b12f01 -> :sswitch_8
        0x6942258 -> :sswitch_7
        0x888da0f -> :sswitch_6
        0x264cb1e2 -> :sswitch_5
        0x3bb23f02 -> :sswitch_4
        0x3fe5d38e -> :sswitch_3
        0x4d13dba7 -> :sswitch_2
        0x5a8bcac3 -> :sswitch_1
        0x5f200ca4 -> :sswitch_0
    .end sparse-switch

    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    :pswitch_data_0
    .packed-switch 0x0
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
