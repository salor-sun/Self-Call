.class public abstract LP8/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lcom/android/billingclient/api/e;)LM8/m;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/android/billingclient/api/e;->c()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0}, Lcom/android/billingclient/api/e;->b()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {p0}, LP8/c;->b(I)LM8/G1;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance v2, LM8/m;

    .line 23
    .line 24
    invoke-direct {v2, v1, v0, p0}, LM8/m;-><init>(Ljava/lang/String;ILM8/G1;)V

    .line 25
    .line 26
    .line 27
    return-object v2
.end method

.method public static final b(I)LM8/G1;
    .locals 1

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    sget-object p0, LM8/G1;->u:LM8/G1;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_1
    sget-object p0, LM8/G1;->t:LM8/G1;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_2
    sget-object p0, LM8/G1;->s:LM8/G1;

    .line 18
    .line 19
    return-object p0
.end method
