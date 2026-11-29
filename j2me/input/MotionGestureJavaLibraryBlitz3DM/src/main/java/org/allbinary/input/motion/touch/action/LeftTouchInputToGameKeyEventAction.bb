; jpackage org.allbinary.input.motion.touch.action
; jclass LeftTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global LeftTouchInputToGameKeyEventAction__sinit% = 0
Global LeftTouchInputToGameKeyEventAction__sv_instance% = 0
Function LeftTouchInputToGameKeyEventAction__sget_instance%()
    LeftTouchInputToGameKeyEventAction__clinit()
    Return LeftTouchInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function LeftTouchInputToGameKeyEventAction__sset_instance%(v%)
    LeftTouchInputToGameKeyEventAction__clinit()
    LeftTouchInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function LeftTouchInputToGameKeyEventAction__clinit%()
    If (LeftTouchInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    LeftTouchInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    LeftTouchInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function LeftTouchInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function LeftTouchInputToGameKeyEventAction__s_getInstance_0%()
    LeftTouchInputToGameKeyEventAction__clinit()
    If (LeftTouchInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        LeftTouchInputToGameKeyEventAction__sset_instance(LeftTouchInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return LeftTouchInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function LeftTouchInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_c8663ed11174d69f), jgetf_LEFT(TouchMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LeftTouchInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function LeftTouchInputToGameKeyEventAction__new_0%()
    Local this%
    LeftTouchInputToGameKeyEventAction__clinit()
    this = jnew(jcid_LeftTouchInputToGameKeyEventAction, jsize_LeftTouchInputToGameKeyEventAction)
    LeftTouchInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_c8663ed11174d69f "Left Action"

