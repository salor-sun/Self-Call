.class abstract LXa/m;
.super LXa/l;
.source "SourceFile"


# direct methods
.method public static c(Ljava/io/File;LXa/i;)LXa/h;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "direction"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LXa/h;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, LXa/h;-><init>(Ljava/io/File;LXa/i;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static final d(Ljava/io/File;)LXa/h;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LXa/i;->r:LXa/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LXa/m;->c(Ljava/io/File;LXa/i;)LXa/h;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final e(Ljava/io/File;)LXa/h;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LXa/i;->q:LXa/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LXa/m;->c(Ljava/io/File;LXa/i;)LXa/h;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
