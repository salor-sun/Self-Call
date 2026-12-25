.class public final LP9/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:LU9/r;

.field private final c:LX9/i;

.field private final d:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LU9/r;LX9/i;Z)V
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "constructor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "objectDefinition"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LP9/d;->a:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p2, p0, LP9/d;->b:LU9/r;

    .line 22
    .line 23
    iput-object p3, p0, LP9/d;->c:LX9/i;

    .line 24
    .line 25
    iput-boolean p4, p0, LP9/d;->d:Z

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a()LU9/r;
    .locals 1

    .line 1
    iget-object v0, p0, LP9/d;->b:LU9/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LP9/d;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()LX9/i;
    .locals 1

    .line 1
    iget-object v0, p0, LP9/d;->c:LX9/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LP9/d;->d:Z

    .line 2
    .line 3
    return v0
.end method
