.class public abstract Lbb/E;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lbb/F;

.field private static final b:[Lib/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-class v1, Llb/b1;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Lbb/F;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    move-object v0, v1

    .line 11
    :catch_0
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Lbb/F;

    .line 15
    .line 16
    invoke-direct {v0}, Lbb/F;-><init>()V

    .line 17
    .line 18
    .line 19
    :goto_0
    sput-object v0, Lbb/E;->a:Lbb/F;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    new-array v0, v0, [Lib/d;

    .line 23
    .line 24
    sput-object v0, Lbb/E;->b:[Lib/d;

    .line 25
    .line 26
    return-void
.end method

.method public static a(Lbb/k;)Lib/g;
    .locals 1

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lbb/F;->a(Lbb/k;)Lib/g;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static b(Ljava/lang/Class;)Lib/d;
    .locals 1

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lbb/F;->b(Ljava/lang/Class;)Lib/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static c(Ljava/lang/Class;)Lib/f;
    .locals 2

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-virtual {v0, p0, v1}, Lbb/F;->c(Ljava/lang/Class;Ljava/lang/String;)Lib/f;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static d(Lbb/q;)Lib/i;
    .locals 1

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lbb/F;->d(Lbb/q;)Lib/i;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static e(Ljava/lang/Class;)Lib/n;
    .locals 3

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-static {p0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {v0, p0, v1, v2}, Lbb/F;->i(Lib/e;Ljava/util/List;Z)Lib/n;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static f(Ljava/lang/Class;Lib/p;)Lib/n;
    .locals 2

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-static {p0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, p0, p1, v1}, Lbb/F;->i(Lib/e;Ljava/util/List;Z)Lib/n;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static g(Ljava/lang/Class;Lib/p;Lib/p;)Lib/n;
    .locals 1

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-static {p0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    filled-new-array {p1, p2}, [Lib/p;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 p2, 0x1

    .line 16
    invoke-virtual {v0, p0, p1, p2}, Lbb/F;->i(Lib/e;Ljava/util/List;Z)Lib/n;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static varargs h(Ljava/lang/Class;[Lib/p;)Lib/n;
    .locals 2

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-static {p0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p1}, LNa/n;->I0([Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, p0, p1, v1}, Lbb/F;->i(Lib/e;Ljava/util/List;Z)Lib/n;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static i(Lbb/u;)Lib/l;
    .locals 1

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lbb/F;->e(Lbb/u;)Lib/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static j(Lbb/w;)Lib/m;
    .locals 1

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lbb/F;->f(Lbb/w;)Lib/m;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static k(Lbb/j;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lbb/F;->g(Lbb/j;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static l(Lbb/p;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lbb/F;->h(Lbb/p;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static m(Ljava/lang/Class;)Lib/n;
    .locals 3

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-static {p0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, p0, v1, v2}, Lbb/F;->i(Lib/e;Ljava/util/List;Z)Lib/n;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static n(Ljava/lang/Class;Lib/p;)Lib/n;
    .locals 2

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-static {p0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, p0, p1, v1}, Lbb/F;->i(Lib/e;Ljava/util/List;Z)Lib/n;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static o(Ljava/lang/Class;Lib/p;Lib/p;)Lib/n;
    .locals 1

    .line 1
    sget-object v0, Lbb/E;->a:Lbb/F;

    .line 2
    .line 3
    invoke-static {p0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    filled-new-array {p1, p2}, [Lib/p;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 p2, 0x0

    .line 16
    invoke-virtual {v0, p0, p1, p2}, Lbb/F;->i(Lib/e;Ljava/util/List;Z)Lib/n;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
