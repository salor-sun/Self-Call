.class public final synthetic LR2/V3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D3$e;


# instance fields
.field public final synthetic a:LD1/A;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(LD1/A;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/V3;->a:LD1/A;

    iput p2, p0, LR2/V3;->b:I

    return-void
.end method


# virtual methods
.method public final a(LR2/c3$f;I)V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/V3;->a:LD1/A;

    iget v1, p0, LR2/V3;->b:I

    invoke-static {v0, v1, p1, p2}, LR2/D3$d;->t0(LD1/A;ILR2/c3$f;I)V

    return-void
.end method
