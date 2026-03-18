package com.example.expensetrackingsystem.Presentation.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.expensetrackingsystem.Presentation.Screens.AddExpenseScreen
import com.example.expensetrackingsystem.Presentation.Screens.AssignBudgetScreen
import com.example.expensetrackingsystem.Presentation.Screens.Child.ChildGoalScreen
import com.example.expensetrackingsystem.Presentation.Screens.Child.ChildReportsScreen
import com.example.expensetrackingsystem.Presentation.Screens.Child.ChildTransactionScreen
import com.example.expensetrackingsystem.Presentation.Screens.ChildDetailScreen
import com.example.expensetrackingsystem.Presentation.Screens.ChildrenListScreen
import com.example.expensetrackingsystem.Presentation.Screens.CreditHistoryScreen
import com.example.expensetrackingsystem.Presentation.Screens.HomeScreen
import com.example.expensetrackingsystem.Presentation.Screens.LoginScreen
import com.example.expensetrackingsystem.Presentation.Screens.Parent.AddChildScreen
import com.example.expensetrackingsystem.Presentation.Screens.ParentAlertsScreen
import com.example.expensetrackingsystem.Presentation.Screens.ParentCreditManagementScreen
import com.example.expensetrackingsystem.Presentation.Screens.ParentDashboardScreen
import com.example.expensetrackingsystem.Presentation.Screens.ParentProfileScreen
import com.example.expensetrackingsystem.Presentation.Screens.ParentReportsScreen
import com.example.expensetrackingsystem.Presentation.Screens.SignupScreen
import com.example.expensetrackingsystem.Presentation.Screens.SmartAlertsScreen
import com.example.expensetrackingsystem.Presentation.Screens.SplashScreen

@Composable
fun AppNavigation() {
    val backStack  = rememberNavBackStack(SplashScreenRoute)


    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {

            entry<SplashScreenRoute>{
                SplashScreen(
                    onLoggedIn = {
                       backStack.add(HomeScreenRoute)
                    },

                    onNotLoggedIn = {
                        backStack.add(LoginRoute)

                    }
                )

            }
            entry<LoginRoute>{
                LoginScreen(
                    onLoggedIn = {
                        backStack.add(HomeScreenRoute)

                    },
                    onRegisterClick = {
                        backStack.add(SignupRoute)
                    }
                )
            }
            entry<SignupRoute>{
                SignupScreen(
                    onLoginClick = {backStack.add(LoginRoute)},
                    onSignupClick = {
                        backStack.add(LoginRoute)
                    }
                )
            }
            entry<HomeScreenRoute>{
                HomeScreen(onLogoutClick = {backStack.add(LoginRoute)},
                    navigateToAddExpense = {backStack.add(AddExpenseRoute)}
                    )
            }
            entry<AddExpenseRoute>{
                AddExpenseScreen(
                    onBackClick = {
                        if (backStack.isNotEmpty()){
                            backStack.removeAt(backStack.size - 1)

                        }
                    }
                )
            }
            entry<CreditHistoryRoute>{
                CreditHistoryScreen()
            }
            entry<SmartAlertRoute>{
                SmartAlertsScreen()
            }

            // Parents Screen
            entry<AssignBudgetRoute>{
                AssignBudgetScreen(
                    onBack = {
                        if(backStack.isNotEmpty()){
                            backStack.removeAt(backStack.size-1)
                        }
                    }

                )
            }
            entry<ChildDetailScreenRoute>{
                ChildDetailScreen(
                    onBack = {
                        if(backStack.isNotEmpty()){
                            backStack.removeAt(backStack.size-1)
                        }
                    }

                )
            }

            entry<ChildrenListScreenRoute>{
                ChildrenListScreen(
                    onAddChild = {
                        backStack.add(AddChildrenRoute)
                    },
                    onChildClick = {
                        backStack.add(ChildDetailScreenRoute)
                    }
                )
            }
            entry<ParentAlertsRoute>{
                ParentAlertsScreen()
            }
        entry<ParentCreditManagementRoute>{
    ParentCreditManagementScreen()
            }
            entry<ParentProfileRoute>{
                ParentProfileScreen()
            }
            entry<ParentReportRoute>{
                ParentReportsScreen()
            }
            entry<AddChildrenRoute>{
                AddChildScreen(
                    onSuccess = {
                        backStack.add(ChildrenListScreenRoute)
                    },
                    onBack = {
                        if(backStack.isNotEmpty()){
                            backStack.removeAt(backStack.size-1)
                        }                    }
                )
            }


            entry<ParentDashboardScreenRoute>{
                ParentDashboardScreen(
                    onLogout = {
                        backStack.add(LoginRoute)
                    },
                    navigateToChildrenScreen = {
                        backStack.add(
                            ChildrenListScreenRoute
                        )

                    },
                    navigateToAssignBudgetScreen = {
                        backStack.add(
                            AssignBudgetRoute
                        )
                    },
                    navigateToCreditMS = {
                        backStack.add(
                            ParentCreditManagementRoute
                        )
                    }
                )
            }



// Child Screen
            entry<ChildGoalRoute>{
                ChildGoalScreen()
            }
            entry<ChildProfileRoute>{
                ChildGoalScreen()
            }
            entry<ChildReportRoute>{
                ChildReportsScreen()
            }
            entry<ChildTransactionRoute>{
                ChildTransactionScreen()
            }



        }
            )

}