; jpackage org.allbinary.input.motion.touch.action
; jclass UpTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global UpTouchInputToGameKeyEventAction__sinit% = 0
Global UpTouchInputToGameKeyEventAction__sv_instance% = 0
Function UpTouchInputToGameKeyEventAction__sget_instance%()
    UpTouchInputToGameKeyEventAction__clinit()
    Return UpTouchInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function UpTouchInputToGameKeyEventAction__sset_instance%(v%)
    UpTouchInputToGameKeyEventAction__clinit()
    UpTouchInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function UpTouchInputToGameKeyEventAction__clinit%()
    If (UpTouchInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    UpTouchInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    UpTouchInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function UpTouchInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function UpTouchInputToGameKeyEventAction__s_getInstance_0%()
    UpTouchInputToGameKeyEventAction__clinit()
    If (UpTouchInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        UpTouchInputToGameKeyEventAction__sset_instance(UpTouchInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return UpTouchInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function UpTouchInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_b79919741fffdce1), jgetf_UP(TouchMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpTouchInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function UpTouchInputToGameKeyEventAction__new_0%()
    Local this%
    UpTouchInputToGameKeyEventAction__clinit()
    this = jnew(jcid_UpTouchInputToGameKeyEventAction, jsize_UpTouchInputToGameKeyEventAction)
    UpTouchInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_b79919741fffdce1 "Up Action"

