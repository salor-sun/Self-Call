.class public abstract LP8/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LM8/m1$a;I)LM8/m1;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    if-eq p1, p0, :cond_1

    .line 10
    .line 11
    const/4 p0, 0x2

    .line 12
    if-eq p1, p0, :cond_0

    .line 13
    .line 14
    sget-object p0, LM8/m1;->u:LM8/m1;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, LM8/m1;->s:LM8/m1;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_1
    sget-object p0, LM8/m1;->t:LM8/m1;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_2
    sget-object p0, LM8/m1;->u:LM8/m1;

    .line 24
    .line 25
    return-object p0
.end method

.method public static final b(LM8/i1;)LM8/a;
    .locals 19

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    invoke-static {v1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, LM8/a;

    .line 9
    .line 10
    invoke-virtual/range {p0 .. p0}, LM8/i1;->f()Ljava/lang/Boolean;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual/range {p0 .. p0}, LM8/i1;->g()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual/range {p0 .. p0}, LM8/i1;->g()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-virtual/range {p0 .. p0}, LM8/i1;->j()LM8/m1;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v5, LM8/m1;->t:LM8/m1;

    .line 27
    .line 28
    if-ne v0, v5, :cond_0

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    :goto_0
    move v8, v0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    const/4 v0, 0x0

    .line 34
    goto :goto_0

    .line 35
    :goto_1
    invoke-virtual/range {p0 .. p0}, LM8/i1;->b()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    invoke-virtual/range {p0 .. p0}, LM8/i1;->c()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v10

    .line 43
    invoke-virtual/range {p0 .. p0}, LM8/i1;->c()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v11

    .line 47
    invoke-virtual/range {p0 .. p0}, LM8/i1;->m()D

    .line 48
    .line 49
    .line 50
    move-result-wide v13

    .line 51
    invoke-virtual/range {p0 .. p0}, LM8/i1;->getId()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v15

    .line 55
    const/16 v17, 0x2438

    .line 56
    .line 57
    const/16 v18, 0x0

    .line 58
    .line 59
    const/4 v5, 0x0

    .line 60
    const/4 v6, 0x0

    .line 61
    const/4 v7, 0x0

    .line 62
    const/4 v12, 0x0

    .line 63
    const/16 v16, 0x0

    .line 64
    .line 65
    invoke-direct/range {v1 .. v18}, LM8/a;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LM8/q1;DLjava/lang/String;Ljava/lang/Boolean;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 66
    .line 67
    .line 68
    return-object v1
.end method
