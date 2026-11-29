; jpackage org.allbinary.logic.communication.java.vm.stats
; jclass JvmStatisticsMapping extends JvmStatistics implements TableMappingInterface
Global JvmStatisticsMapping__sinit% = 0
Function JvmStatisticsMapping__clinit%()
    If (JvmStatisticsMapping__sinit <> 0) Then
        Return 0
    EndIf
    JvmStatisticsMapping__sinit = 1
    JvmStatistics__clinit()
    Return 0
    Return 0
End Function
Function JvmStatisticsMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function JvmStatisticsMapping__init_0%(this%)
    JvmStatistics__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    JvmStatisticsMapping__initFields(this)
    Return 0
    Return 0
End Function
Function JvmStatisticsMapping__new_0%()
    Local this%
    JvmStatisticsMapping__clinit()
    this = jnew(jcid_JvmStatisticsMapping, jsize_JvmStatisticsMapping)
    JvmStatisticsMapping__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function JvmStatisticsMapping__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, JvmStatisticsData__sget_FREE_MEMORY_BYTES(), jm_getFreeMemoryBytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, JvmStatisticsData__sget_FREE_MEMORY_KILOBYTES(), jm_getFreeMemoryKilobytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, JvmStatisticsData__sget_FREE_MEMORY_MEGABYTES(), jm_getFreeMemoryMegabytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, JvmStatisticsData__sget_MAX_MEMORY_BYTES(), jm_getMaxMemoryBytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, JvmStatisticsData__sget_MAX_MEMORY_KILOBYTES(), jm_getMaxMemoryKilobytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, JvmStatisticsData__sget_MAX_MEMORY_MEGABYTES(), jm_getMaxMemoryMegabytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, JvmStatisticsData__sget_NUMBER_OF_THREADS(), jm_getNumberOfThreadsString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, JvmStatisticsData__sget_TOTAL_MEMORY_BYTES(), jm_getTotalMemoryBytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, JvmStatisticsData__sget_TOTAL_MEMORY_KILOBYTES(), jm_getTotalMemoryKilobytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_hashMap, JvmStatisticsData__sget_TOTAL_MEMORY_MEGABYTES(), jm_getTotalMemoryMegabytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function JvmStatisticsMapping__m_getKey_0%(this%)
    Return JvmStatisticsData__sget_NAME()
    Return 0
    Return 0
End Function
Function JvmStatisticsMapping__m_toVector_0%(this%)
    Local l_vector%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_vector, jm_getFreeMemoryBytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_vector, jm_getFreeMemoryKilobytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_vector, jm_getFreeMemoryMegabytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_vector, jm_getMaxMemoryBytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_vector, jm_getMaxMemoryKilobytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_vector, jm_getMaxMemoryMegabytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_vector, jm_getNumberOfThreadsString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_vector, jm_getTotalMemoryBytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_vector, jm_getTotalMemoryKilobytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_vector, jm_getTotalMemoryMegabytesString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function

