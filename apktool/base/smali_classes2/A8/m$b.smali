.class public final LA8/m$b;
.super LA8/d$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA8/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final b:Ljava/lang/Class;

.field private final c:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LA8/d$c;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, LA8/m;

    .line 5
    .line 6
    iput-object v0, p0, LA8/m$b;->b:Ljava/lang/Class;

    .line 7
    .line 8
    const-string v0, "HoverGestureHandler"

    .line 9
    .line 10
    iput-object v0, p0, LA8/m$b;->c:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Landroid/content/Context;)LA8/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA8/m$b;->g(Landroid/content/Context;)LA8/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic c(LA8/d;)LB8/b;
    .locals 0

    .line 1
    check-cast p1, LA8/m;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LA8/m$b;->h(LA8/m;)LB8/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/m$b;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Ljava/lang/Class;
    .locals 1

    .line 1
    iget-object v0, p0, LA8/m$b;->b:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method protected g(Landroid/content/Context;)LA8/m;
    .locals 0

    .line 1
    new-instance p1, LA8/m;

    .line 2
    .line 3
    invoke-direct {p1}, LA8/m;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public h(LA8/m;)LB8/c;
    .locals 1

    .line 1
    const-string v0, "handler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LB8/c;

    .line 7
    .line 8
    invoke-direct {v0, p1}, LB8/c;-><init>(LA8/m;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
