.class final LAc/n$e$a;
.super LSa/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LAc/n$e;->d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field synthetic t:Ljava/lang/Object;

.field final synthetic u:LAc/n$e;

.field v:I


# direct methods
.method constructor <init>(LAc/n$e;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LAc/n$e$a;->u:LAc/n$e;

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
    iput-object p1, p0, LAc/n$e$a;->t:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LAc/n$e$a;->v:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LAc/n$e$a;->v:I

    .line 9
    .line 10
    iget-object p1, p0, LAc/n$e$a;->u:LAc/n$e;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LAc/n$e;->d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
