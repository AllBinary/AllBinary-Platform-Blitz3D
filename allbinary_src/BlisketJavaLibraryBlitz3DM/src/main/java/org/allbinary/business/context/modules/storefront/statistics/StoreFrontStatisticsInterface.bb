; jpackage org.allbinary.business.context.modules.storefront.statistics
; jinterface StoreFrontStatisticsInterface
; jabstract StoreFrontStatisticsInterface getAdvertisements_0
; jabstract StoreFrontStatisticsInterface getUsers_0
; jabstract StoreFrontStatisticsInterface getInventory_0
; jabstract StoreFrontStatisticsInterface getOrders_0
Global StoreFrontStatisticsInterface__sinit% = 0
Function StoreFrontStatisticsInterface__clinit%()
    If (StoreFrontStatisticsInterface__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontStatisticsInterface__sinit = 1
    Return 0
    Return 0
End Function

