.class public final LF2/c;
.super LF2/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF2/c$b;,
        LF2/c$c;,
        LF2/c$a;
    }
.end annotation


# instance fields
.field private final h:LG1/H;

.field private final i:LG1/G;

.field private j:I

.field private final k:Z

.field private final l:I

.field private final m:[LF2/c$b;

.field private n:LF2/c$b;

.field private o:Ljava/util/List;

.field private p:Ljava/util/List;

.field private q:LF2/c$c;

.field private r:I


# direct methods
.method public constructor <init>(ILjava/util/List;)V
    .locals 3

    .line 1
    invoke-direct {p0}, LF2/e;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LG1/H;

    .line 5
    .line 6
    invoke-direct {v0}, LG1/H;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LF2/c;->h:LG1/H;

    .line 10
    .line 11
    new-instance v0, LG1/G;

    .line 12
    .line 13
    invoke-direct {v0}, LG1/G;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LF2/c;->i:LG1/G;

    .line 17
    .line 18
    const/4 v0, -0x1

    .line 19
    iput v0, p0, LF2/c;->j:I

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    if-ne p1, v0, :cond_0

    .line 23
    .line 24
    move p1, v1

    .line 25
    :cond_0
    iput p1, p0, LF2/c;->l:I

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    if-eqz p2, :cond_1

    .line 29
    .line 30
    invoke-static {p2}, LG1/j;->C(Ljava/util/List;)Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move v1, p1

    .line 38
    :goto_0
    iput-boolean v1, p0, LF2/c;->k:Z

    .line 39
    .line 40
    const/16 p2, 0x8

    .line 41
    .line 42
    new-array v0, p2, [LF2/c$b;

    .line 43
    .line 44
    iput-object v0, p0, LF2/c;->m:[LF2/c$b;

    .line 45
    .line 46
    move v0, p1

    .line 47
    :goto_1
    if-ge v0, p2, :cond_2

    .line 48
    .line 49
    iget-object v1, p0, LF2/c;->m:[LF2/c$b;

    .line 50
    .line 51
    new-instance v2, LF2/c$b;

    .line 52
    .line 53
    invoke-direct {v2}, LF2/c$b;-><init>()V

    .line 54
    .line 55
    .line 56
    aput-object v2, v1, v0

    .line 57
    .line 58
    add-int/lit8 v0, v0, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    iget-object p2, p0, LF2/c;->m:[LF2/c$b;

    .line 62
    .line 63
    aget-object p1, p2, p1

    .line 64
    .line 65
    iput-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 66
    .line 67
    return-void
.end method

.method private A(I)V
    .locals 2

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    if-eq p1, v0, :cond_9

    .line 4
    .line 5
    const/16 v0, 0x21

    .line 6
    .line 7
    if-eq p1, v0, :cond_8

    .line 8
    .line 9
    const/16 v0, 0x25

    .line 10
    .line 11
    if-eq p1, v0, :cond_7

    .line 12
    .line 13
    const/16 v0, 0x2a

    .line 14
    .line 15
    if-eq p1, v0, :cond_6

    .line 16
    .line 17
    const/16 v0, 0x2c

    .line 18
    .line 19
    if-eq p1, v0, :cond_5

    .line 20
    .line 21
    const/16 v0, 0x3f

    .line 22
    .line 23
    if-eq p1, v0, :cond_4

    .line 24
    .line 25
    const/16 v0, 0x39

    .line 26
    .line 27
    if-eq p1, v0, :cond_3

    .line 28
    .line 29
    const/16 v0, 0x3a

    .line 30
    .line 31
    if-eq p1, v0, :cond_2

    .line 32
    .line 33
    const/16 v0, 0x3c

    .line 34
    .line 35
    if-eq p1, v0, :cond_1

    .line 36
    .line 37
    const/16 v0, 0x3d

    .line 38
    .line 39
    if-eq p1, v0, :cond_0

    .line 40
    .line 41
    packed-switch p1, :pswitch_data_0

    .line 42
    .line 43
    .line 44
    packed-switch p1, :pswitch_data_1

    .line 45
    .line 46
    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v1, "Invalid G2 character: "

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-string v0, "Cea708Decoder"

    .line 65
    .line 66
    invoke-static {v0, p1}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :pswitch_0
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 71
    .line 72
    const/16 v0, 0x250c

    .line 73
    .line 74
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :pswitch_1
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 79
    .line 80
    const/16 v0, 0x2518

    .line 81
    .line 82
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :pswitch_2
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 87
    .line 88
    const/16 v0, 0x2500

    .line 89
    .line 90
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :pswitch_3
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 95
    .line 96
    const/16 v0, 0x2514

    .line 97
    .line 98
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :pswitch_4
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 103
    .line 104
    const/16 v0, 0x2510

    .line 105
    .line 106
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :pswitch_5
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 111
    .line 112
    const/16 v0, 0x2502

    .line 113
    .line 114
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :pswitch_6
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 119
    .line 120
    const/16 v0, 0x215e

    .line 121
    .line 122
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :pswitch_7
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 127
    .line 128
    const/16 v0, 0x215d

    .line 129
    .line 130
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :pswitch_8
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 135
    .line 136
    const/16 v0, 0x215c

    .line 137
    .line 138
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :pswitch_9
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 143
    .line 144
    const/16 v0, 0x215b

    .line 145
    .line 146
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :pswitch_a
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 151
    .line 152
    const/16 v0, 0x2022

    .line 153
    .line 154
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :pswitch_b
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 159
    .line 160
    const/16 v0, 0x201d

    .line 161
    .line 162
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :pswitch_c
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 167
    .line 168
    const/16 v0, 0x201c

    .line 169
    .line 170
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :pswitch_d
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 175
    .line 176
    const/16 v0, 0x2019

    .line 177
    .line 178
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 179
    .line 180
    .line 181
    return-void

    .line 182
    :pswitch_e
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 183
    .line 184
    const/16 v0, 0x2018

    .line 185
    .line 186
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :pswitch_f
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 191
    .line 192
    const/16 v0, 0x2588

    .line 193
    .line 194
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 195
    .line 196
    .line 197
    return-void

    .line 198
    :cond_0
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 199
    .line 200
    const/16 v0, 0x2120

    .line 201
    .line 202
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 203
    .line 204
    .line 205
    return-void

    .line 206
    :cond_1
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 207
    .line 208
    const/16 v0, 0x153

    .line 209
    .line 210
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 211
    .line 212
    .line 213
    return-void

    .line 214
    :cond_2
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 215
    .line 216
    const/16 v0, 0x161

    .line 217
    .line 218
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 219
    .line 220
    .line 221
    return-void

    .line 222
    :cond_3
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 223
    .line 224
    const/16 v0, 0x2122

    .line 225
    .line 226
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :cond_4
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 231
    .line 232
    const/16 v0, 0x178

    .line 233
    .line 234
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 235
    .line 236
    .line 237
    return-void

    .line 238
    :cond_5
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 239
    .line 240
    const/16 v0, 0x152

    .line 241
    .line 242
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 243
    .line 244
    .line 245
    return-void

    .line 246
    :cond_6
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 247
    .line 248
    const/16 v0, 0x160

    .line 249
    .line 250
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 251
    .line 252
    .line 253
    return-void

    .line 254
    :cond_7
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 255
    .line 256
    const/16 v0, 0x2026

    .line 257
    .line 258
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 259
    .line 260
    .line 261
    return-void

    .line 262
    :cond_8
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 263
    .line 264
    const/16 v0, 0xa0

    .line 265
    .line 266
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 267
    .line 268
    .line 269
    return-void

    .line 270
    :cond_9
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 271
    .line 272
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 273
    .line 274
    .line 275
    return-void

    .line 276
    nop

    .line 277
    :pswitch_data_0
    .packed-switch 0x30
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
    .end packed-switch

    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    :pswitch_data_1
    .packed-switch 0x76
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

.method private B(I)V
    .locals 2

    .line 1
    const/16 v0, 0xa0

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 6
    .line 7
    const/16 v0, 0x33c4

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, "Invalid G3 character: "

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string v0, "Cea708Decoder"

    .line 31
    .line 32
    invoke-static {v0, p1}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 36
    .line 37
    const/16 v0, 0x5f

    .line 38
    .line 39
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private C()V
    .locals 10

    .line 1
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-virtual {v0, v1}, LG1/G;->h(I)I

    .line 5
    .line 6
    .line 7
    move-result v3

    .line 8
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    invoke-virtual {v0, v1}, LG1/G;->h(I)I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, LG1/G;->h(I)I

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 22
    .line 23
    invoke-virtual {v0}, LG1/G;->g()Z

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 28
    .line 29
    invoke-virtual {v0}, LG1/G;->g()Z

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 34
    .line 35
    const/4 v1, 0x3

    .line 36
    invoke-virtual {v0, v1}, LG1/G;->h(I)I

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, LG1/G;->h(I)I

    .line 43
    .line 44
    .line 45
    move-result v9

    .line 46
    iget-object v2, p0, LF2/c;->n:LF2/c$b;

    .line 47
    .line 48
    invoke-virtual/range {v2 .. v9}, LF2/c$b;->m(IIIZZII)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method private D()V
    .locals 6

    .line 1
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0, v1}, LG1/G;->h(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget-object v2, p0, LF2/c;->i:LG1/G;

    .line 9
    .line 10
    invoke-virtual {v2, v1}, LG1/G;->h(I)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iget-object v3, p0, LF2/c;->i:LG1/G;

    .line 15
    .line 16
    invoke-virtual {v3, v1}, LG1/G;->h(I)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    iget-object v4, p0, LF2/c;->i:LG1/G;

    .line 21
    .line 22
    invoke-virtual {v4, v1}, LG1/G;->h(I)I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-static {v2, v3, v4, v0}, LF2/c$b;->h(IIII)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget-object v2, p0, LF2/c;->i:LG1/G;

    .line 31
    .line 32
    invoke-virtual {v2, v1}, LG1/G;->h(I)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    iget-object v3, p0, LF2/c;->i:LG1/G;

    .line 37
    .line 38
    invoke-virtual {v3, v1}, LG1/G;->h(I)I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    iget-object v4, p0, LF2/c;->i:LG1/G;

    .line 43
    .line 44
    invoke-virtual {v4, v1}, LG1/G;->h(I)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    iget-object v5, p0, LF2/c;->i:LG1/G;

    .line 49
    .line 50
    invoke-virtual {v5, v1}, LG1/G;->h(I)I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    invoke-static {v3, v4, v5, v2}, LF2/c$b;->h(IIII)I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    iget-object v3, p0, LF2/c;->i:LG1/G;

    .line 59
    .line 60
    invoke-virtual {v3, v1}, LG1/G;->r(I)V

    .line 61
    .line 62
    .line 63
    iget-object v3, p0, LF2/c;->i:LG1/G;

    .line 64
    .line 65
    invoke-virtual {v3, v1}, LG1/G;->h(I)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    iget-object v4, p0, LF2/c;->i:LG1/G;

    .line 70
    .line 71
    invoke-virtual {v4, v1}, LG1/G;->h(I)I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    iget-object v5, p0, LF2/c;->i:LG1/G;

    .line 76
    .line 77
    invoke-virtual {v5, v1}, LG1/G;->h(I)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    invoke-static {v3, v4, v1}, LF2/c$b;->g(III)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    iget-object v3, p0, LF2/c;->n:LF2/c$b;

    .line 86
    .line 87
    invoke-virtual {v3, v0, v2, v1}, LF2/c$b;->n(III)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method private E()V
    .locals 3

    .line 1
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-virtual {v0, v1}, LG1/G;->r(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LG1/G;->h(I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, LF2/c;->i:LG1/G;

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    invoke-virtual {v1, v2}, LG1/G;->r(I)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, LF2/c;->i:LG1/G;

    .line 20
    .line 21
    const/4 v2, 0x6

    .line 22
    invoke-virtual {v1, v2}, LG1/G;->h(I)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iget-object v2, p0, LF2/c;->n:LF2/c$b;

    .line 27
    .line 28
    invoke-virtual {v2, v0, v1}, LF2/c$b;->o(II)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private F()V
    .locals 13

    .line 1
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0, v1}, LG1/G;->h(I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget-object v2, p0, LF2/c;->i:LG1/G;

    .line 9
    .line 10
    invoke-virtual {v2, v1}, LG1/G;->h(I)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iget-object v3, p0, LF2/c;->i:LG1/G;

    .line 15
    .line 16
    invoke-virtual {v3, v1}, LG1/G;->h(I)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    iget-object v4, p0, LF2/c;->i:LG1/G;

    .line 21
    .line 22
    invoke-virtual {v4, v1}, LG1/G;->h(I)I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-static {v2, v3, v4, v0}, LF2/c$b;->h(IIII)I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, LG1/G;->h(I)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iget-object v2, p0, LF2/c;->i:LG1/G;

    .line 37
    .line 38
    invoke-virtual {v2, v1}, LG1/G;->h(I)I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    iget-object v3, p0, LF2/c;->i:LG1/G;

    .line 43
    .line 44
    invoke-virtual {v3, v1}, LG1/G;->h(I)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    iget-object v4, p0, LF2/c;->i:LG1/G;

    .line 49
    .line 50
    invoke-virtual {v4, v1}, LG1/G;->h(I)I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    invoke-static {v2, v3, v4}, LF2/c$b;->g(III)I

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    iget-object v2, p0, LF2/c;->i:LG1/G;

    .line 59
    .line 60
    invoke-virtual {v2}, LG1/G;->g()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_0

    .line 65
    .line 66
    or-int/lit8 v0, v0, 0x4

    .line 67
    .line 68
    :cond_0
    move v9, v0

    .line 69
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 70
    .line 71
    invoke-virtual {v0}, LG1/G;->g()Z

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 76
    .line 77
    invoke-virtual {v0, v1}, LG1/G;->h(I)I

    .line 78
    .line 79
    .line 80
    move-result v10

    .line 81
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, LG1/G;->h(I)I

    .line 84
    .line 85
    .line 86
    move-result v11

    .line 87
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 88
    .line 89
    invoke-virtual {v0, v1}, LG1/G;->h(I)I

    .line 90
    .line 91
    .line 92
    move-result v12

    .line 93
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 94
    .line 95
    const/16 v1, 0x8

    .line 96
    .line 97
    invoke-virtual {v0, v1}, LG1/G;->r(I)V

    .line 98
    .line 99
    .line 100
    iget-object v5, p0, LF2/c;->n:LF2/c$b;

    .line 101
    .line 102
    invoke-virtual/range {v5 .. v12}, LF2/c$b;->q(IIZIIII)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method private G()V
    .locals 12

    .line 1
    iget-object v0, p0, LF2/c;->q:LF2/c$c;

    .line 2
    .line 3
    iget v1, v0, LF2/c$c;->d:I

    .line 4
    .line 5
    iget v0, v0, LF2/c$c;->b:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    mul-int/2addr v0, v2

    .line 9
    const/4 v3, 0x1

    .line 10
    sub-int/2addr v0, v3

    .line 11
    const-string v4, "Cea708Decoder"

    .line 12
    .line 13
    if-eq v1, v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v1, "DtvCcPacket ended prematurely; size is "

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LF2/c;->q:LF2/c$c;

    .line 26
    .line 27
    iget v1, v1, LF2/c$c;->b:I

    .line 28
    .line 29
    mul-int/2addr v1, v2

    .line 30
    sub-int/2addr v1, v3

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v1, ", but current index is "

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, LF2/c;->q:LF2/c$c;

    .line 40
    .line 41
    iget v1, v1, LF2/c$c;->d:I

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, " (sequence number "

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, LF2/c;->q:LF2/c$c;

    .line 52
    .line 53
    iget v1, v1, LF2/c$c;->a:I

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v1, ");"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v4, v0}, LG1/v;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 71
    .line 72
    iget-object v1, p0, LF2/c;->q:LF2/c$c;

    .line 73
    .line 74
    iget-object v5, v1, LF2/c$c;->c:[B

    .line 75
    .line 76
    iget v1, v1, LF2/c$c;->d:I

    .line 77
    .line 78
    invoke-virtual {v0, v5, v1}, LG1/G;->o([BI)V

    .line 79
    .line 80
    .line 81
    const/4 v0, 0x0

    .line 82
    :cond_1
    :goto_0
    iget-object v1, p0, LF2/c;->i:LG1/G;

    .line 83
    .line 84
    invoke-virtual {v1}, LG1/G;->b()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-lez v1, :cond_e

    .line 89
    .line 90
    iget-object v1, p0, LF2/c;->i:LG1/G;

    .line 91
    .line 92
    const/4 v5, 0x3

    .line 93
    invoke-virtual {v1, v5}, LG1/G;->h(I)I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    iget-object v5, p0, LF2/c;->i:LG1/G;

    .line 98
    .line 99
    const/4 v6, 0x5

    .line 100
    invoke-virtual {v5, v6}, LG1/G;->h(I)I

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    const/4 v6, 0x7

    .line 105
    if-ne v1, v6, :cond_2

    .line 106
    .line 107
    iget-object v1, p0, LF2/c;->i:LG1/G;

    .line 108
    .line 109
    invoke-virtual {v1, v2}, LG1/G;->r(I)V

    .line 110
    .line 111
    .line 112
    iget-object v1, p0, LF2/c;->i:LG1/G;

    .line 113
    .line 114
    const/4 v7, 0x6

    .line 115
    invoke-virtual {v1, v7}, LG1/G;->h(I)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-ge v1, v6, :cond_2

    .line 120
    .line 121
    new-instance v6, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    const-string v7, "Invalid extended service number: "

    .line 127
    .line 128
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    invoke-static {v4, v6}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    :cond_2
    if-nez v5, :cond_3

    .line 142
    .line 143
    if-eqz v1, :cond_e

    .line 144
    .line 145
    new-instance v2, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 148
    .line 149
    .line 150
    const-string v3, "serviceNumber is non-zero ("

    .line 151
    .line 152
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string v1, ") when blockSize is 0"

    .line 159
    .line 160
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-static {v4, v1}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    goto/16 :goto_3

    .line 171
    .line 172
    :cond_3
    iget v6, p0, LF2/c;->l:I

    .line 173
    .line 174
    if-eq v1, v6, :cond_4

    .line 175
    .line 176
    iget-object v1, p0, LF2/c;->i:LG1/G;

    .line 177
    .line 178
    invoke-virtual {v1, v5}, LG1/G;->s(I)V

    .line 179
    .line 180
    .line 181
    goto :goto_0

    .line 182
    :cond_4
    iget-object v1, p0, LF2/c;->i:LG1/G;

    .line 183
    .line 184
    invoke-virtual {v1}, LG1/G;->e()I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    mul-int/lit8 v5, v5, 0x8

    .line 189
    .line 190
    add-int/2addr v1, v5

    .line 191
    :goto_1
    iget-object v5, p0, LF2/c;->i:LG1/G;

    .line 192
    .line 193
    invoke-virtual {v5}, LG1/G;->e()I

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    if-ge v5, v1, :cond_1

    .line 198
    .line 199
    iget-object v5, p0, LF2/c;->i:LG1/G;

    .line 200
    .line 201
    const/16 v6, 0x8

    .line 202
    .line 203
    invoke-virtual {v5, v6}, LG1/G;->h(I)I

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    const/16 v7, 0x10

    .line 208
    .line 209
    const/16 v8, 0xff

    .line 210
    .line 211
    const/16 v9, 0x9f

    .line 212
    .line 213
    const/16 v10, 0x7f

    .line 214
    .line 215
    const/16 v11, 0x1f

    .line 216
    .line 217
    if-eq v5, v7, :cond_9

    .line 218
    .line 219
    if-gt v5, v11, :cond_5

    .line 220
    .line 221
    invoke-direct {p0, v5}, LF2/c;->t(I)V

    .line 222
    .line 223
    .line 224
    goto :goto_1

    .line 225
    :cond_5
    if-gt v5, v10, :cond_6

    .line 226
    .line 227
    invoke-direct {p0, v5}, LF2/c;->y(I)V

    .line 228
    .line 229
    .line 230
    :goto_2
    move v0, v3

    .line 231
    goto :goto_1

    .line 232
    :cond_6
    if-gt v5, v9, :cond_7

    .line 233
    .line 234
    invoke-direct {p0, v5}, LF2/c;->u(I)V

    .line 235
    .line 236
    .line 237
    goto :goto_2

    .line 238
    :cond_7
    if-gt v5, v8, :cond_8

    .line 239
    .line 240
    invoke-direct {p0, v5}, LF2/c;->z(I)V

    .line 241
    .line 242
    .line 243
    goto :goto_2

    .line 244
    :cond_8
    new-instance v6, Ljava/lang/StringBuilder;

    .line 245
    .line 246
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 247
    .line 248
    .line 249
    const-string v7, "Invalid base command: "

    .line 250
    .line 251
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    invoke-static {v4, v5}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    goto :goto_1

    .line 265
    :cond_9
    iget-object v5, p0, LF2/c;->i:LG1/G;

    .line 266
    .line 267
    invoke-virtual {v5, v6}, LG1/G;->h(I)I

    .line 268
    .line 269
    .line 270
    move-result v5

    .line 271
    if-gt v5, v11, :cond_a

    .line 272
    .line 273
    invoke-direct {p0, v5}, LF2/c;->v(I)V

    .line 274
    .line 275
    .line 276
    goto :goto_1

    .line 277
    :cond_a
    if-gt v5, v10, :cond_b

    .line 278
    .line 279
    invoke-direct {p0, v5}, LF2/c;->A(I)V

    .line 280
    .line 281
    .line 282
    goto :goto_2

    .line 283
    :cond_b
    if-gt v5, v9, :cond_c

    .line 284
    .line 285
    invoke-direct {p0, v5}, LF2/c;->w(I)V

    .line 286
    .line 287
    .line 288
    goto :goto_1

    .line 289
    :cond_c
    if-gt v5, v8, :cond_d

    .line 290
    .line 291
    invoke-direct {p0, v5}, LF2/c;->B(I)V

    .line 292
    .line 293
    .line 294
    goto :goto_2

    .line 295
    :cond_d
    new-instance v6, Ljava/lang/StringBuilder;

    .line 296
    .line 297
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 298
    .line 299
    .line 300
    const-string v7, "Invalid extended command: "

    .line 301
    .line 302
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v5

    .line 312
    invoke-static {v4, v5}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    goto :goto_1

    .line 316
    :cond_e
    :goto_3
    if-eqz v0, :cond_f

    .line 317
    .line 318
    invoke-direct {p0}, LF2/c;->s()Ljava/util/List;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    iput-object v0, p0, LF2/c;->o:Ljava/util/List;

    .line 323
    .line 324
    :cond_f
    return-void
.end method

.method private H()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/16 v1, 0x8

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, LF2/c;->m:[LF2/c$b;

    .line 7
    .line 8
    aget-object v1, v1, v0

    .line 9
    .line 10
    invoke-virtual {v1}, LF2/c$b;->l()V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void
.end method

.method private r()V
    .locals 1

    .line 1
    iget-object v0, p0, LF2/c;->q:LF2/c$c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0}, LF2/c;->G()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, LF2/c;->q:LF2/c$c;

    .line 11
    .line 12
    return-void
.end method

.method private s()Ljava/util/List;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    const/16 v3, 0x8

    .line 9
    .line 10
    if-ge v2, v3, :cond_1

    .line 11
    .line 12
    iget-object v3, p0, LF2/c;->m:[LF2/c$b;

    .line 13
    .line 14
    aget-object v3, v3, v2

    .line 15
    .line 16
    invoke-virtual {v3}, LF2/c$b;->j()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_0

    .line 21
    .line 22
    iget-object v3, p0, LF2/c;->m:[LF2/c$b;

    .line 23
    .line 24
    aget-object v3, v3, v2

    .line 25
    .line 26
    invoke-virtual {v3}, LF2/c$b;->k()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    iget-object v3, p0, LF2/c;->m:[LF2/c$b;

    .line 33
    .line 34
    aget-object v3, v3, v2

    .line 35
    .line 36
    invoke-virtual {v3}, LF2/c$b;->c()LF2/c$a;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    if-eqz v3, :cond_0

    .line 41
    .line 42
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-static {}, LF2/c$a;->b()Ljava/util/Comparator;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v0, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 53
    .line 54
    .line 55
    new-instance v2, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 62
    .line 63
    .line 64
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-ge v1, v3, :cond_2

    .line 69
    .line 70
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v3, LF2/c$a;

    .line 75
    .line 76
    iget-object v3, v3, LF2/c$a;->a:LF1/a;

    .line 77
    .line 78
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    add-int/lit8 v1, v1, 0x1

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    return-object v0
.end method

.method private t(I)V
    .locals 4

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-eq p1, v0, :cond_3

    .line 5
    .line 6
    const/16 v0, 0x8

    .line 7
    .line 8
    if-eq p1, v0, :cond_2

    .line 9
    .line 10
    packed-switch p1, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    const/16 v1, 0x11

    .line 14
    .line 15
    const-string v2, "Cea708Decoder"

    .line 16
    .line 17
    if-lt p1, v1, :cond_0

    .line 18
    .line 19
    const/16 v1, 0x17

    .line 20
    .line 21
    if-gt p1, v1, :cond_0

    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v3, "Currently unsupported COMMAND_EXT1 Command: "

    .line 29
    .line 30
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {v2, p1}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 44
    .line 45
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    const/16 v0, 0x18

    .line 50
    .line 51
    if-lt p1, v0, :cond_1

    .line 52
    .line 53
    const/16 v0, 0x1f

    .line 54
    .line 55
    if-gt p1, v0, :cond_1

    .line 56
    .line 57
    new-instance v0, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string v1, "Currently unsupported COMMAND_P16 Command: "

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {v2, p1}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 78
    .line 79
    const/16 v0, 0x10

    .line 80
    .line 81
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    const-string v1, "Invalid C0 command: "

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-static {v2, p1}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :pswitch_0
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 107
    .line 108
    const/16 v0, 0xa

    .line 109
    .line 110
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :pswitch_1
    invoke-direct {p0}, LF2/c;->H()V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_2
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 119
    .line 120
    invoke-virtual {p1}, LF2/c$b;->b()V

    .line 121
    .line 122
    .line 123
    return-void

    .line 124
    :cond_3
    invoke-direct {p0}, LF2/c;->s()Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    iput-object p1, p0, LF2/c;->o:Ljava/util/List;

    .line 129
    .line 130
    :cond_4
    :pswitch_2
    return-void

    .line 131
    :pswitch_data_0
    .packed-switch 0xc
        :pswitch_1
        :pswitch_0
        :pswitch_2
    .end packed-switch
.end method

.method private u(I)V
    .locals 4

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    packed-switch p1, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v1, "Invalid C1 command: "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string v0, "Cea708Decoder"

    .line 27
    .line 28
    invoke-static {v0, p1}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_1
    add-int/lit16 p1, p1, -0x98

    .line 33
    .line 34
    invoke-direct {p0, p1}, LF2/c;->x(I)V

    .line 35
    .line 36
    .line 37
    iget v0, p0, LF2/c;->r:I

    .line 38
    .line 39
    if-eq v0, p1, :cond_9

    .line 40
    .line 41
    iput p1, p0, LF2/c;->r:I

    .line 42
    .line 43
    iget-object v0, p0, LF2/c;->m:[LF2/c$b;

    .line 44
    .line 45
    aget-object p1, v0, p1

    .line 46
    .line 47
    iput-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_2
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 51
    .line 52
    invoke-virtual {p1}, LF2/c$b;->i()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-nez p1, :cond_0

    .line 57
    .line 58
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 59
    .line 60
    const/16 v0, 0x20

    .line 61
    .line 62
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_0
    invoke-direct {p0}, LF2/c;->F()V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :pswitch_3
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 71
    .line 72
    invoke-virtual {p1}, LF2/c$b;->i()Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-nez p1, :cond_1

    .line 77
    .line 78
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 79
    .line 80
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_1
    invoke-direct {p0}, LF2/c;->E()V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :pswitch_4
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 89
    .line 90
    invoke-virtual {p1}, LF2/c$b;->i()Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-nez p1, :cond_2

    .line 95
    .line 96
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 97
    .line 98
    const/16 v0, 0x18

    .line 99
    .line 100
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_2
    invoke-direct {p0}, LF2/c;->D()V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :pswitch_5
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 109
    .line 110
    invoke-virtual {p1}, LF2/c$b;->i()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-nez p1, :cond_3

    .line 115
    .line 116
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 117
    .line 118
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :cond_3
    invoke-direct {p0}, LF2/c;->C()V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :pswitch_6
    invoke-direct {p0}, LF2/c;->H()V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :pswitch_7
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 131
    .line 132
    invoke-virtual {p1, v1}, LG1/G;->r(I)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :goto_0
    :pswitch_8
    if-gt v2, v1, :cond_9

    .line 137
    .line 138
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 139
    .line 140
    invoke-virtual {p1}, LG1/G;->g()Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-eqz p1, :cond_4

    .line 145
    .line 146
    iget-object p1, p0, LF2/c;->m:[LF2/c$b;

    .line 147
    .line 148
    rsub-int/lit8 v0, v2, 0x8

    .line 149
    .line 150
    aget-object p1, p1, v0

    .line 151
    .line 152
    invoke-virtual {p1}, LF2/c$b;->l()V

    .line 153
    .line 154
    .line 155
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 156
    .line 157
    goto :goto_0

    .line 158
    :pswitch_9
    move p1, v2

    .line 159
    :goto_1
    if-gt p1, v1, :cond_9

    .line 160
    .line 161
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 162
    .line 163
    invoke-virtual {v0}, LG1/G;->g()Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_5

    .line 168
    .line 169
    iget-object v0, p0, LF2/c;->m:[LF2/c$b;

    .line 170
    .line 171
    rsub-int/lit8 v3, p1, 0x8

    .line 172
    .line 173
    aget-object v0, v0, v3

    .line 174
    .line 175
    invoke-virtual {v0}, LF2/c$b;->k()Z

    .line 176
    .line 177
    .line 178
    move-result v3

    .line 179
    xor-int/2addr v3, v2

    .line 180
    invoke-virtual {v0, v3}, LF2/c$b;->p(Z)V

    .line 181
    .line 182
    .line 183
    :cond_5
    add-int/lit8 p1, p1, 0x1

    .line 184
    .line 185
    goto :goto_1

    .line 186
    :goto_2
    :pswitch_a
    if-gt v2, v1, :cond_9

    .line 187
    .line 188
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 189
    .line 190
    invoke-virtual {p1}, LG1/G;->g()Z

    .line 191
    .line 192
    .line 193
    move-result p1

    .line 194
    if-eqz p1, :cond_6

    .line 195
    .line 196
    iget-object p1, p0, LF2/c;->m:[LF2/c$b;

    .line 197
    .line 198
    rsub-int/lit8 v0, v2, 0x8

    .line 199
    .line 200
    aget-object p1, p1, v0

    .line 201
    .line 202
    const/4 v0, 0x0

    .line 203
    invoke-virtual {p1, v0}, LF2/c$b;->p(Z)V

    .line 204
    .line 205
    .line 206
    :cond_6
    add-int/lit8 v2, v2, 0x1

    .line 207
    .line 208
    goto :goto_2

    .line 209
    :pswitch_b
    move p1, v2

    .line 210
    :goto_3
    if-gt p1, v1, :cond_9

    .line 211
    .line 212
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 213
    .line 214
    invoke-virtual {v0}, LG1/G;->g()Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-eqz v0, :cond_7

    .line 219
    .line 220
    iget-object v0, p0, LF2/c;->m:[LF2/c$b;

    .line 221
    .line 222
    rsub-int/lit8 v3, p1, 0x8

    .line 223
    .line 224
    aget-object v0, v0, v3

    .line 225
    .line 226
    invoke-virtual {v0, v2}, LF2/c$b;->p(Z)V

    .line 227
    .line 228
    .line 229
    :cond_7
    add-int/lit8 p1, p1, 0x1

    .line 230
    .line 231
    goto :goto_3

    .line 232
    :goto_4
    :pswitch_c
    if-gt v2, v1, :cond_9

    .line 233
    .line 234
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 235
    .line 236
    invoke-virtual {p1}, LG1/G;->g()Z

    .line 237
    .line 238
    .line 239
    move-result p1

    .line 240
    if-eqz p1, :cond_8

    .line 241
    .line 242
    iget-object p1, p0, LF2/c;->m:[LF2/c$b;

    .line 243
    .line 244
    rsub-int/lit8 v0, v2, 0x8

    .line 245
    .line 246
    aget-object p1, p1, v0

    .line 247
    .line 248
    invoke-virtual {p1}, LF2/c$b;->e()V

    .line 249
    .line 250
    .line 251
    :cond_8
    add-int/lit8 v2, v2, 0x1

    .line 252
    .line 253
    goto :goto_4

    .line 254
    :pswitch_d
    add-int/lit8 p1, p1, -0x80

    .line 255
    .line 256
    iget v0, p0, LF2/c;->r:I

    .line 257
    .line 258
    if-eq v0, p1, :cond_9

    .line 259
    .line 260
    iput p1, p0, LF2/c;->r:I

    .line 261
    .line 262
    iget-object v0, p0, LF2/c;->m:[LF2/c$b;

    .line 263
    .line 264
    aget-object p1, v0, p1

    .line 265
    .line 266
    iput-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 267
    .line 268
    :cond_9
    :pswitch_e
    return-void

    .line 269
    :pswitch_data_0
    .packed-switch 0x80
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_e
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method private v(I)V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    if-gt p1, v0, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/16 v0, 0xf

    .line 6
    .line 7
    if-gt p1, v0, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 10
    .line 11
    const/16 v0, 0x8

    .line 12
    .line 13
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    const/16 v0, 0x17

    .line 18
    .line 19
    if-gt p1, v0, :cond_2

    .line 20
    .line 21
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 22
    .line 23
    const/16 v0, 0x10

    .line 24
    .line 25
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_2
    const/16 v0, 0x1f

    .line 30
    .line 31
    if-gt p1, v0, :cond_3

    .line 32
    .line 33
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 34
    .line 35
    const/16 v0, 0x18

    .line 36
    .line 37
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 38
    .line 39
    .line 40
    :cond_3
    :goto_0
    return-void
.end method

.method private w(I)V
    .locals 1

    .line 1
    const/16 v0, 0x87

    .line 2
    .line 3
    if-gt p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 6
    .line 7
    const/16 v0, 0x20

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/16 v0, 0x8f

    .line 14
    .line 15
    if-gt p1, v0, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 18
    .line 19
    const/16 v0, 0x28

    .line 20
    .line 21
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    const/16 v0, 0x9f

    .line 26
    .line 27
    if-gt p1, v0, :cond_2

    .line 28
    .line 29
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 30
    .line 31
    const/4 v0, 0x2

    .line 32
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 36
    .line 37
    const/4 v0, 0x6

    .line 38
    invoke-virtual {p1, v0}, LG1/G;->h(I)I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 43
    .line 44
    mul-int/lit8 p1, p1, 0x8

    .line 45
    .line 46
    invoke-virtual {v0, p1}, LG1/G;->r(I)V

    .line 47
    .line 48
    .line 49
    :cond_2
    return-void
.end method

.method private x(I)V
    .locals 11

    .line 1
    iget-object v0, p0, LF2/c;->m:[LF2/c$b;

    .line 2
    .line 3
    aget-object v1, v0, p1

    .line 4
    .line 5
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 12
    .line 13
    invoke-virtual {p1}, LG1/G;->g()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, LG1/G;->r(I)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, LF2/c;->i:LG1/G;

    .line 23
    .line 24
    const/4 v3, 0x3

    .line 25
    invoke-virtual {p1, v3}, LG1/G;->h(I)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iget-object v4, p0, LF2/c;->i:LG1/G;

    .line 30
    .line 31
    invoke-virtual {v4}, LG1/G;->g()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    iget-object v5, p0, LF2/c;->i:LG1/G;

    .line 36
    .line 37
    const/4 v6, 0x7

    .line 38
    invoke-virtual {v5, v6}, LG1/G;->h(I)I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    iget-object v6, p0, LF2/c;->i:LG1/G;

    .line 43
    .line 44
    const/16 v7, 0x8

    .line 45
    .line 46
    invoke-virtual {v6, v7}, LG1/G;->h(I)I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    iget-object v7, p0, LF2/c;->i:LG1/G;

    .line 51
    .line 52
    const/4 v8, 0x4

    .line 53
    invoke-virtual {v7, v8}, LG1/G;->h(I)I

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    iget-object v9, p0, LF2/c;->i:LG1/G;

    .line 58
    .line 59
    invoke-virtual {v9, v8}, LG1/G;->h(I)I

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    iget-object v9, p0, LF2/c;->i:LG1/G;

    .line 64
    .line 65
    invoke-virtual {v9, v0}, LG1/G;->r(I)V

    .line 66
    .line 67
    .line 68
    iget-object v9, p0, LF2/c;->i:LG1/G;

    .line 69
    .line 70
    const/4 v10, 0x6

    .line 71
    invoke-virtual {v9, v10}, LG1/G;->r(I)V

    .line 72
    .line 73
    .line 74
    iget-object v9, p0, LF2/c;->i:LG1/G;

    .line 75
    .line 76
    invoke-virtual {v9, v0}, LG1/G;->r(I)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 80
    .line 81
    invoke-virtual {v0, v3}, LG1/G;->h(I)I

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    iget-object v0, p0, LF2/c;->i:LG1/G;

    .line 86
    .line 87
    invoke-virtual {v0, v3}, LG1/G;->h(I)I

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    move v3, v8

    .line 92
    move v8, v7

    .line 93
    move v7, v3

    .line 94
    move v3, p1

    .line 95
    invoke-virtual/range {v1 .. v10}, LF2/c$b;->f(ZIZIIIIII)V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method private y(I)V
    .locals 1

    .line 1
    const/16 v0, 0x7f

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LF2/c;->n:LF2/c$b;

    .line 6
    .line 7
    const/16 v0, 0x266b

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LF2/c$b;->a(C)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, LF2/c;->n:LF2/c$b;

    .line 14
    .line 15
    and-int/lit16 p1, p1, 0xff

    .line 16
    .line 17
    int-to-char p1, p1

    .line 18
    invoke-virtual {v0, p1}, LF2/c$b;->a(C)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private z(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LF2/c;->n:LF2/c$b;

    .line 2
    .line 3
    and-int/lit16 p1, p1, 0xff

    .line 4
    .line 5
    int-to-char p1, p1

    .line 6
    invoke-virtual {v0, p1}, LF2/c$b;->a(C)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic a()V
    .locals 0

    .line 1
    invoke-super {p0}, LF2/e;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic c(J)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, LF2/e;->c(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public flush()V
    .locals 3

    .line 1
    invoke-super {p0}, LF2/e;->flush()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LF2/c;->o:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, LF2/c;->p:Ljava/util/List;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput v1, p0, LF2/c;->r:I

    .line 11
    .line 12
    iget-object v2, p0, LF2/c;->m:[LF2/c$b;

    .line 13
    .line 14
    aget-object v1, v2, v1

    .line 15
    .line 16
    iput-object v1, p0, LF2/c;->n:LF2/c$b;

    .line 17
    .line 18
    invoke-direct {p0}, LF2/c;->H()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LF2/c;->q:LF2/c$c;

    .line 22
    .line 23
    return-void
.end method

.method protected h()LE2/j;
    .locals 2

    .line 1
    iget-object v0, p0, LF2/c;->o:Ljava/util/List;

    .line 2
    .line 3
    iput-object v0, p0, LF2/c;->p:Ljava/util/List;

    .line 4
    .line 5
    new-instance v1, LF2/f;

    .line 6
    .line 7
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/List;

    .line 12
    .line 13
    invoke-direct {v1, v0}, LF2/f;-><init>(Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-object v1
.end method

.method protected i(LE2/o;)V
    .locals 8

    .line 1
    iget-object p1, p1, LK1/f;->t:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LF2/c;->h:LG1/H;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {v1, v0, p1}, LG1/H;->Z([BI)V

    .line 20
    .line 21
    .line 22
    :cond_0
    :goto_0
    iget-object p1, p0, LF2/c;->h:LG1/H;

    .line 23
    .line 24
    invoke-virtual {p1}, LG1/H;->a()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    const/4 v0, 0x3

    .line 29
    if-lt p1, v0, :cond_9

    .line 30
    .line 31
    iget-object p1, p0, LF2/c;->h:LG1/H;

    .line 32
    .line 33
    invoke-virtual {p1}, LG1/H;->M()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    and-int/lit8 v1, p1, 0x3

    .line 38
    .line 39
    const/4 v2, 0x4

    .line 40
    and-int/2addr p1, v2

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x1

    .line 43
    if-ne p1, v2, :cond_1

    .line 44
    .line 45
    move p1, v4

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move p1, v3

    .line 48
    :goto_1
    iget-object v5, p0, LF2/c;->h:LG1/H;

    .line 49
    .line 50
    invoke-virtual {v5}, LG1/H;->M()I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    int-to-byte v5, v5

    .line 55
    iget-object v6, p0, LF2/c;->h:LG1/H;

    .line 56
    .line 57
    invoke-virtual {v6}, LG1/H;->M()I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    int-to-byte v6, v6

    .line 62
    const/4 v7, 0x2

    .line 63
    if-eq v1, v7, :cond_2

    .line 64
    .line 65
    if-eq v1, v0, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    if-nez p1, :cond_3

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    const-string p1, "Cea708Decoder"

    .line 72
    .line 73
    if-ne v1, v0, :cond_6

    .line 74
    .line 75
    invoke-direct {p0}, LF2/c;->r()V

    .line 76
    .line 77
    .line 78
    and-int/lit16 v0, v5, 0xc0

    .line 79
    .line 80
    shr-int/lit8 v0, v0, 0x6

    .line 81
    .line 82
    iget v1, p0, LF2/c;->j:I

    .line 83
    .line 84
    const/4 v3, -0x1

    .line 85
    if-eq v1, v3, :cond_4

    .line 86
    .line 87
    add-int/lit8 v1, v1, 0x1

    .line 88
    .line 89
    rem-int/2addr v1, v2

    .line 90
    if-eq v0, v1, :cond_4

    .line 91
    .line 92
    invoke-direct {p0}, LF2/c;->H()V

    .line 93
    .line 94
    .line 95
    new-instance v1, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    const-string v2, "Sequence number discontinuity. previous="

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    iget v2, p0, LF2/c;->j:I

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v2, " current="

    .line 111
    .line 112
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-static {p1, v1}, LG1/v;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    :cond_4
    iput v0, p0, LF2/c;->j:I

    .line 126
    .line 127
    and-int/lit8 p1, v5, 0x3f

    .line 128
    .line 129
    if-nez p1, :cond_5

    .line 130
    .line 131
    const/16 p1, 0x40

    .line 132
    .line 133
    :cond_5
    new-instance v1, LF2/c$c;

    .line 134
    .line 135
    invoke-direct {v1, v0, p1}, LF2/c$c;-><init>(II)V

    .line 136
    .line 137
    .line 138
    iput-object v1, p0, LF2/c;->q:LF2/c$c;

    .line 139
    .line 140
    iget-object p1, v1, LF2/c$c;->c:[B

    .line 141
    .line 142
    iget v0, v1, LF2/c$c;->d:I

    .line 143
    .line 144
    add-int/lit8 v2, v0, 0x1

    .line 145
    .line 146
    iput v2, v1, LF2/c$c;->d:I

    .line 147
    .line 148
    aput-byte v6, p1, v0

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_6
    if-ne v1, v7, :cond_7

    .line 152
    .line 153
    move v3, v4

    .line 154
    :cond_7
    invoke-static {v3}, LG1/a;->a(Z)V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, LF2/c;->q:LF2/c$c;

    .line 158
    .line 159
    if-nez v0, :cond_8

    .line 160
    .line 161
    const-string v0, "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START"

    .line 162
    .line 163
    invoke-static {p1, v0}, LG1/v;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    goto/16 :goto_0

    .line 167
    .line 168
    :cond_8
    iget-object p1, v0, LF2/c$c;->c:[B

    .line 169
    .line 170
    iget v1, v0, LF2/c$c;->d:I

    .line 171
    .line 172
    add-int/lit8 v2, v1, 0x1

    .line 173
    .line 174
    iput v2, v0, LF2/c$c;->d:I

    .line 175
    .line 176
    aput-byte v5, p1, v1

    .line 177
    .line 178
    add-int/2addr v1, v7

    .line 179
    iput v1, v0, LF2/c$c;->d:I

    .line 180
    .line 181
    aput-byte v6, p1, v2

    .line 182
    .line 183
    :goto_2
    iget-object p1, p0, LF2/c;->q:LF2/c$c;

    .line 184
    .line 185
    iget v0, p1, LF2/c$c;->d:I

    .line 186
    .line 187
    iget p1, p1, LF2/c$c;->b:I

    .line 188
    .line 189
    mul-int/2addr p1, v7

    .line 190
    sub-int/2addr p1, v4

    .line 191
    if-ne v0, p1, :cond_0

    .line 192
    .line 193
    invoke-direct {p0}, LF2/c;->r()V

    .line 194
    .line 195
    .line 196
    goto/16 :goto_0

    .line 197
    .line 198
    :cond_9
    return-void
.end method

.method public bridge synthetic j()LE2/o;
    .locals 1

    .line 1
    invoke-super {p0}, LF2/e;->j()LE2/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic k()LE2/p;
    .locals 1

    .line 1
    invoke-super {p0}, LF2/e;->k()LE2/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected n()Z
    .locals 2

    .line 1
    iget-object v0, p0, LF2/c;->o:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, LF2/c;->p:Ljava/util/List;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public bridge synthetic o(LE2/o;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, LF2/e;->o(LE2/o;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
