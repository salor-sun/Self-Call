.class public final synthetic LR2/C1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:I

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(LR2/N1;Ljava/util/List;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/C1;->a:LR2/N1;

    iput-object p2, p0, LR2/C1;->b:Ljava/util/List;

    iput p3, p0, LR2/C1;->c:I

    iput-wide p4, p0, LR2/C1;->d:J

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 7

    .line 1
    iget-object v0, p0, LR2/C1;->a:LR2/N1;

    iget-object v1, p0, LR2/C1;->b:Ljava/util/List;

    iget v2, p0, LR2/C1;->c:I

    iget-wide v3, p0, LR2/C1;->d:J

    move-object v5, p1

    move v6, p2

    invoke-static/range {v0 .. v6}, LR2/N1;->L1(LR2/N1;Ljava/util/List;IJLR2/r;I)V

    return-void
.end method
