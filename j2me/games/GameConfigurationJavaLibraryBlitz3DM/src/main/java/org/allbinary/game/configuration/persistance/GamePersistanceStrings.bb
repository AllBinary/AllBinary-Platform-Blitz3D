; jpackage org.allbinary.game.configuration.persistance
; jclass GamePersistanceStrings extends Object
; jfield GamePersistanceStrings SAVED_GAME_RECORD_ID SAVED_GAME_CONFIGURATION_RECORD_ID DEFAULT_INPUT_MAPPING_RECORD_ID SAVED_INPUT_CONFIGURATION_RECORD_ID
Global GamePersistanceStrings__sinit% = 0
Global GamePersistanceStrings__sv_instance% = 0
Function GamePersistanceStrings__sget_instance%()
    GamePersistanceStrings__clinit()
    Return GamePersistanceStrings__sv_instance
    Return 0
End Function
Function GamePersistanceStrings__sset_instance%(v%)
    GamePersistanceStrings__clinit()
    GamePersistanceStrings__sv_instance = v
    Return v
    Return 0
End Function
Function GamePersistanceStrings__clinit%()
    If (GamePersistanceStrings__sinit <> 0) Then
        Return 0
    EndIf
    GamePersistanceStrings__sinit = 1
    Object__clinit()
    GamePersistanceStrings__sv_instance = GamePersistanceStrings__new_0()
    Return 0
    Return 0
End Function
Function GamePersistanceStrings__initFields%(this%)
    GamePersistanceStrings__uset_SAVED_GAME_RECORD_ID(this, jr_str(jls_aaaf5e1c20d978fa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GamePersistanceStrings__uset_SAVED_GAME_CONFIGURATION_RECORD_ID(this, jr_str(jls_19acc90827f52b31))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GamePersistanceStrings__uset_DEFAULT_INPUT_MAPPING_RECORD_ID(this, jr_str(jls_29ae2adff02bc19c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GamePersistanceStrings__uset_SAVED_INPUT_CONFIGURATION_RECORD_ID(this, jr_str(jls_2ac9886f371ded1a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GamePersistanceStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GamePersistanceStrings__initFields(this)
    Return 0
End Function
Function GamePersistanceStrings__new_0%()
    Local this%
    GamePersistanceStrings__clinit()
    this = jnew(jcid_GamePersistanceStrings, jsize_GamePersistanceStrings)
    GamePersistanceStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GamePersistanceStrings__s_getInstance_0%()
    GamePersistanceStrings__clinit()
    Return GamePersistanceStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_19acc90827f52b31 "_SGC"
; jstr jls_29ae2adff02bc19c "_DIM"
; jstr jls_2ac9886f371ded1a "_SIC"
; jstr jls_aaaf5e1c20d978fa "_SG"

