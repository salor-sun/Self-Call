.class public final synthetic LR2/A1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:LD1/A;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LR2/N1;LD1/A;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/A1;->a:LR2/N1;

    iput-object p2, p0, LR2/A1;->b:LD1/A;

    iput-wide p3, p0, LR2/A1;->c:J

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 6

    .line 1
    iget-object v0, p0, LR2/A1;->a:LR2/N1;

    iget-object v1, p0, LR2/A1;->b:LD1/A;

    iget-wide v2, p0, LR2/A1;->c:J

    move-object v4, p1

    move v5, p2

    invoke-static/range {v0 .. v5}, LR2/N1;->B2(LR2/N1;LD1/A;JLR2/r;I)V

    return-void
.end method
