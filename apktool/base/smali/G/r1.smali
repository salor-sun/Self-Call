.class public final LG/r1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:LG/q1;

.field private b:LG/b;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(LG/q1;LG/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG/r1;->a:LG/q1;

    .line 5
    .line 6
    iput-object p2, p0, LG/r1;->b:LG/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()LG/b;
    .locals 1

    .line 1
    iget-object v0, p0, LG/r1;->b:LG/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LG/q1;
    .locals 1

    .line 1
    iget-object v0, p0, LG/r1;->a:LG/q1;

    .line 2
    .line 3
    return-object v0
.end method
