.class public final synthetic LR2/a6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D6$e;


# instance fields
.field public final synthetic a:LD1/A;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(LD1/A;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/a6;->a:LD1/A;

    iput-wide p2, p0, LR2/a6;->b:J

    return-void
.end method


# virtual methods
.method public final a(LR2/D3;LR2/c3$g;I)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LR2/a6;->a:LD1/A;

    iget-wide v1, p0, LR2/a6;->b:J

    move-object v3, p1

    move-object v4, p2

    move v5, p3

    invoke-static/range {v0 .. v5}, LR2/D6;->C2(LD1/A;JLR2/D3;LR2/c3$g;I)Lcom/google/common/util/concurrent/o;

    move-result-object p1

    return-object p1
.end method
