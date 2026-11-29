; jpackage org.allbinary.game
; jclass GameInfoData extends Object
; jfield GameInfoData GAME_TYPE GAME_MODE PLAYER_TYPE HIGHEST_LEVEL CURRENT_LEVEL SOFTWARE_INFORMATION
Global GameInfoData__sinit% = 0
Global GameInfoData__sv_instance% = 0
Function GameInfoData__sget_instance%()
    GameInfoData__clinit()
    Return GameInfoData__sv_instance
    Return 0
End Function
Function GameInfoData__sset_instance%(v%)
    GameInfoData__clinit()
    GameInfoData__sv_instance = v
    Return v
    Return 0
End Function
Function GameInfoData__clinit%()
    If (GameInfoData__sinit <> 0) Then
        Return 0
    EndIf
    GameInfoData__sinit = 1
    Object__clinit()
    GameInfoData__sv_instance = GameInfoData__new_0()
    Return 0
    Return 0
End Function
Function GameInfoData__initFields%(this%)
    GameInfoData__uset_GAME_TYPE(this, jr_str(jls_852c2ee8f8413d83))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInfoData__uset_GAME_MODE(this, jr_str(jls_94f5ead09cf63c8c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInfoData__uset_PLAYER_TYPE(this, jr_str(jls_99ae6b0a76b69609))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInfoData__uset_HIGHEST_LEVEL(this, jr_str(jls_fa52b630a88b9123))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInfoData__uset_CURRENT_LEVEL(this, jr_str(jls_f6a96ec2c86b86ff))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInfoData__uset_SOFTWARE_INFORMATION(this, jr_str(jls_c12e41a7633c33e2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInfoData__s_getInstance_0%()
    GameInfoData__clinit()
    Return GameInfoData__sget_instance()
    Return 0
    Return 0
End Function
Function GameInfoData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInfoData__initFields(this)
    Return 0
    Return 0
End Function
Function GameInfoData__new_0%()
    Local this%
    GameInfoData__clinit()
    this = jnew(jcid_GameInfoData, jsize_GameInfoData)
    GameInfoData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_852c2ee8f8413d83 "GAME_TYPE"
; jstr jls_94f5ead09cf63c8c "GAME_MODE"
; jstr jls_99ae6b0a76b69609 "PLAYER_TYPE"
; jstr jls_c12e41a7633c33e2 "SOFTWARE_INFORMATION"
; jstr jls_f6a96ec2c86b86ff "CURRENT_LEVEL"
; jstr jls_fa52b630a88b9123 "HIGHEST_LEVEL"

