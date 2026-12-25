.class public final synthetic LR2/f5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D6$b;


# instance fields
.field public final synthetic a:LR2/D6;

.field public final synthetic b:I

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LR2/D6;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/f5;->a:LR2/D6;

    iput p2, p0, LR2/f5;->b:I

    iput-wide p3, p0, LR2/f5;->c:J

    return-void
.end method


# virtual methods
.method public final a(LR2/I6;LR2/c3$g;)V
    .locals 6

    .line 1
    iget-object v0, p0, LR2/f5;->a:LR2/D6;

    iget v1, p0, LR2/f5;->b:I

    iget-wide v2, p0, LR2/f5;->c:J

    move-object v4, p1

    move-object v5, p2

    invoke-static/range {v0 .. v5}, LR2/D6;->T2(LR2/D6;IJLR2/I6;LR2/c3$g;)V

    return-void
.end method
