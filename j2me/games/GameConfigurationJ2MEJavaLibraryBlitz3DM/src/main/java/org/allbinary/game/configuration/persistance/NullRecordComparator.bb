; jpackage org.allbinary.game.configuration.persistance
; jclass NullRecordComparator extends Object implements RecordComparator
Global NullRecordComparator__sinit% = 0
Global NullRecordComparator__sv_NULL_RECORD_COMPARATOR% = 0
Function NullRecordComparator__sget_NULL_RECORD_COMPARATOR%()
    NullRecordComparator__clinit()
    Return NullRecordComparator__sv_NULL_RECORD_COMPARATOR
    Return 0
End Function
Function NullRecordComparator__sset_NULL_RECORD_COMPARATOR%(v%)
    NullRecordComparator__clinit()
    NullRecordComparator__sv_NULL_RECORD_COMPARATOR = v
    Return v
    Return 0
End Function
Function NullRecordComparator__clinit%()
    If (NullRecordComparator__sinit <> 0) Then
        Return 0
    EndIf
    NullRecordComparator__sinit = 1
    Object__clinit()
    NullRecordComparator__sv_NULL_RECORD_COMPARATOR = NullRecordComparator__new_0()
    Return 0
    Return 0
End Function
Function NullRecordComparator__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullRecordComparator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullRecordComparator__initFields(this)
    Return 0
End Function
Function NullRecordComparator__new_0%()
    Local this%
    NullRecordComparator__clinit()
    this = jnew(jcid_NullRecordComparator, jsize_NullRecordComparator)
    NullRecordComparator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullRecordComparator__m_compare_2__pAA%(this%, p_rec1%, p_rec2%)
    Local l_rec1%, l_rec2%
    l_rec1 = p_rec1
    l_rec2 = p_rec2
    Return 0
    Return 0
    Return 0
End Function

