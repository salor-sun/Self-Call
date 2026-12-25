.class public final LAc/r$a$a$a;
.super LSa/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LAc/r$a$a;->d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field synthetic t:Ljava/lang/Object;

.field u:I

.field final synthetic v:LAc/r$a$a;

.field w:Ljava/lang/Object;

.field x:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LAc/r$a$a;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LAc/r$a$a$a;->v:LAc/r$a$a;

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
    iput-object p1, p0, LAc/r$a$a$a;->t:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LAc/r$a$a$a;->u:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LAc/r$a$a$a;->u:I

    .line 9
    .line 10
    iget-object p1, p0, LAc/r$a$a$a;->v:LAc/r$a$a;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LAc/r$a$a;->d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
