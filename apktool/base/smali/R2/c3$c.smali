.class abstract LR2/c3$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR2/c3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x408
    name = "c"
.end annotation


# instance fields
.field final a:Landroid/content/Context;

.field final b:LD1/N;

.field c:Ljava/lang/String;

.field d:LR2/c3$d;

.field e:Landroid/app/PendingIntent;

.field f:Landroid/os/Bundle;

.field g:Landroid/os/Bundle;

.field h:LG1/g;

.field i:Z

.field j:Lb8/u;

.field k:Lb8/u;

.field l:Lb8/u;

.field m:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;LD1/N;LR2/c3$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/content/Context;

    .line 9
    .line 10
    iput-object p1, p0, LR2/c3$c;->a:Landroid/content/Context;

    .line 11
    .line 12
    invoke-static {p2}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, LD1/N;

    .line 17
    .line 18
    iput-object p1, p0, LR2/c3$c;->b:LD1/N;

    .line 19
    .line 20
    invoke-interface {p2}, LD1/N;->L0()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-static {p1}, LG1/a;->a(Z)V

    .line 25
    .line 26
    .line 27
    const-string p1, ""

    .line 28
    .line 29
    iput-object p1, p0, LR2/c3$c;->c:Ljava/lang/String;

    .line 30
    .line 31
    iput-object p3, p0, LR2/c3$c;->d:LR2/c3$d;

    .line 32
    .line 33
    new-instance p1, Landroid/os/Bundle;

    .line 34
    .line 35
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LR2/c3$c;->f:Landroid/os/Bundle;

    .line 39
    .line 40
    new-instance p1, Landroid/os/Bundle;

    .line 41
    .line 42
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, LR2/c3$c;->g:Landroid/os/Bundle;

    .line 46
    .line 47
    invoke-static {}, Lb8/u;->F()Lb8/u;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, LR2/c3$c;->j:Lb8/u;

    .line 52
    .line 53
    invoke-static {}, Lb8/u;->F()Lb8/u;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, LR2/c3$c;->k:Lb8/u;

    .line 58
    .line 59
    const/4 p1, 0x1

    .line 60
    iput-boolean p1, p0, LR2/c3$c;->i:Z

    .line 61
    .line 62
    iput-boolean p1, p0, LR2/c3$c;->m:Z

    .line 63
    .line 64
    invoke-static {}, Lb8/u;->F()Lb8/u;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, LR2/c3$c;->l:Lb8/u;

    .line 69
    .line 70
    return-void
.end method


# virtual methods
.method a(LR2/c3$d;)LR2/c3$c;
    .locals 0

    .line 1
    invoke-static {p1}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LR2/c3$d;

    .line 6
    .line 7
    iput-object p1, p0, LR2/c3$c;->d:LR2/c3$d;

    .line 8
    .line 9
    return-object p0
.end method
