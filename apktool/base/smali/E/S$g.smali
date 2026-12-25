.class final LE/S$g;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/S;->d(LE/N;Landroidx/compose/ui/e;ZLa0/x0;JJJFLG/m;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/e;

.field final synthetic s:Z

.field final synthetic t:La0/x0;

.field final synthetic u:J

.field final synthetic v:J

.field final synthetic w:J

.field final synthetic x:F

.field final synthetic y:I

.field final synthetic z:I


# direct methods
.method constructor <init>(LE/N;Landroidx/compose/ui/e;ZLa0/x0;JJJFII)V
    .locals 0

    .line 1
    iput-object p2, p0, LE/S$g;->r:Landroidx/compose/ui/e;

    .line 2
    .line 3
    iput-boolean p3, p0, LE/S$g;->s:Z

    .line 4
    .line 5
    iput-object p4, p0, LE/S$g;->t:La0/x0;

    .line 6
    .line 7
    iput-wide p5, p0, LE/S$g;->u:J

    .line 8
    .line 9
    iput-wide p7, p0, LE/S$g;->v:J

    .line 10
    .line 11
    iput-wide p9, p0, LE/S$g;->w:J

    .line 12
    .line 13
    iput p11, p0, LE/S$g;->x:F

    .line 14
    .line 15
    iput p12, p0, LE/S$g;->y:I

    .line 16
    .line 17
    iput p13, p0, LE/S$g;->z:I

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final a(LG/m;I)V
    .locals 14

    .line 1
    iget-object v1, p0, LE/S$g;->r:Landroidx/compose/ui/e;

    .line 2
    .line 3
    iget-boolean v2, p0, LE/S$g;->s:Z

    .line 4
    .line 5
    iget-object v3, p0, LE/S$g;->t:La0/x0;

    .line 6
    .line 7
    iget-wide v4, p0, LE/S$g;->u:J

    .line 8
    .line 9
    iget-wide v6, p0, LE/S$g;->v:J

    .line 10
    .line 11
    iget-wide v8, p0, LE/S$g;->w:J

    .line 12
    .line 13
    iget v10, p0, LE/S$g;->x:F

    .line 14
    .line 15
    iget v0, p0, LE/S$g;->y:I

    .line 16
    .line 17
    or-int/lit8 v12, v0, 0x1

    .line 18
    .line 19
    iget v13, p0, LE/S$g;->z:I

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    move-object v11, p1

    .line 23
    invoke-static/range {v0 .. v13}, LE/S;->d(LE/N;Landroidx/compose/ui/e;ZLa0/x0;JJJFLG/m;II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LG/m;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, LE/S$g;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
