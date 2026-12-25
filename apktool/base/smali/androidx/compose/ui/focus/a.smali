.class public abstract Landroidx/compose/ui/focus/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Landroidx/compose/ui/focus/k;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 9

    .line 1
    const/16 p1, 0x400

    .line 2
    .line 3
    invoke-static {p1}, Lo0/f0;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-interface {p0}, Lo0/j;->e0()Landroidx/compose/ui/e$c;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Landroidx/compose/ui/e$c;->t1()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    const-string p2, "visitAncestors called on an unattached node"

    .line 18
    .line 19
    invoke-static {p2}, Ll0/a;->b(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-interface {p0}, Lo0/j;->e0()Landroidx/compose/ui/e$c;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p2}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-static {p0}, Lo0/k;->l(Lo0/j;)Lo0/I;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :goto_0
    const/4 v1, 0x0

    .line 35
    if-eqz v0, :cond_b

    .line 36
    .line 37
    invoke-virtual {v0}, Lo0/I;->q0()Lo0/b0;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v2}, Lo0/b0;->k()Landroidx/compose/ui/e$c;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, Landroidx/compose/ui/e$c;->j1()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    and-int/2addr v2, p1

    .line 50
    if-eqz v2, :cond_9

    .line 51
    .line 52
    :goto_1
    if-eqz p2, :cond_9

    .line 53
    .line 54
    invoke-virtual {p2}, Landroidx/compose/ui/e$c;->o1()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    and-int/2addr v2, p1

    .line 59
    if-eqz v2, :cond_8

    .line 60
    .line 61
    move-object v2, p2

    .line 62
    move-object v3, v1

    .line 63
    :goto_2
    if-eqz v2, :cond_8

    .line 64
    .line 65
    instance-of v4, v2, Landroidx/compose/ui/focus/k;

    .line 66
    .line 67
    if-eqz v4, :cond_1

    .line 68
    .line 69
    goto/16 :goto_5

    .line 70
    .line 71
    :cond_1
    invoke-virtual {v2}, Landroidx/compose/ui/e$c;->o1()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    and-int/2addr v4, p1

    .line 76
    if-eqz v4, :cond_7

    .line 77
    .line 78
    instance-of v4, v2, Lo0/m;

    .line 79
    .line 80
    if-eqz v4, :cond_7

    .line 81
    .line 82
    move-object v4, v2

    .line 83
    check-cast v4, Lo0/m;

    .line 84
    .line 85
    invoke-virtual {v4}, Lo0/m;->N1()Landroidx/compose/ui/e$c;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    const/4 v5, 0x0

    .line 90
    move v6, v5

    .line 91
    :goto_3
    const/4 v7, 0x1

    .line 92
    if-eqz v4, :cond_6

    .line 93
    .line 94
    invoke-virtual {v4}, Landroidx/compose/ui/e$c;->o1()I

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    and-int/2addr v8, p1

    .line 99
    if-eqz v8, :cond_5

    .line 100
    .line 101
    add-int/lit8 v6, v6, 0x1

    .line 102
    .line 103
    if-ne v6, v7, :cond_2

    .line 104
    .line 105
    move-object v2, v4

    .line 106
    goto :goto_4

    .line 107
    :cond_2
    if-nez v3, :cond_3

    .line 108
    .line 109
    new-instance v3, LI/c;

    .line 110
    .line 111
    const/16 v7, 0x10

    .line 112
    .line 113
    new-array v7, v7, [Landroidx/compose/ui/e$c;

    .line 114
    .line 115
    invoke-direct {v3, v7, v5}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 116
    .line 117
    .line 118
    :cond_3
    if-eqz v2, :cond_4

    .line 119
    .line 120
    invoke-virtual {v3, v2}, LI/c;->b(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-object v2, v1

    .line 124
    :cond_4
    invoke-virtual {v3, v4}, LI/c;->b(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    :cond_5
    :goto_4
    invoke-virtual {v4}, Landroidx/compose/ui/e$c;->k1()Landroidx/compose/ui/e$c;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    goto :goto_3

    .line 132
    :cond_6
    if-ne v6, v7, :cond_7

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_7
    invoke-static {v3}, Lo0/k;->b(LI/c;)Landroidx/compose/ui/e$c;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    goto :goto_2

    .line 140
    :cond_8
    invoke-virtual {p2}, Landroidx/compose/ui/e$c;->q1()Landroidx/compose/ui/e$c;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    goto :goto_1

    .line 145
    :cond_9
    invoke-virtual {v0}, Lo0/I;->w0()Lo0/I;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    if-eqz v0, :cond_a

    .line 150
    .line 151
    invoke-virtual {v0}, Lo0/I;->q0()Lo0/b0;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    if-eqz p2, :cond_a

    .line 156
    .line 157
    invoke-virtual {p2}, Lo0/b0;->o()Landroidx/compose/ui/e$c;

    .line 158
    .line 159
    .line 160
    move-result-object p2

    .line 161
    goto :goto_0

    .line 162
    :cond_a
    move-object p2, v1

    .line 163
    goto/16 :goto_0

    .line 164
    .line 165
    :cond_b
    move-object v2, v1

    .line 166
    :goto_5
    check-cast v2, Landroidx/compose/ui/focus/k;

    .line 167
    .line 168
    if-eqz v2, :cond_c

    .line 169
    .line 170
    invoke-virtual {v2}, Landroidx/compose/ui/focus/k;->S1()Lm0/c;

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0}, Landroidx/compose/ui/focus/k;->S1()Lm0/c;

    .line 174
    .line 175
    .line 176
    invoke-static {v1, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    if-eqz p1, :cond_c

    .line 181
    .line 182
    return-object v1

    .line 183
    :cond_c
    invoke-virtual {p0}, Landroidx/compose/ui/focus/k;->S1()Lm0/c;

    .line 184
    .line 185
    .line 186
    return-object v1
.end method
