.class LR2/w2$b;
.super LS2/e$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR2/w2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "b"
.end annotation


# instance fields
.field final synthetic c:LR2/w2;


# direct methods
.method private constructor <init>(LR2/w2;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR2/w2$b;->c:LR2/w2;

    invoke-direct {p0}, LS2/e$b;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(LR2/w2;LR2/w2$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LR2/w2$b;-><init>(LR2/w2;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/w2$b;->c:LR2/w2;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/w2;->O1()LS2/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LR2/w2$b;->c:LR2/w2;

    .line 10
    .line 11
    invoke-virtual {v0}, LS2/e;->c()LS2/n$j;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v1, v0}, LR2/w2;->p1(LR2/w2;LS2/n$j;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/w2$b;->c:LR2/w2;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/w2;->P1()LR2/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LR2/A;->a()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public c()V
    .locals 1

    .line 1
    iget-object v0, p0, LR2/w2$b;->c:LR2/w2;

    .line 2
    .line 3
    invoke-virtual {v0}, LR2/w2;->P1()LR2/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LR2/A;->a()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
