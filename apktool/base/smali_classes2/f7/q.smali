.class public final synthetic Lf7/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh7/b$a;


# instance fields
.field public final synthetic a:Lf7/r;

.field public final synthetic b:LY6/o;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Lf7/r;LY6/o;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf7/q;->a:Lf7/r;

    iput-object p2, p0, Lf7/q;->b:LY6/o;

    iput-wide p3, p0, Lf7/q;->c:J

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lf7/q;->a:Lf7/r;

    iget-object v1, p0, Lf7/q;->b:LY6/o;

    iget-wide v2, p0, Lf7/q;->c:J

    invoke-static {v0, v1, v2, v3}, Lf7/r;->g(Lf7/r;LY6/o;J)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
