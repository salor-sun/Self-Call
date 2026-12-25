.class public abstract LM8/U;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LM8/T$c;ILjava/lang/String;)LM8/T;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {p0, p1, p2, v0}, LM8/U;->b(LM8/T$c;ILjava/lang/String;LM8/G1;)LM8/T;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final b(LM8/T$c;ILjava/lang/String;LM8/G1;)LM8/T;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, -0x3

    .line 7
    if-eq p1, p0, :cond_3

    .line 8
    .line 9
    const/4 p0, -0x2

    .line 10
    if-eq p1, p0, :cond_2

    .line 11
    .line 12
    const/4 p0, -0x1

    .line 13
    if-eq p1, p0, :cond_1

    .line 14
    .line 15
    const/16 p0, 0xc

    .line 16
    .line 17
    if-eq p1, p0, :cond_0

    .line 18
    .line 19
    packed-switch p1, :pswitch_data_0

    .line 20
    .line 21
    .line 22
    new-instance p0, LM8/T$C;

    .line 23
    .line 24
    invoke-direct {p0, p2}, LM8/T$C;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :pswitch_0
    new-instance p0, LM8/T$j;

    .line 29
    .line 30
    invoke-direct {p0, p2}, LM8/T$j;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :pswitch_1
    new-instance p0, LM8/T$i;

    .line 35
    .line 36
    invoke-direct {p0, p2}, LM8/T$i;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :pswitch_2
    new-instance p0, LM8/T$a;

    .line 41
    .line 42
    invoke-direct {p0, p2}, LM8/T$a;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :pswitch_3
    new-instance p0, LM8/T$d;

    .line 47
    .line 48
    invoke-direct {p0, p2}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :pswitch_4
    new-instance p0, LM8/T$k;

    .line 53
    .line 54
    invoke-direct {p0, p2}, LM8/T$k;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :pswitch_5
    new-instance p0, LM8/T$b;

    .line 59
    .line 60
    invoke-direct {p0, p2}, LM8/T$b;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :pswitch_6
    new-instance p0, LM8/T$z;

    .line 65
    .line 66
    invoke-direct {p0, p2}, LM8/T$z;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :pswitch_7
    new-instance p0, LM8/T$D;

    .line 71
    .line 72
    invoke-direct {p0, p2}, LM8/T$D;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    new-instance p0, LM8/T$n;

    .line 77
    .line 78
    invoke-direct {p0, p2}, LM8/T$n;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    new-instance p0, LM8/T$x;

    .line 83
    .line 84
    invoke-direct {p0, p2}, LM8/T$x;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_2
    new-instance p0, LM8/T$f;

    .line 89
    .line 90
    invoke-direct {p0, p2}, LM8/T$f;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_3
    new-instance p0, LM8/T$y;

    .line 95
    .line 96
    invoke-direct {p0, p2}, LM8/T$y;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :goto_0
    invoke-virtual {p0, p3}, LM8/T;->j(LM8/G1;)LM8/T;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    nop

    .line 105
    :pswitch_data_0
    .packed-switch 0x1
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

.method public static final c(Lcom/android/billingclient/api/e;)LM8/T;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LM8/T;->t:LM8/T$c;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/android/billingclient/api/e;->c()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {p0}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p0}, Lcom/android/billingclient/api/e;->b()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, LP8/c;->b(I)LM8/G1;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {v0, v1, v2, p0}, LM8/U;->b(LM8/T$c;ILjava/lang/String;LM8/G1;)LM8/T;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method
