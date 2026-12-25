.class final LE/q$a$f;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/q$a;->a(Ly/o;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lab/o;

.field final synthetic s:I


# direct methods
.method constructor <init>(Lab/o;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/q$a$f;->r:Lab/o;

    .line 2
    .line 3
    iput p2, p0, LE/q$a$f;->s:I

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LG/m;I)V
    .locals 9

    .line 1
    and-int/lit8 p2, p2, 0xb

    .line 2
    .line 3
    xor-int/lit8 p2, p2, 0x2

    .line 4
    .line 5
    if-nez p2, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, LG/m;->k()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, LG/m;->M()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    :goto_0
    sget-object p2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-static {p2, v2, v0, v1}, Landroidx/compose/foundation/layout/m;->c(Landroidx/compose/ui/e;FILjava/lang/Object;)Landroidx/compose/ui/e;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    iget-object v0, p0, LE/q$a$f;->r:Lab/o;

    .line 28
    .line 29
    iget v1, p0, LE/q$a$f;->s:I

    .line 30
    .line 31
    shl-int/lit8 v1, v1, 0x9

    .line 32
    .line 33
    and-int/lit16 v1, v1, 0x1c00

    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x6

    .line 36
    .line 37
    const v2, -0x42578283    # -0.0822706f

    .line 38
    .line 39
    .line 40
    invoke-interface {p1, v2}, LG/m;->B(I)V

    .line 41
    .line 42
    .line 43
    sget-object v2, Ly/b;->a:Ly/b;

    .line 44
    .line 45
    invoke-virtual {v2}, Ly/b;->c()Ly/b$k;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    sget-object v3, LT/d;->a:LT/d$a;

    .line 50
    .line 51
    invoke-virtual {v3}, LT/d$a;->j()LT/d$b;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    const/4 v4, 0x0

    .line 56
    invoke-static {v2, v3, p1, v4}, Ly/q;->a(Ly/b$k;LT/d$b;LG/m;I)Lm0/s;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const v3, 0x520574f7

    .line 61
    .line 62
    .line 63
    invoke-interface {p1, v3}, LG/m;->B(I)V

    .line 64
    .line 65
    .line 66
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-interface {p1, v3}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v3, LK0/d;

    .line 75
    .line 76
    invoke-static {}, Landroidx/compose/ui/platform/q0;->h()LG/W0;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-interface {p1, v5}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    check-cast v5, LK0/t;

    .line 85
    .line 86
    sget-object v6, Lo0/g;->k:Lo0/g$a;

    .line 87
    .line 88
    invoke-virtual {v6}, Lo0/g$a;->a()Lab/a;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    invoke-static {p2}, Lm0/n;->a(Landroidx/compose/ui/e;)Lab/o;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-interface {p1}, LG/m;->l()LG/d;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    if-nez v8, :cond_2

    .line 101
    .line 102
    invoke-static {}, LG/h;->d()V

    .line 103
    .line 104
    .line 105
    :cond_2
    invoke-interface {p1}, LG/m;->J()V

    .line 106
    .line 107
    .line 108
    invoke-interface {p1}, LG/m;->g()Z

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    if-eqz v8, :cond_3

    .line 113
    .line 114
    invoke-interface {p1, v7}, LG/m;->b(Lab/a;)V

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    invoke-interface {p1}, LG/m;->t()V

    .line 119
    .line 120
    .line 121
    :goto_1
    invoke-interface {p1}, LG/m;->K()V

    .line 122
    .line 123
    .line 124
    invoke-static {p1}, LG/g2;->a(LG/m;)LG/m;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    invoke-virtual {v6}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    invoke-static {v7, v2, v8}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v6}, Lo0/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-static {v7, v3, v2}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v6}, Lo0/g$a;->d()Lkotlin/jvm/functions/Function2;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-static {v7, v5, v2}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 147
    .line 148
    .line 149
    invoke-interface {p1}, LG/m;->d()V

    .line 150
    .line 151
    .line 152
    invoke-static {p1}, LG/y1;->b(LG/m;)LG/m;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-static {v2}, LG/y1;->a(LG/m;)LG/y1;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-interface {p2, v2, p1, v3}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    const p2, 0x7ab4aae9

    .line 168
    .line 169
    .line 170
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 171
    .line 172
    .line 173
    const p2, 0x107e00f9

    .line 174
    .line 175
    .line 176
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 177
    .line 178
    .line 179
    sget-object p2, Ly/u;->a:Ly/u;

    .line 180
    .line 181
    shr-int/lit8 v1, v1, 0x6

    .line 182
    .line 183
    and-int/lit8 v1, v1, 0x70

    .line 184
    .line 185
    or-int/lit8 v1, v1, 0x6

    .line 186
    .line 187
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-interface {v0, p2, p1, v1}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    invoke-interface {p1}, LG/m;->V()V

    .line 195
    .line 196
    .line 197
    invoke-interface {p1}, LG/m;->V()V

    .line 198
    .line 199
    .line 200
    invoke-interface {p1}, LG/m;->w()V

    .line 201
    .line 202
    .line 203
    invoke-interface {p1}, LG/m;->V()V

    .line 204
    .line 205
    .line 206
    invoke-interface {p1}, LG/m;->V()V

    .line 207
    .line 208
    .line 209
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LG/m;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, LE/q$a$f;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
