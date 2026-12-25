.class public final synthetic LR2/b5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D6$c;


# instance fields
.field public final synthetic a:LR2/D6;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LR2/D6;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/b5;->a:LR2/D6;

    iput p2, p0, LR2/b5;->b:I

    iput p3, p0, LR2/b5;->c:I

    return-void
.end method


# virtual methods
.method public final a(LR2/I6;LR2/c3$g;Ljava/util/List;)V
    .locals 6

    .line 1
    iget-object v0, p0, LR2/b5;->a:LR2/D6;

    iget v1, p0, LR2/b5;->b:I

    iget v2, p0, LR2/b5;->c:I

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-static/range {v0 .. v5}, LR2/D6;->x3(LR2/D6;IILR2/I6;LR2/c3$g;Ljava/util/List;)V

    return-void
.end method
