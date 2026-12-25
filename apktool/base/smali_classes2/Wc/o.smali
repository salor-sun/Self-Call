.class public abstract LWc/o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LWc/o$a;
    }
.end annotation


# static fields
.field public static final a:LWc/o$a;

.field public static final b:LWc/o;

.field public static final c:LWc/Q;

.field public static final d:LWc/o;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LWc/o$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LWc/o$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LWc/o;->a:LWc/o$a;

    .line 8
    .line 9
    :try_start_0
    const-string v0, "java.nio.file.Files"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    new-instance v0, LWc/J;

    .line 15
    .line 16
    invoke-direct {v0}, LWc/J;-><init>()V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    new-instance v0, LWc/x;

    .line 21
    .line 22
    invoke-direct {v0}, LWc/x;-><init>()V

    .line 23
    .line 24
    .line 25
    :goto_0
    sput-object v0, LWc/o;->b:LWc/o;

    .line 26
    .line 27
    sget-object v0, LWc/Q;->r:LWc/Q$a;

    .line 28
    .line 29
    const-string v2, "java.io.tmpdir"

    .line 30
    .line 31
    invoke-static {v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const-string v3, "getProperty(...)"

    .line 36
    .line 37
    invoke-static {v2, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v4, 0x1

    .line 42
    invoke-static {v0, v2, v3, v4, v1}, LWc/Q$a;->e(LWc/Q$a;Ljava/lang/String;ZILjava/lang/Object;)LWc/Q;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, LWc/o;->c:LWc/Q;

    .line 47
    .line 48
    new-instance v1, LXc/h;

    .line 49
    .line 50
    const-class v0, LXc/h;

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    const-string v0, "getClassLoader(...)"

    .line 57
    .line 58
    invoke-static {v2, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const/4 v5, 0x4

    .line 62
    const/4 v6, 0x0

    .line 63
    const/4 v4, 0x0

    .line 64
    invoke-direct/range {v1 .. v6}, LXc/h;-><init>(Ljava/lang/ClassLoader;ZLWc/o;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 65
    .line 66
    .line 67
    sput-object v1, LWc/o;->d:LWc/o;

    .line 68
    .line 69
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(LWc/Q;)LWc/Y;
    .locals 1

    .line 1
    const-string v0, "file"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, LWc/o;->b(LWc/Q;Z)LWc/Y;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public abstract b(LWc/Q;Z)LWc/Y;
.end method

.method public abstract c(LWc/Q;LWc/Q;)V
.end method

.method public final d(LWc/Q;)V
    .locals 1

    .line 1
    const-string v0, "dir"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, LWc/o;->e(LWc/Q;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final e(LWc/Q;Z)V
    .locals 1

    .line 1
    const-string v0, "dir"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, p2}, LXc/c;->a(LWc/o;LWc/Q;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final f(LWc/Q;)V
    .locals 1

    .line 1
    const-string v0, "dir"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, LWc/o;->g(LWc/Q;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public abstract g(LWc/Q;Z)V
.end method

.method public final h(LWc/Q;)V
    .locals 1

    .line 1
    const-string v0, "path"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, LWc/o;->i(LWc/Q;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public abstract i(LWc/Q;Z)V
.end method

.method public final j(LWc/Q;)Z
    .locals 1

    .line 1
    const-string v0, "path"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, LXc/c;->b(LWc/o;LWc/Q;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public abstract k(LWc/Q;)Ljava/util/List;
.end method

.method public final l(LWc/Q;)LWc/n;
    .locals 1

    .line 1
    const-string v0, "path"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, LXc/c;->c(LWc/o;LWc/Q;)LWc/n;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public abstract m(LWc/Q;)LWc/n;
.end method

.method public abstract n(LWc/Q;)LWc/m;
.end method

.method public final o(LWc/Q;)LWc/Y;
    .locals 1

    .line 1
    const-string v0, "file"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, LWc/o;->p(LWc/Q;Z)LWc/Y;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public abstract p(LWc/Q;Z)LWc/Y;
.end method

.method public abstract q(LWc/Q;)LWc/a0;
.end method
