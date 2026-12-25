.class public final synthetic LR2/a1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:I

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LR2/N1;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/a1;->a:LR2/N1;

    iput p2, p0, LR2/a1;->b:I

    iput-wide p3, p0, LR2/a1;->c:J

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 6

    .line 1
    iget-object v0, p0, LR2/a1;->a:LR2/N1;

    iget v1, p0, LR2/a1;->b:I

    iget-wide v2, p0, LR2/a1;->c:J

    move-object v4, p1

    move v5, p2

    invoke-static/range {v0 .. v5}, LR2/N1;->e2(LR2/N1;IJLR2/r;I)V

    return-void
.end method
