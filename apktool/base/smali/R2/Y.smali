.class public final synthetic LR2/Y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:LD1/G;


# direct methods
.method public synthetic constructor <init>(LR2/N1;LD1/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/Y;->a:LR2/N1;

    iput-object p2, p0, LR2/Y;->b:LD1/G;

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/Y;->a:LR2/N1;

    iget-object v1, p0, LR2/Y;->b:LD1/G;

    invoke-static {v0, v1, p1, p2}, LR2/N1;->H1(LR2/N1;LD1/G;LR2/r;I)V

    return-void
.end method
