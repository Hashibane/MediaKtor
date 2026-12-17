package preprocessing.processors

import mediaktor.core.annotations.HandlerLifespan
import mediaktor.core.annotations.NotificationHandler
import mediaktor.core.annotations.NotificationParallel
import mediaktor.core.annotations.PipelineBehavior
import mediaktor.core.annotations.PipelineTarget
import mediaktor.core.annotations.RequestHandler
import preprocessing.exceptions.PreprocessingException
import preprocessing.metadata.HandlerDescriptor

/*
* KSP/Kotlin does not currently support annotation default values on KMP, so we have
* to declare them separately for preprocessors to use, so we have to copy them from annotation classes.
*
* The default values should be the same for all handlers provided they have the field.
*/

fun getDefaultLifespan(descriptor: HandlerDescriptor): HandlerLifespan =
    when (descriptor) {
        HandlerDescriptor.REQUEST_HANDLER -> RequestHandler().lifespan
        HandlerDescriptor.NOTIFICATION_HANDLER -> NotificationHandler().lifespan
        HandlerDescriptor.PIPELINE_HANDLER -> PipelineBehavior().lifespan
        else -> throw PreprocessingException("Handler descriptor with no default lifespan: $descriptor")
    }

fun getDefaultOrder(descriptor: HandlerDescriptor): Int =
    when (descriptor) {
        HandlerDescriptor.NOTIFICATION_HANDLER -> NotificationHandler().order
        HandlerDescriptor.PIPELINE_HANDLER -> PipelineBehavior().order
        else -> throw PreprocessingException("Handler descriptor with no default order: $descriptor")
    }

fun getDefaultParallel(descriptor: HandlerDescriptor): NotificationParallel =
    when (descriptor) {
        HandlerDescriptor.NOTIFICATION_HANDLER -> NotificationHandler().parallel
        else -> throw PreprocessingException("Handler descriptor with no default parallel: $descriptor")
    }

fun getDefaultTarget(descriptor: HandlerDescriptor): PipelineTarget =
    when (descriptor) {
        HandlerDescriptor.PIPELINE_HANDLER -> PipelineBehavior().target
        else -> throw PreprocessingException("Handler descriptor with no default target: $descriptor")
    }