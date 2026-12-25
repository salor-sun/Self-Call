.class public abstract LM8/T;
.super Ljava/lang/Exception;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM8/T$a;,
        LM8/T$b;,
        LM8/T$c;,
        LM8/T$d;,
        LM8/T$e;,
        LM8/T$f;,
        LM8/T$g;,
        LM8/T$h;,
        LM8/T$i;,
        LM8/T$j;,
        LM8/T$k;,
        LM8/T$l;,
        LM8/T$m;,
        LM8/T$n;,
        LM8/T$o;,
        LM8/T$p;,
        LM8/T$q;,
        LM8/T$r;,
        LM8/T$s;,
        LM8/T$t;,
        LM8/T$u;,
        LM8/T$v;,
        LM8/T$w;,
        LM8/T$x;,
        LM8/T$y;,
        LM8/T$z;,
        LM8/T$A;,
        LM8/T$B;,
        LM8/T$C;,
        LM8/T$D;,
        LM8/T$E;
    }
.end annotation


# static fields
.field public static final t:LM8/T$c;

.field public static final u:I

.field private static final v:Lkotlin/Lazy;


# instance fields
.field private q:LM8/G1;

.field private r:Ljava/lang/String;

.field private final s:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM8/T$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM8/T$c;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM8/T;->t:LM8/T$c;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, LM8/T;->u:I

    .line 12
    .line 13
    new-instance v0, LM8/S;

    .line 14
    .line 15
    invoke-direct {v0}, LM8/S;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LMa/j;->b(Lab/a;)Lkotlin/Lazy;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, LM8/T;->v:Lkotlin/Lazy;

    .line 23
    .line 24
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM8/T;-><init>()V

    return-void
.end method

