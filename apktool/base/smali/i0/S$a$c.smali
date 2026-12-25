.class final Li0/S$a$c;
.super LSa/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li0/S$a;->D0(JLkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field synthetic t:Ljava/lang/Object;

.field final synthetic u:Li0/S$a;

.field v:I


# direct methods
.method constructor <init>(Li0/S$a;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li0/S$a$c;->u:Li0/S$a;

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
    .locals 3

    .line 1
    iput-object p1, p0, Li0/S$a$c;->t:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Li0/S$a$c;->v:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Li0/S$a$c;->v:I

    .line 9
    .line 10
    iget-object p1, p0, Li0/S$a$c;->u:Li0/S$a;

    .line 11
    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {p1, v0, v1, v2, p0}, Li0/S$a;->D0(JLkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
