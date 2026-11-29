; jpackage org.allbinary.input.motion.touch.action
; jclass DiagonalDownLeftTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global DiagonalDownLeftTouchInputToGameKeyEventAction__sinit% = 0
Global DiagonalDownLeftTouchInputToGameKeyEventAction__sv_instance% = 0
Function DiagonalDownLeftTouchInputToGameKeyEventAction__sget_instance%()
    DiagonalDownLeftTouchInputToGameKeyEventAction__clinit()
    Return DiagonalDownLeftTouchInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function DiagonalDownLeftTouchInputToGameKeyEventAction__sset_instance%(v%)
    DiagonalDownLeftTouchInputToGameKeyEventAction__clinit()
    DiagonalDownLeftTouchInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function DiagonalDownLeftTouchInputToGameKeyEventAction__clinit%()
    If (DiagonalDownLeftTouchInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    DiagonalDownLeftTouchInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    DiagonalDownLeftTouchInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function DiagonalDownLeftTouchInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function DiagonalDownLeftTouchInputToGameKeyEventAction__s_getInstance_0%()
    DiagonalDownLeftTouchInputToGameKeyEventAction__clinit()
    If (DiagonalDownLeftTouchInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        DiagonalDownLeftTouchInputToGameKeyEventAction__sset_instance(DiagonalDownLeftTouchInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return DiagonalDownLeftTouchInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function DiagonalDownLeftTouchInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_e15c5273f68b0afb), jgetf_DIAGONAL_DOWN_LEFT(TouchMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DiagonalDownLeftTouchInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function DiagonalDownLeftTouchInputToGameKeyEventAction__new_0%()
    Local this%
    DiagonalDownLeftTouchInputToGameKeyEventAction__clinit()
    this = jnew(jcid_DiagonalDownLeftTouchInputToGameKeyEventAction, jsize_DiagonalDownLeftTouchInputToGameKeyEventAction)
    DiagonalDownLeftTouchInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_e15c5273f68b0afb "Diagonal Down Left Action"

