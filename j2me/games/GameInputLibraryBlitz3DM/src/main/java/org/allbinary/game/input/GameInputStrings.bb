; jpackage org.allbinary.game.input
; jclass GameInputStrings extends Object
; jfield GameInputStrings PROCESS_INPUT KEY_PRESSED KEY_RELEASED KEY_REPEATED ON_PRESS_GAME_KEY ON_DOWN_GAME_KEY ON_UP_GAME_KEY NO_KEY ADD_KEY_EVENT REMOVE_KEY_EVENT STRAFE_LEFT STRAFE_RIGHT PROCESS_MOTION_INPUT UDPATE_CURRENT_TOUCH_INPUT_FACTORY ENABLE_PLAYER_GAME_INPUTS ENABLE_PLAYER_GAME_INPUT
Global GameInputStrings__sinit% = 0
Global GameInputStrings__sv_instance% = 0
Function GameInputStrings__sget_instance%()
    GameInputStrings__clinit()
    Return GameInputStrings__sv_instance
    Return 0
End Function
Function GameInputStrings__sset_instance%(v%)
    GameInputStrings__clinit()
    GameInputStrings__sv_instance = v
    Return v
    Return 0
End Function
Function GameInputStrings__clinit%()
    If (GameInputStrings__sinit <> 0) Then
        Return 0
    EndIf
    GameInputStrings__sinit = 1
    Object__clinit()
    GameInputStrings__sv_instance = GameInputStrings__new_0()
    Return 0
    Return 0
End Function
Function GameInputStrings__initFields%(this%)
    GameInputStrings__uset_PROCESS_INPUT(this, jr_str(jls_91652939961a0028))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_KEY_PRESSED(this, jr_str(jls_a615daeb414d2497))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_KEY_RELEASED(this, jr_str(jls_a01c9f9ea07fde0b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_KEY_REPEATED(this, jr_str(jls_2dc054ff4a49e0d6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_ON_PRESS_GAME_KEY(this, jr_str(jls_4f0c979ffbc89d35))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_ON_DOWN_GAME_KEY(this, jr_str(jls_91fe2cc5317be1e6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_ON_UP_GAME_KEY(this, jr_str(jls_1a3ee16afbce1767))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_NO_KEY(this, jr_str(jls_0c414e046676a51c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_ADD_KEY_EVENT(this, jr_str(jls_6c1497cf8946ec58))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_REMOVE_KEY_EVENT(this, jr_str(jls_ca765808509552bb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_STRAFE_LEFT(this, jr_str(jls_2db24b48f9607b26))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_STRAFE_RIGHT(this, jr_str(jls_37e1110807075731))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_PROCESS_MOTION_INPUT(this, jr_str(jls_c551b3b482c5615b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_UDPATE_CURRENT_TOUCH_INPUT_FACTORY(this, jr_str(jls_70b3d0422891eb6b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_ENABLE_PLAYER_GAME_INPUTS(this, jr_str(jls_5f1ce87394f2fe0b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputStrings__uset_ENABLE_PLAYER_GAME_INPUT(this, jr_str(jls_105ea07e6cd5350a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInputStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameInputStrings__initFields(this)
    Return 0
End Function
Function GameInputStrings__new_0%()
    Local this%
    GameInputStrings__clinit()
    this = jnew(jcid_GameInputStrings, jsize_GameInputStrings)
    GameInputStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInputStrings__s_getInstance_0%()
    GameInputStrings__clinit()
    Return GameInputStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_0c414e046676a51c "Key Code Not Mapped For Game: "
; jstr jls_105ea07e6cd5350a "Enabling PlayerGameInput: "
; jstr jls_1a3ee16afbce1767 "onUpGameKeyEvent"
; jstr jls_2db24b48f9607b26 "strafeLeft"
; jstr jls_2dc054ff4a49e0d6 "keyRepeated"
; jstr jls_37e1110807075731 "strafeRight"
; jstr jls_4f0c979ffbc89d35 "onPressGameKeyEvent"
; jstr jls_5f1ce87394f2fe0b "Enabling PlayerGameInputs: "
; jstr jls_6c1497cf8946ec58 "addGameKeyEvent"
; jstr jls_70b3d0422891eb6b "updateCurrentTouchInputFactory"
; jstr jls_91652939961a0028 "processInput"
; jstr jls_91fe2cc5317be1e6 "onDownGameKeyEvent"
; jstr jls_a01c9f9ea07fde0b "keyReleased"
; jstr jls_a615daeb414d2497 "keyPressed"
; jstr jls_c551b3b482c5615b "processMotionInput"
; jstr jls_ca765808509552bb "removeGameKeyEvent"

