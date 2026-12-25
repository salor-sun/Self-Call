.class public final LR1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR1/d;


# instance fields
.field private final a:LI1/f$a;


# direct methods
.method public constructor <init>(LI1/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR1/b;->a:LI1/f$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(I)LI1/f;
    .locals 0

    .line 1
    iget-object p1, p0, LR1/b;->a:LI1/f$a;

    .line 2
    .line 3
    invoke-interface {p1}, LI1/f$a;->a()LI1/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
