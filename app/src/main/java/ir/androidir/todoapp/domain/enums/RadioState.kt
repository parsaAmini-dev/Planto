package ir.androidir.todoapp.domain.enums

enum class RadioState {
    Doing,Done,All;

    companion object {
        fun RadioState.getOpposites() :List<RadioState> =
            (arrayListOf(All, Doing, Done) - this).toList()
    }
}