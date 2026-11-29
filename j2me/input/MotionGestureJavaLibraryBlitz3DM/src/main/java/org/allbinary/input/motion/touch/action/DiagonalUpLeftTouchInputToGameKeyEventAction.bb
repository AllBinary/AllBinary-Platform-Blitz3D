; jpackage org.allbinary.input.motion.touch.action
; jclass DiagonalUpLeftTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global DiagonalUpLeftTouchInputToGameKeyEventAction__sinit% = 0
Global DiagonalUpLeftTouchInputToGameKeyEventAction__sv_instance% = 0
Function DiagonalUpLeftTouchInputToGameKeyEventAction__sget_instance%()
    DiagonalUpLeftTouchInputToGameKeyEventAction__clinit()
    Return DiagonalUpLeftTouchInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function DiagonalUpLeftTouchInputToGameKeyEventAction__sset_instance%(v%)
    DiagonalUpLeftTouchInputToGameKeyEventAction__clinit()
    DiagonalUpLeftTouchInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function DiagonalUpLeftTouchInputToGameKeyEventAction__clinit%()
    If (DiagonalUpLeftTouchInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    DiagonalUpLeftTouchInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    DiagonalUpLeftTouchInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function DiagonalUpLeftTouchInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function DiagonalUpLeftTouchInputToGameKeyEventAction__s_getInstance_0%()
    DiagonalUpLeftTouchInputToGameKeyEventAction__clinit()
    If (DiagonalUpLeftTouchInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        DiagonalUpLeftTouchInputToGameKeyEventAction__sset_instance(DiagonalUpLeftTouchInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return DiagonalUpLeftTouchInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function DiagonalUpLeftTouchInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_b8999fbc2c51df12), jgetf_DIAGONAL_UP_LEFT(TouchMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiagonalUpLeftTouchInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function DiagonalUpLeftTouchInputToGameKeyEventAction__new_0%()
    Local this%
    DiagonalUpLeftTouchInputToGameKeyEventAction__clinit()
    this = jnew(jcid_DiagonalUpLeftTouchInputToGameKeyEventAction, jsize_DiagonalUpLeftTouchInputToGameKeyEventAction)
    DiagonalUpLeftTouchInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_b8999fbc2c51df12 "Diagonal Up Left Action"

