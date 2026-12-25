.class public final LE/K;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:LE/r;

.field private final b:LE/Q;


# direct methods
.method public constructor <init>(LE/r;LE/Q;)V
    .locals 1

    .line 1
    const-string v0, "drawerState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "snackbarHostState"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LE/K;->a:LE/r;

    .line 15
    .line 16
    iput-object p2, p0, LE/K;->b:LE/Q;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()LE/r;
    .locals 1

    .line 1
    iget-object v0, p0, LE/K;->a:LE/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LE/Q;
    .locals 1

    .line 1
    iget-object v0, p0, LE/K;->b:LE/Q;

    .line 2
    .line 3
    return-object v0
.end method
