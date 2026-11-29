; jpackage org.allbinary.game.configuration.persistance
; jclass NullRecordStore extends RecordStore
Global NullRecordStore__sinit% = 0
Global NullRecordStore__sv_NULL_RECORD_STORE% = 0
Function NullRecordStore__sget_NULL_RECORD_STORE%()
    NullRecordStore__clinit()
    Return NullRecordStore__sv_NULL_RECORD_STORE
    Return 0
End Function
Function NullRecordStore__sset_NULL_RECORD_STORE%(v%)
    NullRecordStore__clinit()
    NullRecordStore__sv_NULL_RECORD_STORE = v
    Return v
    Return 0
End Function
Function NullRecordStore__clinit%()
    If (NullRecordStore__sinit <> 0) Then
        Return 0
    EndIf
    NullRecordStore__sinit = 1
    RecordStore__clinit()
    NullRecordStore__sv_NULL_RECORD_STORE = NullRecordStore__new_0()
    Return 0
    Return 0
End Function
Function NullRecordStore__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullRecordStore__init_0%(this%)
    RecordStore__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullRecordStore__initFields(this)
    Return 0
End Function
Function NullRecordStore__new_0%()
    Local this%
    NullRecordStore__clinit()
    this = jnew(jcid_NullRecordStore, jsize_NullRecordStore)
    NullRecordStore__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

