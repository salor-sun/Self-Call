.class public LR2/c3$e$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR2/c3$e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private a:LR2/P6;

.field private b:LD1/N$b;

.field private c:Lb8/u;

.field private d:Lb8/u;

.field private e:Landroid/os/Bundle;

.field private f:Landroid/app/PendingIntent;


# direct methods
.method public constructor <init>(LR2/c3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object p1, LR2/c3$e;->j:LD1/N$b;

    .line 5
    .line 6
    iput-object p1, p0, LR2/c3$e$a;->b:LD1/N$b;

    .line 7
    .line 8
    sget-object p1, LR2/c3$e;->h:LR2/P6;

    .line 9
    .line 10
    iput-object p1, p0, LR2/c3$e$a;->a:LR2/P6;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()LR2/c3$e;
    .locals 9

    .line 1
    new-instance v0, LR2/c3$e;

    .line 2
    .line 3
    iget-object v2, p0, LR2/c3$e$a;->a:LR2/P6;

    .line 4
    .line 5
    iget-object v3, p0, LR2/c3$e$a;->b:LD1/N$b;

    .line 6
    .line 7
    iget-object v4, p0, LR2/c3$e$a;->c:Lb8/u;

    .line 8
    .line 9
    iget-object v5, p0, LR2/c3$e$a;->d:Lb8/u;

    .line 10
    .line 11
    iget-object v6, p0, LR2/c3$e$a;->e:Landroid/os/Bundle;

    .line 12
    .line 13
    iget-object v7, p0, LR2/c3$e$a;->f:Landroid/app/PendingIntent;

    .line 14
    .line 15
    const/4 v8, 0x0

    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-direct/range {v0 .. v8}, LR2/c3$e;-><init>(ZLR2/P6;LD1/N$b;Lb8/u;Lb8/u;Landroid/os/Bundle;Landroid/app/PendingIntent;LR2/c3$a;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public b(LD1/N$b;)LR2/c3$e$a;
    .locals 0

    .line 1
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LD1/N$b;

    .line 6
    .line 7
    iput-object p1, p0, LR2/c3$e$a;->b:LD1/N$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public c(LR2/P6;)LR2/c3$e$a;
    .locals 0

    .line 1
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LR2/P6;

    .line 6
    .line 7
    iput-object p1, p0, LR2/c3$e$a;->a:LR2/P6;

    .line 8
    .line 9
    return-object p0
.end method

.method public d(Ljava/util/List;)LR2/c3$e$a;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p1}, Lb8/u;->z(Ljava/util/Collection;)Lb8/u;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    iput-object p1, p0, LR2/c3$e$a;->c:Lb8/u;

    .line 10
    .line 11
    return-object p0
.end method

.method public e(Ljava/util/List;)LR2/c3$e$a;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p1}, Lb8/u;->z(Ljava/util/Collection;)Lb8/u;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    iput-object p1, p0, LR2/c3$e$a;->d:Lb8/u;

    .line 10
    .line 11
    return-object p0
.end method
