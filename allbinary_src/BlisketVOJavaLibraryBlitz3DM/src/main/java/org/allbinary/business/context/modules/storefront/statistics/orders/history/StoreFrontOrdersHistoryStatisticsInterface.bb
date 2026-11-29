; jpackage org.allbinary.business.context.modules.storefront.statistics.orders.history
; jinterface StoreFrontOrdersHistoryStatisticsInterface extends TableMappingInterface
; jabstract StoreFrontOrdersHistoryStatisticsInterface getNumberOfOrders_0
; jabstract StoreFrontOrdersHistoryStatisticsInterface getSubTotal_0
; jabstract StoreFrontOrdersHistoryStatisticsInterface getShippingCost_0
; jabstract StoreFrontOrdersHistoryStatisticsInterface getTaxes_0
; jabstract StoreFrontOrdersHistoryStatisticsInterface getTotal_0
Global StoreFrontOrdersHistoryStatisticsInterface__sinit% = 0
Function StoreFrontOrdersHistoryStatisticsInterface__clinit%()
    If (StoreFrontOrdersHistoryStatisticsInterface__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontOrdersHistoryStatisticsInterface__sinit = 1
    Return 0
    Return 0
End Function

