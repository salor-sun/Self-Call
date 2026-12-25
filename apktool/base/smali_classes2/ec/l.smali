.class public final Lec/l;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lec/l$a;,
        Lec/l$b;
    }
.end annotation


# static fields
.field public static final c:Lec/l$b;

.field private static final d:Ljava/util/Set;


# instance fields
.field private final a:Lec/n;

.field private final b:Lkotlin/jvm/functions/Function1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lec/l$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lec/l$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lec/l;->c:Lec/l$b;

    .line 8
    .line 9
    sget-object v0, LQb/b;->d:LQb/b$a;

    .line 10
    .line 11
    sget-object v1, Lob/o$a;->d:LQb/d;

    .line 12
    .line 13
    invoke-virtual {v1}, LQb/d;->m()LQb/c;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LQb/b$a;->c(LQb/c;)LQb/b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, LNa/X;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lec/l;->d:Ljava/util/Set;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(Lec/n;)V
    .locals 1

    .line 1
    const-string v0, "components"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lec/l;->a:Lec/n;

    .line 10
    .line 11
    invoke-virtual {p1}, Lec/n;->u()Lhc/n;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance v0, Lec/k;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lec/k;-><init>(Lec/l;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1, v0}, Lhc/n;->e(Lkotlin/jvm/functions/Function1;)Lhc/h;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lec/l;->b:Lkotlin/jvm/functions/Function1;

    .line 25
    .line 26
    return-void
.end method