.method public static synthetic a()Ljava/util/Map;
    .locals 1

    .line 1
    invoke-static {}, LM8/T;->c()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic b()Lkotlin/Lazy;
    .locals 1

    .line 1
    sget-object v0, LM8/T;->v:Lkotlin/Lazy;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final c()Ljava/util/Map;
    .locals 30

    .line 1
    sget-object v0, LM8/T$q;->w:LM8/T$q$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LM8/T$q$a;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Product not found"

    .line 8
    .line 9
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    sget-object v0, LM8/T$t;->z:LM8/T$t$a;

    .line 14
    .line 15
    invoke-virtual {v0}, LM8/T$t$a;->a()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "Purchase failed"

    .line 20
    .line 21
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    sget-object v0, LM8/T$r;->w:LM8/T$r;

    .line 26
    .line 27
    invoke-virtual {v0}, LM8/T$r;->k()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "Purchase was cancelled by the user"

    .line 32
    .line 33
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    sget-object v0, LM8/T$s;->w:LM8/T$s;

    .line 38
    .line 39
    invoke-virtual {v0}, LM8/T$s;->k()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v1, "Purchase was deferred"

    .line 44
    .line 45
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    sget-object v0, LM8/T$m;->w:LM8/T$m;

    .line 50
    .line 51
    invoke-virtual {v0}, LM8/T$m;->k()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const-string v1, "Network connection error"

    .line 56
    .line 57
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    sget-object v0, LM8/T$C;->z:LM8/T$C$a;

    .line 62
    .line 63
    invoke-virtual {v0}, LM8/T$C$a;->a()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const-string v1, "Unknown error"

    .line 68
    .line 69
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    const-string v0, "not-prepared"

    .line 74
    .line 75
    const-string v1, "Billing client not ready"

    .line 76
    .line 77
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    sget-object v0, LM8/T$g;->w:LM8/T$g;

    .line 82
    .line 83
    invoke-virtual {v0}, LM8/T$g;->k()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const-string v1, "Failed to initialize billing connection"

    .line 88
    .line 89
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 90
    .line 91
    .line 92
    move-result-object v9

    .line 93
    sget-object v0, LM8/T$v;->D:LM8/T$v$a;

    .line 94
    .line 95
    invoke-virtual {v0}, LM8/T$v$a;->p()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const-string v1, "Failed to query product"

    .line 100
    .line 101
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 102
    .line 103
    .line 104
    move-result-object v10

    .line 105
    const-string v0, "empty-sku-list"

    .line 106
    .line 107
    const-string v1, "SKU list cannot be empty"

    .line 108
    .line 109
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 110
    .line 111
    .line 112
    move-result-object v11

    .line 113
    sget-object v0, LM8/T$A;->A:LM8/T$A$a;

    .line 114
    .line 115
    invoke-virtual {v0}, LM8/T$A$a;->a()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    const-string v1, "SKU not found"

    .line 120
    .line 121
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 122
    .line 123
    .line 124
    move-result-object v12

    .line 125
    const-string v0, "sku-offer-mismatch"

    .line 126
    .line 127
    const-string v1, "SKU and offer token count mismatch"

    .line 128
    .line 129
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 130
    .line 131
    .line 132
    move-result-object v13

    .line 133
    sget-object v0, LM8/T$D;->z:LM8/T$D$a;

    .line 134
    .line 135
    invoke-virtual {v0}, LM8/T$D$a;->a()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const-string v1, "User cancelled the operation"

    .line 140
    .line 141
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 142
    .line 143
    .line 144
    move-result-object v14

    .line 145
    sget-object v0, LM8/T$i;->z:LM8/T$i$a;

    .line 146
    .line 147
    invoke-virtual {v0}, LM8/T$i$a;->a()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    const-string v1, "Item is already owned"

    .line 152
    .line 153
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 154
    .line 155
    .line 156
    move-result-object v15

    .line 157
    sget-object v0, LM8/T$j;->z:LM8/T$j$a;

    .line 158
    .line 159
    invoke-virtual {v0}, LM8/T$j$a;->a()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    const-string v1, "Item is not owned"

    .line 164
    .line 165
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 166
    .line 167
    .line 168
    move-result-object v16

    .line 169
    sget-object v0, LM8/T$z;->z:LM8/T$z$a;

    .line 170
    .line 171
    invoke-virtual {v0}, LM8/T$z$a;->a()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    const-string v1, "Billing service is unavailable"

    .line 176
    .line 177
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 178
    .line 179
    .line 180
    move-result-object v17

    .line 181
    sget-object v0, LM8/T$b;->z:LM8/T$b$a;

    .line 182
    .line 183
    invoke-virtual {v0}, LM8/T$b$a;->a()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    const-string v1, "Billing API version is not supported"

    .line 188
    .line 189
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 190
    .line 191
    .line 192
    move-result-object v18

    .line 193
    sget-object v0, LM8/T$k;->z:LM8/T$k$a;

    .line 194
    .line 195
    invoke-virtual {v0}, LM8/T$k$a;->a()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    const-string v1, "Requested product is not available for purchase"

    .line 200
    .line 201
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 202
    .line 203
    .line 204
    move-result-object v19

    .line 205
    sget-object v0, LM8/T$d;->z:LM8/T$d$a;

    .line 206
    .line 207
    invoke-virtual {v0}, LM8/T$d$a;->a()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    const-string v1, "Invalid arguments provided to the API"

    .line 212
    .line 213
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 214
    .line 215
    .line 216
    move-result-object v20

    .line 217
    sget-object v0, LM8/T$f;->z:LM8/T$f$a;

    .line 218
    .line 219
    invoke-virtual {v0}, LM8/T$f$a;->a()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    const-string v1, "Requested feature is not supported by Play Store"

    .line 224
    .line 225
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 226
    .line 227
    .line 228
    move-result-object v21

    .line 229
    sget-object v0, LM8/T$x;->z:LM8/T$x$a;

    .line 230
    .line 231
    invoke-virtual {v0}, LM8/T$x$a;->a()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    const-string v1, "Play Store service is not connected"

    .line 236
    .line 237
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 238
    .line 239
    .line 240
    move-result-object v22

    .line 241
    sget-object v0, LM8/T$y;->z:LM8/T$y$a;

    .line 242
    .line 243
    invoke-virtual {v0}, LM8/T$y$a;->a()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    const-string v1, "The request has reached the maximum timeout before billing service responds"

    .line 248
    .line 249
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 250
    .line 251
    .line 252
    move-result-object v23

    .line 253
    sget-object v0, LM8/T$p;->w:LM8/T$p;

    .line 254
    .line 255
    invoke-virtual {v0}, LM8/T$p;->k()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    const-string v1, "Payment not allowed"

    .line 260
    .line 261
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 262
    .line 263
    .line 264
    move-result-object v24

    .line 265
    sget-object v0, LM8/T$a;->z:LM8/T$a$a;

    .line 266
    .line 267
    invoke-virtual {v0}, LM8/T$a$a;->a()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    const-string v1, "Billing error"

    .line 272
    .line 273
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 274
    .line 275
    .line 276
    move-result-object v25

    .line 277
    sget-object v0, LM8/T$h;->w:LM8/T$h;

    .line 278
    .line 279
    invoke-virtual {v0}, LM8/T$h;->k()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    const-string v1, "Purchase verification failed"

    .line 284
    .line 285
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 286
    .line 287
    .line 288
    move-result-object v26

    .line 289
    sget-object v0, LM8/T$E;->w:LM8/T$E;

    .line 290
    .line 291
    invoke-virtual {v0}, LM8/T$E;->k()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    const-string v1, "Verification failed"

    .line 296
    .line 297
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 298
    .line 299
    .line 300
    move-result-object v27

    .line 301
    sget-object v0, LM8/T$w;->w:LM8/T$w;

    .line 302
    .line 303
    invoke-virtual {v0}, LM8/T$w;->k()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    const-string v1, "Restore failed"

    .line 308
    .line 309
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 310
    .line 311
    .line 312
    move-result-object v28

    .line 313
    sget-object v0, LM8/T$l;->w:LM8/T$l;

    .line 314
    .line 315
    invoke-virtual {v0}, LM8/T$l;->k()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    const-string v1, "Current activity is not available"

    .line 320
    .line 321
    invoke-static {v0, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 322
    .line 323
    .line 324
    move-result-object v29

    .line 325
    filled-new-array/range {v2 .. v29}, [Lkotlin/Pair;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    invoke-static {v0}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    return-object v0
.end method


# virtual methods
.method public abstract d()Ljava/lang/String;
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/T;->s:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/T;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()LM8/G1;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/T;->q:LM8/G1;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract getMessage()Ljava/lang/String;
.end method

.method public h()Ljava/util/Map;
    .locals 3

    .line 1
    invoke-static {}, LNa/O;->c()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LM8/T;->t:LM8/T$c;

    .line 6
    .line 7
    invoke-virtual {v1, p0}, LM8/T$c;->d(LM8/T;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "code"

    .line 12
    .line 13
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LM8/T;->getMessage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    const-string v1, ""

    .line 23
    .line 24
    :cond_0
    const-string v2, "message"

    .line 25
    .line 26
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    const-string v1, "platform"

    .line 30
    .line 31
    const-string v2, "android"

    .line 32
    .line 33
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    const-string v1, "debugMessage"

    .line 37
    .line 38
    invoke-virtual {p0}, LM8/T;->e()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, LM8/T;->q:LM8/G1;

    .line 46
    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    invoke-virtual {v1}, LM8/G1;->f()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 v1, 0x0

    .line 55
    :goto_0
    const-string v2, "subResponseCodeAndroid"

    .line 56
    .line 57
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    instance-of v1, p0, LM8/T$A;

    .line 61
    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    move-object v1, p0

    .line 65
    check-cast v1, LM8/T$A;

    .line 66
    .line 67
    invoke-virtual {v1}, LM8/T$A;->l()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    iget-object v1, p0, LM8/T;->r:Ljava/lang/String;

    .line 73
    .line 74
    :goto_1
    if-eqz v1, :cond_3

    .line 75
    .line 76
    const-string v2, "productId"

    .line 77
    .line 78
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    :cond_3
    invoke-static {v0}, LNa/O;->b(Ljava/util/Map;)Ljava/util/Map;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    return-object v0
.end method

.method public final i(Ljava/lang/String;)LM8/T;
    .locals 0

    .line 1
    iput-object p1, p0, LM8/T;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final j(LM8/G1;)LM8/T;
    .locals 0

    .line 1
    iput-object p1, p0, LM8/T;->q:LM8/G1;

    .line 2
    .line 3
    return-object p0
.end method
