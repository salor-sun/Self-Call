.class final Lu0/c$d;
.super LSa/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu0/c;->e(Landroid/view/ScrollCaptureSession;LK0/p;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field t:Ljava/lang/Object;

.field u:Ljava/lang/Object;

.field v:I

.field w:I

.field synthetic x:Ljava/lang/Object;

.field final synthetic y:Lu0/c;

.field z:I


# direct methods
.method constructor <init>(Lu0/c;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu0/c$d;->y:Lu0/c;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LSa/d;-><init>(LQa/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lu0/c$d;->x:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lu0/c$d;->z:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lu0/c$d;->z:I

    .line 9
    .line 10
    iget-object p1, p0, Lu0/c$d;->y:Lu0/c;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, v0, p0}, Lu0/c;->d(Lu0/c;Landroid/view/ScrollCaptureSession;LK0/p;LQa/e;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