.method public static final synthetic a()Ljava/util/Set;
    .locals 1

    .line 1
    sget-object v0, Lec/l;->d:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method static synthetic b(Lec/l;Lec/l$a;)Lrb/e;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lec/l;->c(Lec/l;Lec/l$a;)Lrb/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Lec/l;Lec/l$a;)Lrb/e;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lec/l;->d(Lec/l$a;)Lrb/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final d(Lec/l$a;)Lrb/e;
    .locals 10

    .line 1
    invoke-virtual {p1}, Lec/l$a;->b()LQb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lec/l;->a:Lec/n;

    .line 6
    .line 7
    invoke-virtual {v1}, Lec/n;->l()Ljava/lang/Iterable;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ltb/b;

    .line 26
    .line 27
    invoke-interface {v2, v0}, Ltb/b;->b(LQb/b;)Lrb/e;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    return-object v2

    .line 34
    :cond_1
    sget-object v1, Lec/l;->d:Ljava/util/Set;

    .line 35
    .line 36
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x0

    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    return-object v2

    .line 44
    :cond_2
    invoke-virtual {p1}, Lec/l$a;->a()Lec/i;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-nez p1, :cond_3

    .line 49
    .line 50
    iget-object p1, p0, Lec/l;->a:Lec/n;

    .line 51
    .line 52
    invoke-virtual {p1}, Lec/n;->e()Lec/j;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-interface {p1, v0}, Lec/j;->a(LQb/b;)Lec/i;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-nez p1, :cond_3

    .line 61
    .line 62
    return-object v2

    .line 63
    :cond_3
    invoke-virtual {p1}, Lec/i;->a()LNb/d;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual {p1}, Lec/i;->b()LLb/c;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {p1}, Lec/i;->c()LNb/a;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    invoke-virtual {p1}, Lec/i;->d()Lrb/h0;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {v0}, LQb/b;->e()LQb/b;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    if-eqz v3, :cond_7

    .line 84
    .line 85
    const/4 v4, 0x2

    .line 86
    invoke-static {p0, v3, v2, v4, v2}, Lec/l;->f(Lec/l;LQb/b;Lec/i;ILjava/lang/Object;)Lrb/e;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    instance-of v4, v3, Lgc/m;

    .line 91
    .line 92
    if-eqz v4, :cond_4

    .line 93
    .line 94
    check-cast v3, Lgc/m;

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_4
    move-object v3, v2

    .line 98
    :goto_0
    if-nez v3, :cond_5

    .line 99
    .line 100
    return-object v2

    .line 101
    :cond_5
    invoke-virtual {v0}, LQb/b;->h()LQb/f;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v3, v0}, Lgc/m;->r1(LQb/f;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-nez v0, :cond_6

    .line 110
    .line 111
    return-object v2

    .line 112
    :cond_6
    invoke-virtual {v3}, Lgc/m;->k1()Lec/p;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    :goto_1
    move-object v4, v0

    .line 117
    goto :goto_3

    .line 118
    :cond_7
    iget-object v3, p0, Lec/l;->a:Lec/n;

    .line 119
    .line 120
    invoke-virtual {v3}, Lec/n;->s()Lrb/O;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-virtual {v0}, LQb/b;->f()LQb/c;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    invoke-static {v3, v4}, Lrb/T;->c(Lrb/O;LQb/c;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    :cond_8
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    if-eqz v4, :cond_9

    .line 141
    .line 142
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    move-object v6, v4

    .line 147
    check-cast v6, Lrb/N;

    .line 148
    .line 149
    instance-of v8, v6, Lec/r;

    .line 150
    .line 151
    if-eqz v8, :cond_a

    .line 152
    .line 153
    check-cast v6, Lec/r;

    .line 154
    .line 155
    invoke-virtual {v0}, LQb/b;->h()LQb/f;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    invoke-virtual {v6, v8}, Lec/r;->R0(LQb/f;)Z

    .line 160
    .line 161
    .line 162
    move-result v6

    .line 163
    if-eqz v6, :cond_8

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_9
    move-object v4, v2

    .line 167
    :cond_a
    :goto_2
    check-cast v4, Lrb/N;

    .line 168
    .line 169
    if-nez v4, :cond_b

    .line 170
    .line 171
    return-object v2

    .line 172
    :cond_b
    iget-object v3, p0, Lec/l;->a:Lec/n;

    .line 173
    .line 174
    new-instance v6, LNb/h;

    .line 175
    .line 176
    invoke-virtual {v1}, LLb/c;->l1()LLb/u;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    const-string v2, "getTypeTable(...)"

    .line 181
    .line 182
    invoke-static {v0, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-direct {v6, v0}, LNb/h;-><init>(LLb/u;)V

    .line 186
    .line 187
    .line 188
    sget-object v0, LNb/i;->b:LNb/i$a;

    .line 189
    .line 190
    invoke-virtual {v1}, LLb/c;->n1()LLb/x;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    const-string v8, "getVersionRequirementTable(...)"

    .line 195
    .line 196
    invoke-static {v2, v8}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v0, v2}, LNb/i$a;->a(LLb/x;)LNb/i;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    const/4 v9, 0x0

    .line 204
    move-object v8, v7

    .line 205
    move-object v7, v0

    .line 206
    invoke-virtual/range {v3 .. v9}, Lec/n;->a(Lrb/N;LNb/d;LNb/h;LNb/i;LNb/a;Lgc/s;)Lec/p;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    move-object v7, v8

    .line 211
    goto :goto_1

    .line 212
    :goto_3
    new-instance v3, Lgc/m;

    .line 213
    .line 214
    move-object v8, p1

    .line 215
    move-object v6, v5

    .line 216
    move-object v5, v1

    .line 217
    invoke-direct/range {v3 .. v8}, Lgc/m;-><init>(Lec/p;LLb/c;LNb/d;LNb/a;Lrb/h0;)V

    .line 218
    .line 219
    .line 220
    return-object v3
.end method

.method public static synthetic f(Lec/l;LQb/b;Lec/i;ILjava/lang/Object;)Lrb/e;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lec/l;->e(LQb/b;Lec/i;)Lrb/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final e(LQb/b;Lec/i;)Lrb/e;
    .locals 2

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lec/l;->b:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    new-instance v1, Lec/l$a;

    .line 9
    .line 10
    invoke-direct {v1, p1, p2}, Lec/l$a;-><init>(LQb/b;Lec/i;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lrb/e;

    .line 18
    .line 19
    return-object p1
.end method
