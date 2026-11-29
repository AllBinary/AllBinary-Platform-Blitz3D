; jpackage org.allbinary.input.motion.touch.action
; jclass RightTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global RightTouchInputToGameKeyEventAction__sinit% = 0
Global RightTouchInputToGameKeyEventAction__sv_instance% = 0
Function RightTouchInputToGameKeyEventAction__sget_instance%()
    RightTouchInputToGameKeyEventAction__clinit()
    Return RightTouchInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function RightTouchInputToGameKeyEventAction__sset_instance%(v%)
    RightTouchInputToGameKeyEventAction__clinit()
    RightTouchInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function RightTouchInputToGameKeyEventAction__clinit%()
    If (RightTouchInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    RightTouchInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    RightTouchInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function RightTouchInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function RightTouchInputToGameKeyEventAction__s_getInstance_0%()
    RightTouchInputToGameKeyEventAction__clinit()
    If (RightTouchInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        RightTouchInputToGameKeyEventAction__sset_instance(RightTouchInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return RightTouchInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function RightTouchInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_0022d06be852f207), jgetf_RIGHT(TouchMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RightTouchInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function RightTouchInputToGameKeyEventAction__new_0%()
    Local this%
    RightTouchInputToGameKeyEventAction__clinit()
    this = jnew(jcid_RightTouchInputToGameKeyEventAction, jsize_RightTouchInputToGameKeyEventAction)
    RightTouchInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0022d06be852f207 "Right Action"

