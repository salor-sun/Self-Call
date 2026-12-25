.class public final Lub/T$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lub/T;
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
    invoke-direct {p0}, Lub/T$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(Lub/T$a;Lrb/l0;)Lic/G0;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lub/T$a;->c(Lrb/l0;)Lic/G0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final c(Lrb/l0;)Lic/G0;
    .locals 1

    .line 1
    invoke-interface {p1}, Lrb/l0;->y()Lrb/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-interface {p1}, Lrb/l0;->M()Lic/d0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lic/G0;->f(Lic/S;)Lic/G0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method


# virtual methods
.method public final b(Lhc/n;Lrb/l0;Lrb/d;)Lub/Q;
    .locals 22

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    move-object/from16 v9, p3

    .line 4
    .line 5
    const-string v0, "storageManager"

    .line 6
    .line 7
    move-object/from16 v1, p1

    .line 8
    .line 9
    invoke-static {v1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "typeAliasDescriptor"

    .line 13
    .line 14
    invoke-static {v2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "constructor"

    .line 18
    .line 19
    invoke-static {v9, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    move-object/from16 v10, p0

    .line 23
    .line 24
    invoke-direct {v10, v2}, Lub/T$a;->c(Lrb/l0;)Lic/G0;

    .line 25
    .line 26
    .line 27
    move-result-object v11

    .line 28
    const/4 v12, 0x0

    .line 29
    if-nez v11, :cond_0

    .line 30
    .line 31
    return-object v12

    .line 32
    :cond_0
    invoke-interface {v9, v11}, Lrb/d;->c(Lic/G0;)Lrb/d;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    if-nez v3, :cond_1

    .line 37
    .line 38
    return-object v12

    .line 39
    :cond_1
    new-instance v13, Lub/T;

    .line 40
    .line 41
    invoke-interface {v9}, Lsb/a;->getAnnotations()Lsb/h;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-interface {v9}, Lrb/b;->l()Lrb/b$a;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    const-string v0, "getKind(...)"

    .line 50
    .line 51
    invoke-static {v6, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v2}, Lrb/p;->m()Lrb/h0;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    const-string v0, "getSource(...)"

    .line 59
    .line 60
    invoke-static {v7, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const/4 v8, 0x0

    .line 64
    const/4 v4, 0x0

    .line 65
    move-object v0, v13

    .line 66
    invoke-direct/range {v0 .. v8}, Lub/T;-><init>(Lhc/n;Lrb/l0;Lrb/d;Lub/Q;Lsb/h;Lrb/b$a;Lrb/h0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v9}, Lrb/a;->k()Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v13, v0, v11}, Lub/s;->V0(Lrb/z;Ljava/util/List;Lic/G0;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v18

    .line 77
    if-nez v18, :cond_2

    .line 78
    .line 79
    return-object v12

    .line 80
    :cond_2
    invoke-interface {v3}, Lrb/l;->e()Lic/S;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Lic/S;->X0()Lic/M0;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-static {v0}, Lic/L;->c(Lic/S;)Lic/d0;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-interface/range {p2 .. p2}, Lrb/h;->r()Lic/d0;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    const-string v2, "getDefaultType(...)"

    .line 97
    .line 98
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-static {v0, v1}, Lic/h0;->j(Lic/d0;Lic/d0;)Lic/d0;

    .line 102
    .line 103
    .line 104
    move-result-object v19

    .line 105
    invoke-interface {v9}, Lrb/a;->Q()Lrb/c0;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    if-eqz v0, :cond_3

    .line 110
    .line 111
    invoke-interface {v0}, Lrb/s0;->getType()Lic/S;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    sget-object v1, Lic/N0;->u:Lic/N0;

    .line 116
    .line 117
    invoke-virtual {v11, v0, v1}, Lic/G0;->n(Lic/S;Lic/N0;)Lic/S;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    sget-object v1, Lsb/h;->m:Lsb/h$a;

    .line 122
    .line 123
    invoke-virtual {v1}, Lsb/h$a;->b()Lsb/h;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-static {v13, v0, v1}, LUb/h;->i(Lrb/a;Lic/S;Lsb/h;)Lrb/c0;

    .line 128
    .line 129
    .line 130
    move-result-object v12

    .line 131
    :cond_3
    move-object v14, v12

    .line 132
    invoke-interface/range {p2 .. p2}, Lrb/l0;->y()Lrb/e;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_6

    .line 137
    .line 138
    invoke-interface {v9}, Lrb/a;->B0()Ljava/util/List;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    const-string v2, "getContextReceiverParameters(...)"

    .line 143
    .line 144
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    new-instance v2, Ljava/util/ArrayList;

    .line 148
    .line 149
    const/16 v3, 0xa

    .line 150
    .line 151
    invoke-static {v1, v3}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    const/4 v3, 0x0

    .line 163
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 164
    .line 165
    .line 166
    move-result v4

    .line 167
    if-eqz v4, :cond_5

    .line 168
    .line 169
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    add-int/lit8 v5, v3, 0x1

    .line 174
    .line 175
    if-gez v3, :cond_4

    .line 176
    .line 177
    invoke-static {}, LNa/u;->v()V

    .line 178
    .line 179
    .line 180
    :cond_4
    check-cast v4, Lrb/c0;

    .line 181
    .line 182
    invoke-interface {v4}, Lrb/s0;->getType()Lic/S;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    sget-object v7, Lic/N0;->u:Lic/N0;

    .line 187
    .line 188
    invoke-virtual {v11, v6, v7}, Lic/G0;->n(Lic/S;Lic/N0;)Lic/S;

    .line 189
    .line 190
    .line 191
    move-result-object v6

    .line 192
    invoke-interface {v4}, Lrb/c0;->getValue()Lcc/g;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    const-string v7, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver"

    .line 197
    .line 198
    invoke-static {v4, v7}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    check-cast v4, Lcc/f;

    .line 202
    .line 203
    invoke-interface {v4}, Lcc/f;->a()LQb/f;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    sget-object v7, Lsb/h;->m:Lsb/h$a;

    .line 208
    .line 209
    invoke-virtual {v7}, Lsb/h$a;->b()Lsb/h;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    invoke-static {v0, v6, v4, v7, v3}, LUb/h;->c(Lrb/e;Lic/S;LQb/f;Lsb/h;I)Lrb/c0;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move v3, v5

    .line 221
    goto :goto_0

    .line 222
    :cond_5
    :goto_1
    move-object/from16 v16, v2

    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_6
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    goto :goto_1

    .line 230
    :goto_2
    invoke-interface/range {p2 .. p2}, Lrb/i;->u()Ljava/util/List;

    .line 231
    .line 232
    .line 233
    move-result-object v17

    .line 234
    sget-object v20, Lrb/E;->r:Lrb/E;

    .line 235
    .line 236
    invoke-interface/range {p2 .. p2}, Lrb/D;->g()Lrb/u;

    .line 237
    .line 238
    .line 239
    move-result-object v21

    .line 240
    const/4 v15, 0x0

    .line 241
    invoke-virtual/range {v13 .. v21}, Lub/s;->Y0(Lrb/c0;Lrb/c0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lic/S;Lrb/E;Lrb/u;)Lub/s;

    .line 242
    .line 243
    .line 244
    return-object v13
.end method
