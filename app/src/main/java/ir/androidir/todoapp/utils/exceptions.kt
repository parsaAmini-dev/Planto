package ir.androidir.todoapp.utils

object NullDataBaseException :Exception() {
    private fun readResolve(): Any = NullDataBaseException
    override val message: String
        get() = "Database object is null"
}
