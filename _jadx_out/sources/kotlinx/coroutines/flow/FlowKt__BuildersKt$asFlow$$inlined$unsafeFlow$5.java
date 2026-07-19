package kotlinx.coroutines.flow;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.sequences.Sequence;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m54d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m55d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m56k = 1, m57mv = {1, 6, 0}, m59xi = 48)
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5<T> implements Flow<T> {
    final /* synthetic */ Sequence $this_asFlow$inlined;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5$1 */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(m56k = 3, m57mv = {1, 6, 0}, m59xi = 48)
    @DebugMetadata(m63c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5", m64f = "Builders.kt", m65i = {0}, m66l = {115}, m67m = "collect", m68n = {"$this$asFlow_u24lambda_u2d7"}, m69s = {"L$0"})
    public static final class C14821 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C14821(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5.this.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) throws Throwable {
        C14821 c14821;
        Iterator<T> it;
        FlowCollector $this$asFlow_u24lambda_u2d7;
        if (continuation instanceof C14821) {
            c14821 = (C14821) continuation;
            if ((c14821.label & Integer.MIN_VALUE) != 0) {
                c14821.label -= Integer.MIN_VALUE;
            } else {
                c14821 = new C14821(continuation);
            }
        } else {
            c14821 = new C14821(continuation);
        }
        C14821 c14822 = c14821;
        Object $result = c14822.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14822.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Sequence $this$forEach$iv = this.$this_asFlow$inlined;
                it = $this$forEach$iv.iterator();
                $this$asFlow_u24lambda_u2d7 = flowCollector;
                break;
            case 1:
                it = (Iterator) c14822.L$1;
                $this$asFlow_u24lambda_u2d7 = (FlowCollector) c14822.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it.hasNext()) {
            T next = it.next();
            c14822.L$0 = $this$asFlow_u24lambda_u2d7;
            c14822.L$1 = it;
            c14822.label = 1;
            Object value = $this$asFlow_u24lambda_u2d7.emit(next, c14822);
            if (value == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5(Sequence sequence) {
        this.$this_asFlow$inlined = sequence;
    }
}
