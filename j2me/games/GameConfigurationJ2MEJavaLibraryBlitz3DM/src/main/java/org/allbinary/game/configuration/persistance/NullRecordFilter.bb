; jpackage org.allbinary.game.configuration.persistance
; jclass NullRecordFilter extends Object implements RecordFilter
Global NullRecordFilter__sinit% = 0
Global NullRecordFilter__sv_NULL_RECORD_FILTER% = 0
Function NullRecordFilter__sget_NULL_RECORD_FILTER%()
    NullRecordFilter__clinit()
    Return NullRecordFilter__sv_NULL_RECORD_FILTER
    Return 0
End Function
Function NullRecordFilter__sset_NULL_RECORD_FILTER%(v%)
    NullRecordFilter__clinit()
    NullRecordFilter__sv_NULL_RECORD_FILTER = v
    Return v
    Return 0
End Function
Function NullRecordFilter__clinit%()
    If (NullRecordFilter__sinit <> 0) Then
        Return 0
    EndIf
    NullRecordFilter__sinit = 1
    Object__clinit()
    NullRecordFilter__sv_NULL_RECORD_FILTER = NullRecordFilter__new_0()
    Return 0
    Return 0
End Function
Function NullRecordFilter__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullRecordFilter__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullRecordFilter__initFields(this)
    Return 0
End Function
Function NullRecordFilter__new_0%()
    Local this%
    NullRecordFilter__clinit()
    this = jnew(jcid_NullRecordFilter, jsize_NullRecordFilter)
    NullRecordFilter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullRecordFilter__m_matches_1__pA%(this%, p_candidate%)
    Local l_candidate%
    l_candidate = p_candidate
    Return 1
    Return 0
    Return 0
End Function

