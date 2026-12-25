.class public final Llb/y0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lib/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llb/y0$a;
    }
.end annotation


# static fields
.field static final synthetic v:[Lib/k;


# instance fields
.field private final q:Llb/A;

.field private final r:I

.field private final s:Lib/j$a;

.field private final t:Llb/a1$a;

.field private final u:Llb/a1$a;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lbb/x;

    .line 2
    .line 3
    const-class v1, Llb/y0;

    .line 4
    .line 5
    const-string v2, "descriptor"

    .line 6
    .line 7
    const-string v3, "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lbb/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lbb/E;->j(Lbb/w;)Lib/m;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v2, Lbb/x;

    .line 18
    .line 19
    const-string v3, "annotations"

    .line 20
    .line 21
    const-string v5, "getAnnotations()Ljava/util/List;"

    .line 22
    .line 23
    invoke-direct {v2, v1, v3, v5, v4}, Lbb/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {v2}, Lbb/E;->j(Lbb/w;)Lib/m;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const/4 v2, 0x2

    .line 31
    new-array v2, v2, [Lib/k;

    .line 32
    .line 33
    aput-object v0, v2, v4

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    aput-object v1, v2, v0

    .line 37
    .line 38
    sput-object v2, Llb/y0;->v:[Lib/k;

    .line 39
    .line 40
    return-void
.end method

.method public constructor <init>(Llb/A;ILib/j$a;Lab/a;)V
    .locals 1

    .line 1
    const-string v0, "callable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "kind"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "computeDescriptor"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Llb/y0;->q:Llb/A;

    .line 20
    .line 21
    iput p2, p0, Llb/y0;->r:I

    .line 22
    .line 23
    iput-object p3, p0, Llb/y0;->s:Lib/j$a;

    .line 24
    .line 25
    invoke-static {p4}, Llb/a1;->b(Lab/a;)Llb/a1$a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Llb/y0;->t:Llb/a1$a;

    .line 30
    .line 31
    new-instance p1, Llb/w0;

    .line 32
    .line 33
    invoke-direct {p1, p0}, Llb/w0;-><init>(Llb/y0;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, Llb/a1;->b(Lab/a;)Llb/a1$a;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Llb/y0;->u:Llb/a1$a;

    .line 41
    .line 42
    return-void
.end method

.method private static final c(Llb/y0;)Ljava/lang/reflect/Type;
    .locals 6

    .line 1
    invoke-direct {p0}, Llb/y0;->v()Lrb/W;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lrb/c0;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, Llb/y0;->q:Llb/A;

    .line 10
    .line 11
    invoke-virtual {v1}, Llb/A;->e0()Lrb/b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Llb/j1;->i(Lrb/a;)Lrb/c0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Llb/y0;->q:Llb/A;

    .line 26
    .line 27
    invoke-virtual {v1}, Llb/A;->e0()Lrb/b;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v1}, Lrb/b;->l()Lrb/b$a;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v2, Lrb/b$a;->r:Lrb/b$a;

    .line 36
    .line 37
    if-ne v1, v2, :cond_1

    .line 38
    .line 39
    iget-object p0, p0, Llb/y0;->q:Llb/A;

    .line 40
    .line 41
    invoke-virtual {p0}, Llb/A;->e0()Lrb/b;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p0}, Lrb/n;->b()Lrb/m;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 50
    .line 51
    invoke-static {p0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast p0, Lrb/e;

    .line 55
    .line 56
    invoke-static {p0}, Llb/j1;->q(Lrb/e;)Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    if-eqz p0, :cond_0

    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_0
    new-instance p0, Llb/Y0;

    .line 64
    .line 65
    new-instance v1, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v2, "Cannot determine receiver Java type of inherited declaration: "

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-direct {p0, v0}, Llb/Y0;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p0

    .line 86
    :cond_1
    iget-object v0, p0, Llb/y0;->q:Llb/A;

    .line 87
    .line 88
    invoke-virtual {v0}, Llb/A;->b0()Lmb/h;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    instance-of v1, v0, Lmb/n;

    .line 93
    .line 94
    const/4 v2, 0x0

    .line 95
    if-eqz v1, :cond_3

    .line 96
    .line 97
    iget-object v1, p0, Llb/y0;->q:Llb/A;

    .line 98
    .line 99
    invoke-virtual {v1}, Llb/A;->h0()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_2

    .line 104
    .line 105
    check-cast v0, Lmb/n;

    .line 106
    .line 107
    invoke-virtual {p0}, Llb/y0;->getIndex()I

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    add-int/lit8 v1, v1, 0x1

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Lmb/n;->g(I)Lhb/f;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v0, v2}, Lmb/n;->g(I)Lhb/f;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v3}, Lhb/d;->o()I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    add-int/lit8 v3, v3, 0x1

    .line 126
    .line 127
    invoke-virtual {v0}, Lmb/n;->a()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    new-instance v4, Lhb/f;

    .line 132
    .line 133
    invoke-virtual {v1}, Lhb/d;->n()I

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    sub-int/2addr v5, v3

    .line 138
    invoke-virtual {v1}, Lhb/d;->o()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    sub-int/2addr v1, v3

    .line 143
    invoke-direct {v4, v5, v1}, Lhb/f;-><init>(II)V

    .line 144
    .line 145
    .line 146
    invoke-static {v0, v4}, LNa/u;->L0(Ljava/util/List;Lhb/f;)Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    goto :goto_0

    .line 151
    :cond_2
    check-cast v0, Lmb/n;

    .line 152
    .line 153
    invoke-virtual {p0}, Llb/y0;->getIndex()I

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    invoke-virtual {v0, v1}, Lmb/n;->g(I)Lhb/f;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v0}, Lmb/n;->a()Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-static {v0, v1}, LNa/u;->L0(Ljava/util/List;Lhb/f;)Ljava/util/List;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    :goto_0
    new-array v1, v2, [Ljava/lang/reflect/Type;

    .line 170
    .line 171
    invoke-interface {v0, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    check-cast v0, [Ljava/lang/reflect/Type;

    .line 176
    .line 177
    array-length v1, v0

    .line 178
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    check-cast v0, [Ljava/lang/reflect/Type;

    .line 183
    .line 184
    invoke-direct {p0, v0}, Llb/y0;->q([Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    return-object p0

    .line 189
    :cond_3
    instance-of v1, v0, Lmb/n$b;

    .line 190
    .line 191
    if-eqz v1, :cond_4

    .line 192
    .line 193
    check-cast v0, Lmb/n$b;

    .line 194
    .line 195
    invoke-virtual {v0}, Lmb/n$b;->f()Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {p0}, Llb/y0;->getIndex()I

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    check-cast v0, Ljava/util/Collection;

    .line 208
    .line 209
    new-array v1, v2, [Ljava/lang/Class;

    .line 210
    .line 211
    invoke-interface {v0, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    check-cast v0, [Ljava/lang/Class;

    .line 216
    .line 217
    array-length v1, v0

    .line 218
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    check-cast v0, [Ljava/lang/reflect/Type;

    .line 223
    .line 224
    invoke-direct {p0, v0}, Llb/y0;->q([Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    return-object p0

    .line 229
    :cond_4
    invoke-interface {v0}, Lmb/h;->a()Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-virtual {p0}, Llb/y0;->getIndex()I

    .line 234
    .line 235
    .line 236
    move-result p0

    .line 237
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    check-cast p0, Ljava/lang/reflect/Type;

    .line 242
    .line 243
    return-object p0
.end method

.method static synthetic g(Llb/y0;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Llb/y0;->p(Llb/y0;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic o(Llb/y0;)Ljava/lang/reflect/Type;
    .locals 0

    .line 1
    invoke-static {p0}, Llb/y0;->c(Llb/y0;)Ljava/lang/reflect/Type;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final p(Llb/y0;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0}, Llb/y0;->v()Lrb/W;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Llb/j1;->e(Lsb/a;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private final varargs q([Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;
    .locals 2

    .line 1
    array-length v0, p1

    .line 2
    if-eqz v0, :cond_1

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Llb/y0$a;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Llb/y0$a;-><init>([Ljava/lang/reflect/Type;)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    invoke-static {p1}, LNa/n;->v0([Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Ljava/lang/reflect/Type;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_1
    new-instance p1, LZa/b;

    .line 21
    .line 22
    const-string v0, "Expected at least 1 type for compound type"

    .line 23
    .line 24
    invoke-direct {p1, v0}, LZa/b;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1
.end method

.method private final v()Lrb/W;
    .locals 3

    .line 1
    iget-object v0, p0, Llb/y0;->t:Llb/a1$a;

    .line 2
    .line 3
    sget-object v1, Llb/y0;->v:[Lib/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-virtual {v0, p0, v1}, Llb/a1$b;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "getValue(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Lrb/W;

    .line 18
    .line 19
    return-object v0
.end method


# virtual methods
.method public C()Z
    .locals 2

    .line 1
    invoke-direct {p0}, Llb/y0;->v()Lrb/W;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lrb/t0;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lrb/t0;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-static {v0}, LYb/e;->f(Lrb/t0;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_1
    const/4 v0, 0x0

    .line 21
    return v0
.end method

.method public a()Z
    .locals 2

    .line 1
    invoke-direct {p0}, Llb/y0;->v()Lrb/W;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lrb/t0;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lrb/t0;

    .line 10
    .line 11
    invoke-interface {v0}, Lrb/t0;->y0()Lic/S;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Llb/y0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Llb/y0;->q:Llb/A;

    .line 6
    .line 7
    check-cast p1, Llb/y0;

    .line 8
    .line 9
    iget-object v1, p1, Llb/y0;->q:Llb/A;

    .line 10
    .line 11
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Llb/y0;->getIndex()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1}, Llb/y0;->getIndex()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-ne v0, p1, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    return p1
.end method

.method public getAnnotations()Ljava/util/List;
    .locals 3

    .line 1
    iget-object v0, p0, Llb/y0;->u:Llb/a1$a;

    .line 2
    .line 3
    sget-object v1, Llb/y0;->v:[Lib/k;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    aget-object v1, v1, v2

    .line 7
    .line 8
    invoke-virtual {v0, p0, v1}, Llb/a1$b;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "getValue(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Ljava/util/List;

    .line 18
    .line 19
    return-object v0
.end method

.method public getIndex()I
    .locals 1

    .line 1
    iget v0, p0, Llb/y0;->r:I

    .line 2
    .line 3
    return v0
.end method

.method public getName()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-direct {p0}, Llb/y0;->v()Lrb/W;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lrb/t0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Lrb/t0;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-nez v0, :cond_1

    .line 15
    .line 16
    return-object v2

    .line 17
    :cond_1
    invoke-interface {v0}, Lrb/t0;->b()Lrb/a;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Lrb/a;->l0()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    return-object v2

    .line 28
    :cond_2
    invoke-interface {v0}, Lrb/J;->getName()LQb/f;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "getName(...)"

    .line 33
    .line 34
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, LQb/f;->m()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_3

    .line 42
    .line 43
    return-object v2

    .line 44
    :cond_3
    invoke-virtual {v0}, LQb/f;->f()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0
.end method

.method public getType()Lib/n;
    .locals 3

    .line 1
    new-instance v0, Llb/U0;

    .line 2
    .line 3
    invoke-direct {p0}, Llb/y0;->v()Lrb/W;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Lrb/s0;->getType()Lic/S;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "getType(...)"

    .line 12
    .line 13
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Llb/x0;

    .line 17
    .line 18
    invoke-direct {v2, p0}, Llb/x0;-><init>(Llb/y0;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {v0, v1, v2}, Llb/U0;-><init>(Lic/S;Lab/a;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Llb/y0;->q:Llb/A;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    invoke-virtual {p0}, Llb/y0;->getIndex()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    add-int/2addr v0, v1

    .line 18
    return v0
.end method

.method public l()Lib/j$a;
    .locals 1

    .line 1
    iget-object v0, p0, Llb/y0;->s:Lib/j$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r()Llb/A;
    .locals 1

    .line 1
    iget-object v0, p0, Llb/y0;->q:Llb/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Llb/e1;->a:Llb/e1;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Llb/e1;->j(Llb/y0;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
