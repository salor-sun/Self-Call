.class LR2/w2$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR2/w2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "d"
.end annotation


# instance fields
.field public final a:LR2/H6;

.field public final b:LR2/P6;

.field public final c:LD1/N$b;

.field public final d:Lb8/u;

.field public final e:Landroid/os/Bundle;

.field public final f:LR2/Q6;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, LR2/H6;->F:LR2/H6;

    sget-object v1, LR2/J6;->g:LR2/J6;

    invoke-virtual {v0, v1}, LR2/H6;->u(LD1/V;)LR2/H6;

    move-result-object v0

    iput-object v0, p0, LR2/w2$d;->a:LR2/H6;

    .line 3
    sget-object v0, LR2/P6;->b:LR2/P6;

    iput-object v0, p0, LR2/w2$d;->b:LR2/P6;

    .line 4
    sget-object v0, LD1/N$b;->b:LD1/N$b;

    iput-object v0, p0, LR2/w2$d;->c:LD1/N$b;

    .line 5
    invoke-static {}, Lb8/u;->F()Lb8/u;

    move-result-object v0

    iput-object v0, p0, LR2/w2$d;->d:Lb8/u;

    .line 6
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    iput-object v0, p0, LR2/w2$d;->e:Landroid/os/Bundle;

    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LR2/w2$d;->f:LR2/Q6;

    return-void
.end method

.method public constructor <init>(LR2/H6;LR2/P6;LD1/N$b;Lb8/u;Landroid/os/Bundle;LR2/Q6;)V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, LR2/w2$d;->a:LR2/H6;

    .line 10
    iput-object p2, p0, LR2/w2$d;->b:LR2/P6;

    .line 11
    iput-object p3, p0, LR2/w2$d;->c:LD1/N$b;

    .line 12
    iput-object p4, p0, LR2/w2$d;->d:Lb8/u;

    if-nez p5, :cond_0

    .line 13
    sget-object p5, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    :cond_0
    iput-object p5, p0, LR2/w2$d;->e:Landroid/os/Bundle;

    .line 14
    iput-object p6, p0, LR2/w2$d;->f:LR2/Q6;

    return-void
.end method
