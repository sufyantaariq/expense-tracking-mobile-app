    package com.example.expensetrackingsystem.Presentation.Navigation

    import androidx.navigation3.runtime.NavKey
    import kotlinx.serialization.Serializable


    @Serializable
    data object SplashScreenRoute : NavKey
    @Serializable
    data object LoginRoute : NavKey
    @Serializable
    data object SignupRoute : NavKey
    @Serializable
    data object HomeScreenRoute : NavKey

    @Serializable
    data object AddExpenseRoute : NavKey


    @Serializable
    data object CreditHistoryRoute : NavKey
    @Serializable
    data object SmartAlertRoute : NavKey

//Parent Routes
    @Serializable
    data object AssignBudgetRoute : NavKey

    @Serializable
    data object ChildDetailScreenRoute : NavKey


    @Serializable
    data object ChildrenListScreenRoute : NavKey

    @Serializable
    data object ParentAlertsRoute : NavKey

    @Serializable
    data object ParentCreditManagementRoute : NavKey

    @Serializable
    data object ParentDashboardScreenRoute : NavKey

    @Serializable
    data object ParentProfileRoute : NavKey

    @Serializable
    data object ParentReportRoute : NavKey
@Serializable
    data object AddChildrenRoute : NavKey


// Child Routes
    @Serializable
    data object ChildGoalRoute : NavKey
    @Serializable
    data object ChildProfileRoute : NavKey

    @Serializable
    data object ChildReportRoute : NavKey

    @Serializable
    data object ChildTransactionRoute : NavKey




















