; jpackage org.allbinary.input.motion.touch.action
; jclass DiagonalDownRightTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global DiagonalDownRightTouchInputToGameKeyEventAction__sinit% = 0
Global DiagonalDownRightTouchInputToGameKeyEventAction__sv_instance% = 0
Function DiagonalDownRightTouchInputToGameKeyEventAction__sget_instance%()
    DiagonalDownRightTouchInputToGameKeyEventAction__clinit()
    Return DiagonalDownRightTouchInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function DiagonalDownRightTouchInputToGameKeyEventAction__sset_instance%(v%)
    DiagonalDownRightTouchInputToGameKeyEventAction__clinit()
    DiagonalDownRightTouchInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function DiagonalDownRightTouchInputToGameKeyEventAction__clinit%()
    If (DiagonalDownRightTouchInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    DiagonalDownRightTouchInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    DiagonalDownRightTouchInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function DiagonalDownRightTouchInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function DiagonalDownRightTouchInputToGameKeyEventAction__s_getInstance_0%()
    DiagonalDownRightTouchInputToGameKeyEventAction__clinit()
    If (DiagonalDownRightTouchInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        DiagonalDownRightTouchInputToGameKeyEventAction__sset_instance(DiagonalDownRightTouchInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return DiagonalDownRightTouchInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function DiagonalDownRightTouchInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_ef05ebd7b7a4447d), jgetf_DIAGONAL_DOWN_RIGHT(TouchMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiagonalDownRightTouchInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function DiagonalDownRightTouchInputToGameKeyEventAction__new_0%()
    Local this%
    DiagonalDownRightTouchInputToGameKeyEventAction__clinit()
    this = jnew(jcid_DiagonalDownRightTouchInputToGameKeyEventAction, jsize_DiagonalDownRightTouchInputToGameKeyEventAction)
    DiagonalDownRightTouchInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_ef05ebd7b7a4447d "Diagonal Down Right Action"

