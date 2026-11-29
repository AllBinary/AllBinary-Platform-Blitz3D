; jpackage org.allbinary.input.motion.touch.action
; jclass DiagonalUpRightTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global DiagonalUpRightTouchInputToGameKeyEventAction__sinit% = 0
Global DiagonalUpRightTouchInputToGameKeyEventAction__sv_instance% = 0
Function DiagonalUpRightTouchInputToGameKeyEventAction__sget_instance%()
    DiagonalUpRightTouchInputToGameKeyEventAction__clinit()
    Return DiagonalUpRightTouchInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function DiagonalUpRightTouchInputToGameKeyEventAction__sset_instance%(v%)
    DiagonalUpRightTouchInputToGameKeyEventAction__clinit()
    DiagonalUpRightTouchInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function DiagonalUpRightTouchInputToGameKeyEventAction__clinit%()
    If (DiagonalUpRightTouchInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    DiagonalUpRightTouchInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    DiagonalUpRightTouchInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function DiagonalUpRightTouchInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function DiagonalUpRightTouchInputToGameKeyEventAction__s_getInstance_0%()
    DiagonalUpRightTouchInputToGameKeyEventAction__clinit()
    If (DiagonalUpRightTouchInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        DiagonalUpRightTouchInputToGameKeyEventAction__sset_instance(DiagonalUpRightTouchInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return DiagonalUpRightTouchInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function DiagonalUpRightTouchInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_e4f280e94a4c88e9), jgetf_DIAGONAL_UP_RIGHT(TouchMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiagonalUpRightTouchInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function DiagonalUpRightTouchInputToGameKeyEventAction__new_0%()
    Local this%
    DiagonalUpRightTouchInputToGameKeyEventAction__clinit()
    this = jnew(jcid_DiagonalUpRightTouchInputToGameKeyEventAction, jsize_DiagonalUpRightTouchInputToGameKeyEventAction)
    DiagonalUpRightTouchInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_e4f280e94a4c88e9 "Diagonal Up Right Action"

