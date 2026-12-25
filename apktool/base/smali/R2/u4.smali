.class public final synthetic LR2/u4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/H4$i;


# instance fields
.field public final synthetic a:LR2/H4;

.field public final synthetic b:LD1/A;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(LR2/H4;LD1/A;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/u4;->a:LR2/H4;

    iput-object p2, p0, LR2/u4;->b:LD1/A;

    iput-boolean p3, p0, LR2/u4;->c:Z

    return-void
.end method


# virtual methods
.method public final a(LR2/c3$g;)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/u4;->a:LR2/H4;

    iget-object v1, p0, LR2/u4;->b:LD1/A;

    iget-boolean v2, p0, LR2/u4;->c:Z

    invoke-static {v0, v1, v2, p1}, LR2/H4;->b0(LR2/H4;LD1/A;ZLR2/c3$g;)V

    return-void
.end method
