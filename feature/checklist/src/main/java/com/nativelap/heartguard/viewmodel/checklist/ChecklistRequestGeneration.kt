package com.nativelap.heartguard.viewmodel.checklist

class ChecklistRequestGeneration {
    private var currentGeneration = 0L

    fun begin(): Long {
        currentGeneration += 1L
        return currentGeneration
    }

    fun invalidate(): Long {
        currentGeneration += 1L
        return currentGeneration
    }

    fun isCurrent(generation: Long): Boolean = generation == currentGeneration
}

fun shouldStartChecklistRoundDetailLoad(
    isSaving: Boolean,
    isLoadingSameDetail: Boolean,
): Boolean = !isSaving && !isLoadingSameDetail

fun shouldStartChecklistRoundsLoad(isSaving: Boolean): Boolean = !isSaving
