.class final LX6/i$b;
.super LX6/o$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX6/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation


# instance fields
.field private a:LX6/o$c;

.field private b:LX6/o$b;


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LX6/o$a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()LX6/o;
    .locals 4

    .line 1
    new-instance v0, LX6/i;

    .line 2
    .line 3
    iget-object v1, p0, LX6/i$b;->a:LX6/o$c;

    .line 4
    .line 5
    iget-object v2, p0, LX6/i$b;->b:LX6/o$b;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3}, LX6/i;-><init>(LX6/o$c;LX6/o$b;LX6/i$a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public b(LX6/o$b;)LX6/o$a;
    .locals 0

    .line 1
    iput-object p1, p0, LX6/i$b;->b:LX6/o$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public c(LX6/o$c;)LX6/o$a;
    .locals 0

    .line 1
    iput-object p1, p0, LX6/i$b;->a:LX6/o$c;

    .line 2
    .line 3
    return-object p0
.end method
