.class public final Lw/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw/h;


# instance fields
.field private final a:Lw/b;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lw/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw/c;->a:Lw/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Lw/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->a:Lw/b;

    .line 2
    .line 3
    return-object v0
.end method
