.class public abstract Lob/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lub/G;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lub/G;

    .line 2
    .line 3
    new-instance v1, Lub/p;

    .line 4
    .line 5
    sget-object v2, Lkc/l;->a:Lkc/l;

    .line 6
    .line 7
    invoke-virtual {v2}, Lkc/l;->i()Lrb/H;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    sget-object v3, Lob/o;->s:LQb/c;

    .line 12
    .line 13
    invoke-direct {v1, v2, v3}, Lub/p;-><init>(Lrb/H;LQb/c;)V

    .line 14
    .line 15
    .line 16
    sget-object v2, Lrb/f;->s:Lrb/f;

    .line 17
    .line 18
    sget-object v3, Lob/o;->v:LQb/c;

    .line 19
    .line 20
    invoke-virtual {v3}, LQb/c;->f()LQb/f;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    sget-object v6, Lrb/h0;->a:Lrb/h0;

    .line 25
    .line 26
    sget-object v7, Lhc/f;->e:Lhc/n;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    invoke-direct/range {v0 .. v7}, Lub/G;-><init>(Lrb/m;Lrb/f;ZZLQb/f;Lrb/h0;Lhc/n;)V

    .line 31
    .line 32
    .line 33
    move-object v6, v7

    .line 34
    sget-object v1, Lrb/E;->u:Lrb/E;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lub/G;->T0(Lrb/E;)V

    .line 37
    .line 38
    .line 39
    sget-object v1, Lrb/t;->e:Lrb/u;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lub/G;->V0(Lrb/u;)V

    .line 42
    .line 43
    .line 44
    sget-object v1, Lsb/h;->m:Lsb/h$a;

    .line 45
    .line 46
    invoke-virtual {v1}, Lsb/h$a;->b()Lsb/h;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    sget-object v3, Lic/N0;->v:Lic/N0;

    .line 51
    .line 52
    const-string v2, "T"

    .line 53
    .line 54
    invoke-static {v2}, LQb/f;->l(Ljava/lang/String;)LQb/f;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-static/range {v0 .. v6}, Lub/U;->Y0(Lrb/m;Lsb/h;ZLic/N0;LQb/f;ILhc/n;)Lrb/m0;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v1}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0, v1}, Lub/G;->U0(Ljava/util/List;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Lub/G;->R0()V

    .line 72
    .line 73
    .line 74
    sput-object v0, Lob/p;->a:Lub/G;

    .line 75
    .line 76
    return-void
.end method

.method public static final a(Lic/S;)Lic/d0;
    .locals 13

    .line 1
    const-string v0, "suspendFunType"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lob/h;->r(Lic/S;)Z

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Lnc/d;->n(Lic/S;)Lob/i;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Lic/S;->getAnnotations()Lsb/h;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {p0}, Lob/h;->k(Lic/S;)Lic/S;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {p0}, Lob/h;->e(Lic/S;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-static {p0}, Lob/h;->m(Lic/S;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v5, Ljava/util/ArrayList;

    .line 30
    .line 31
    const/16 v6, 0xa

    .line 32
    .line 33
    invoke-static {v0, v6}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-eqz v6, :cond_0

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    check-cast v6, Lic/B0;

    .line 55
    .line 56
    invoke-interface {v6}, Lic/B0;->getType()Lic/S;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    sget-object v0, Lic/r0;->r:Lic/r0$a;

    .line 65
    .line 66
    invoke-virtual {v0}, Lic/r0$a;->k()Lic/r0;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    sget-object v0, Lob/p;->a:Lub/G;

    .line 71
    .line 72
    invoke-virtual {v0}, Lub/G;->n()Lic/v0;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    const-string v0, "getTypeConstructor(...)"

    .line 77
    .line 78
    invoke-static {v7, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-static {p0}, Lob/h;->l(Lic/S;)Lic/S;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, Lnc/d;->d(Lic/S;)Lic/B0;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {v0}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    const/16 v11, 0x10

    .line 94
    .line 95
    const/4 v12, 0x0

    .line 96
    const/4 v9, 0x0

    .line 97
    const/4 v10, 0x0

    .line 98
    invoke-static/range {v6 .. v12}, Lic/V;->k(Lic/r0;Lic/v0;Ljava/util/List;ZLjc/g;ILjava/lang/Object;)Lic/d0;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {v5, v0}, LNa/u;->G0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-static {p0}, Lnc/d;->n(Lic/S;)Lob/i;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, Lob/i;->J()Lic/d0;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    const-string v0, "getNullableAnyType(...)"

    .line 115
    .line 116
    invoke-static {v7, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const/16 v9, 0x80

    .line 120
    .line 121
    const/4 v6, 0x0

    .line 122
    const/4 v8, 0x0

    .line 123
    invoke-static/range {v1 .. v10}, Lob/h;->c(Lob/i;Lsb/h;Lic/S;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lic/S;ZILjava/lang/Object;)Lic/d0;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {p0}, Lic/S;->V0()Z

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    invoke-virtual {v0, p0}, Lic/d0;->b1(Z)Lic/d0;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    return-object p0
.end method
