.class public final synthetic Le7/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Le7/c;

.field public final synthetic r:LY6/o;

.field public final synthetic s:LW6/h;

.field public final synthetic t:LY6/i;


# direct methods
.method public synthetic constructor <init>(Le7/c;LY6/o;LW6/h;LY6/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le7/a;->q:Le7/c;

    iput-object p2, p0, Le7/a;->r:LY6/o;

    iput-object p3, p0, Le7/a;->s:LW6/h;

    iput-object p4, p0, Le7/a;->t:LY6/i;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Le7/a;->q:Le7/c;

    iget-object v1, p0, Le7/a;->r:LY6/o;

    iget-object v2, p0, Le7/a;->s:LW6/h;

    iget-object v3, p0, Le7/a;->t:LY6/i;

    invoke-static {v0, v1, v2, v3}, Le7/c;->c(Le7/c;LY6/o;LW6/h;LY6/i;)V

    return-void
.end method
