; jpackage org.allbinary.media.graphics.geography.map
; jclass GeographicMapCellHistoryProgressBase extends Object
Global GeographicMapCellHistoryProgressBase__sinit% = 0
Global GeographicMapCellHistoryProgressBase__sv_instance% = 0
Function GeographicMapCellHistoryProgressBase__sget_instance%()
    GeographicMapCellHistoryProgressBase__clinit()
    Return GeographicMapCellHistoryProgressBase__sv_instance
    Return 0
End Function
Function GeographicMapCellHistoryProgressBase__sset_instance%(v%)
    GeographicMapCellHistoryProgressBase__clinit()
    GeographicMapCellHistoryProgressBase__sv_instance = v
    Return v
    Return 0
End Function
Function GeographicMapCellHistoryProgressBase__clinit%()
    If (GeographicMapCellHistoryProgressBase__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistoryProgressBase__sinit = 1
    Object__clinit()
    GeographicMapCellHistoryProgressBase__sv_instance = GeographicMapCellHistoryProgressBase__new_0()
    Return 0
    Return 0
End Function
Function GeographicMapCellHistoryProgressBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function GeographicMapCellHistoryProgressBase__s_getInstance_0%()
    GeographicMapCellHistoryProgressBase__clinit()
    Return GeographicMapCellHistoryProgressBase__sget_instance()
    Return 0
    Return 0
End Function
Function GeographicMapCellHistoryProgressBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellHistoryProgressBase__initFields(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellHistoryProgressBase__new_0%()
    Local this%
    GeographicMapCellHistoryProgressBase__clinit()
    this = jnew(jcid_GeographicMapCellHistoryProgressBase, jsize_GeographicMapCellHistoryProgressBase)
    GeographicMapCellHistoryProgressBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellHistoryProgressBase__m_init_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellHistoryProgressBase__m_isAnyProgress_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

