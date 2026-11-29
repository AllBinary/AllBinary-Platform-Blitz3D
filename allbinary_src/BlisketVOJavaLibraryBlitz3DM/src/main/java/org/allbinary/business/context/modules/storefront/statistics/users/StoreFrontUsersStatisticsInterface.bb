; jpackage org.allbinary.business.context.modules.storefront.statistics.users
; jinterface StoreFrontUsersStatisticsInterface extends TableMappingInterface
; jabstract StoreFrontUsersStatisticsInterface getNumberOfUsers_0
; jabstract StoreFrontUsersStatisticsInterface getNumberOfUsersByRole_1
Global StoreFrontUsersStatisticsInterface__sinit% = 0
Function StoreFrontUsersStatisticsInterface__clinit%()
    If (StoreFrontUsersStatisticsInterface__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontUsersStatisticsInterface__sinit = 1
    Return 0
    Return 0
End Function

