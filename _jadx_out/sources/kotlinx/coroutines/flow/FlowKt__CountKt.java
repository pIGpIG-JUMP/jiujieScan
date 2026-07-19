package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Count.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m54d1 = {"\u0000$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0004\u001aE\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m55d2 = {"count", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m56k = 5, m57mv = {1, 6, 0}, m59xi = 48, m60xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class FlowKt__CountKt {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__CountKt$count$1 */
    /* JADX INFO: compiled from: Count.kt */
    @Metadata(m56k = 3, m57mv = {1, 6, 0}, m59xi = 48)
    @DebugMetadata(m63c = "kotlinx.coroutines.flow.FlowKt__CountKt", m64f = "Count.kt", m65i = {0}, m66l = {18}, m67m = "count", m68n = {"i"}, m69s = {"L$0"})
    static final class C14931<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14931(Continuation<? super C14931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt.count(null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__CountKt$count$3 */
    /* JADX INFO: compiled from: Count.kt */
    @Metadata(m56k = 3, m57mv = {1, 6, 0}, m59xi = 48)
    @DebugMetadata(m63c = "kotlinx.coroutines.flow.FlowKt__CountKt", m64f = "Count.kt", m65i = {0}, m66l = {30}, m67m = "count", m68n = {"i"}, m69s = {"L$0"})
    static final class C14953<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14953(Continuation<? super C14953> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt.count(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <T> Object count(Flow<? extends T> flow, Continuation<? super Integer> continuation) throws Throwable {
        C14931 c14931;
        Ref.IntRef i;
        if (continuation instanceof C14931) {
            c14931 = (C14931) continuation;
            if ((c14931.label & Integer.MIN_VALUE) != 0) {
                c14931.label -= Integer.MIN_VALUE;
            } else {
                c14931 = new C14931(continuation);
            }
        } else {
            c14931 = new C14931(continuation);
        }
        C14931 c14932 = c14931;
        Object $result = c14932.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14932.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Ref.IntRef i2 = new Ref.IntRef();
                FlowCollector<? super Object> c14942 = new C14942<>(i2);
                c14932.L$0 = i2;
                c14932.label = 1;
                if (flow.collect(c14942, c14932) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = i2;
                break;
                break;
            case 1:
                i = (Ref.IntRef) c14932.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxInt(i.element);
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__CountKt$count$2 */
    /* JADX INFO: compiled from: Count.kt */
    @Metadata(m54d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m55d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "it", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m56k = 3, m57mv = {1, 6, 0}, m59xi = 48)
    static final class C14942<T> implements FlowCollector, SuspendFunction {

        /* JADX INFO: renamed from: $i */
        final /* synthetic */ Ref.IntRef f319$i;

        C14942(Ref.IntRef intRef) {
            this.f319$i = intRef;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(T t, Continuation<? super Unit> continuation) {
            this.f319$i.element++;
            int i = this.f319$i.element;
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <T> Object count(Flow<? extends T> flow, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super Integer> continuation) throws Throwable {
        C14953 c14953;
        Ref.IntRef i;
        if (continuation instanceof C14953) {
            c14953 = (C14953) continuation;
            if ((c14953.label & Integer.MIN_VALUE) != 0) {
                c14953.label -= Integer.MIN_VALUE;
            } else {
                c14953 = new C14953(continuation);
            }
        } else {
            c14953 = new C14953(continuation);
        }
        C14953 c14954 = c14953;
        Object $result = c14954.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14954.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Ref.IntRef i2 = new Ref.IntRef();
                FlowCollector<? super Object> c14964 = new C14964<>(function2, i2);
                c14954.L$0 = i2;
                c14954.label = 1;
                if (flow.collect(c14964, c14954) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = i2;
                break;
                break;
            case 1:
                i = (Ref.IntRef) c14954.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxInt(i.element);
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__CountKt$count$4 */
    /* JADX INFO: compiled from: Count.kt */
    @Metadata(m54d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m55d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m56k = 3, m57mv = {1, 6, 0}, m59xi = 48)
    static final class C14964<T> implements FlowCollector, SuspendFunction {

        /* JADX INFO: renamed from: $i */
        final /* synthetic */ Ref.IntRef f320$i;
        final /* synthetic */ Function2<T, Continuation<? super Boolean>, Object> $predicate;

        /* JADX WARN: Multi-variable type inference failed */
        C14964(Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, Ref.IntRef intRef) {
            this.$predicate = function2;
            this.f320$i = intRef;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(T t, Continuation<? super Unit> continuation) throws Throwable {
            FlowKt__CountKt$count$4$emit$1 flowKt__CountKt$count$4$emit$1;
            C14964<T> c14964;
            Object value;
            if (continuation instanceof FlowKt__CountKt$count$4$emit$1) {
                flowKt__CountKt$count$4$emit$1 = (FlowKt__CountKt$count$4$emit$1) continuation;
                if ((flowKt__CountKt$count$4$emit$1.label & Integer.MIN_VALUE) != 0) {
                    flowKt__CountKt$count$4$emit$1.label -= Integer.MIN_VALUE;
                } else {
                    flowKt__CountKt$count$4$emit$1 = new FlowKt__CountKt$count$4$emit$1(this, continuation);
                }
            } else {
                flowKt__CountKt$count$4$emit$1 = new FlowKt__CountKt$count$4$emit$1(this, continuation);
            }
            FlowKt__CountKt$count$4$emit$1 flowKt__CountKt$count$4$emit$2 = flowKt__CountKt$count$4$emit$1;
            Object $result = flowKt__CountKt$count$4$emit$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (flowKt__CountKt$count$4$emit$2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    c14964 = this;
                    Function2<T, Continuation<? super Boolean>, Object> function2 = c14964.$predicate;
                    flowKt__CountKt$count$4$emit$2.L$0 = c14964;
                    flowKt__CountKt$count$4$emit$2.label = 1;
                    value = function2.invoke(t, flowKt__CountKt$count$4$emit$2);
                    if (value == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    C14964<T> c14965 = (C14964) flowKt__CountKt$count$4$emit$2.L$0;
                    ResultKt.throwOnFailure($result);
                    c14964 = c14965;
                    value = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (((Boolean) value).booleanValue()) {
                c14964.f320$i.element++;
                int i = c14964.f320$i.element;
            }
            return Unit.INSTANCE;
        }
    }
}
