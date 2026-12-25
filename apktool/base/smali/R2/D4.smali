.class public final synthetic LR2/D4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/H4$i;


# instance fields
.field public final synthetic a:LR2/H4;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(LR2/H4;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/D4;->a:LR2/H4;

    iput-wide p2, p0, LR2/D4;->b:J

    return-void
.end method


# virtual methods
.method public final a(LR2/c3$g;)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/D4;->a:LR2/H4;

    iget-wide v1, p0, LR2/D4;->b:J

    invoke-static {v0, v1, v2, p1}, LR2/H4;->c0(LR2/H4;JLR2/c3$g;)V

    return-void
.end method
