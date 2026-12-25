.class public final LQ/M$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/V;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ/M$a;-><init>(Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LQ/M$a;


# direct methods
.method constructor <init>(LQ/M$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ/M$a$a;->a:LQ/M$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LG/U;)V
    .locals 1

    .line 1
    iget-object p1, p0, LQ/M$a$a;->a:LQ/M$a;

    .line 2
    .line 3
    invoke-static {p1}, LQ/M$a;->a(LQ/M$a;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, LQ/M$a$a;->a:LQ/M$a;

    .line 8
    .line 9
    add-int/lit8 p1, p1, -0x1

    .line 10
    .line 11
    invoke-static {v0, p1}, LQ/M$a;->b(LQ/M$a;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public b(LG/U;)V
    .locals 1

    .line 1
    iget-object p1, p0, LQ/M$a$a;->a:LQ/M$a;

    .line 2
    .line 3
    invoke-static {p1}, LQ/M$a;->a(LQ/M$a;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, LQ/M$a$a;->a:LQ/M$a;

    .line 8
    .line 9
    add-int/lit8 p1, p1, 0x1

    .line 10
    .line 11
    invoke-static {v0, p1}, LQ/M$a;->b(LQ/M$a;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
