.class public final synthetic LR2/J2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/S2$a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lb8/u;


# direct methods
.method public synthetic constructor <init>(ILb8/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LR2/J2;->a:I

    iput-object p2, p0, LR2/J2;->b:Lb8/u;

    return-void
.end method


# virtual methods
.method public final a(LR2/N1;)V
    .locals 2

    .line 1
    iget v0, p0, LR2/J2;->a:I

    iget-object v1, p0, LR2/J2;->b:Lb8/u;

    invoke-static {v0, v1, p1}, LR2/S2;->t2(ILb8/u;LR2/N1;)V

    return-void
.end method
