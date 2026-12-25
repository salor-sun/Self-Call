.class public final synthetic LR2/t5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D6$e;


# instance fields
.field public final synthetic a:LD1/A;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(LD1/A;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/t5;->a:LD1/A;

    iput-boolean p2, p0, LR2/t5;->b:Z

    return-void
.end method


# virtual methods
.method public final a(LR2/D3;LR2/c3$g;I)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LR2/t5;->a:LD1/A;

    iget-boolean v1, p0, LR2/t5;->b:Z

    invoke-static {v0, v1, p1, p2, p3}, LR2/D6;->H2(LD1/A;ZLR2/D3;LR2/c3$g;I)Lcom/google/common/util/concurrent/o;

    move-result-object p1

    return-object p1
.end method
