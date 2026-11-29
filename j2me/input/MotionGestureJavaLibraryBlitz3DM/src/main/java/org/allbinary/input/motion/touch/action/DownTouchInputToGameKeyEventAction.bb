; jpackage org.allbinary.input.motion.touch.action
; jclass DownTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global DownTouchInputToGameKeyEventAction__sinit% = 0
Global DownTouchInputToGameKeyEventAction__sv_instance% = 0
Function DownTouchInputToGameKeyEventAction__sget_instance%()
    DownTouchInputToGameKeyEventAction__clinit()
    Return DownTouchInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function DownTouchInputToGameKeyEventAction__sset_instance%(v%)
    DownTouchInputToGameKeyEventAction__clinit()
    DownTouchInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function DownTouchInputToGameKeyEventAction__clinit%()
    If (DownTouchInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    DownTouchInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    DownTouchInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function DownTouchInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function DownTouchInputToGameKeyEventAction__s_getInstance_0%()
    DownTouchInputToGameKeyEventAction__clinit()
    If (DownTouchInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        DownTouchInputToGameKeyEventAction__sset_instance(DownTouchInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return DownTouchInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function DownTouchInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_d8700c4c26cc1ef0), jgetf_DOWN(TouchMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownTouchInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function DownTouchInputToGameKeyEventAction__new_0%()
    Local this%
    DownTouchInputToGameKeyEventAction__clinit()
    this = jnew(jcid_DownTouchInputToGameKeyEventAction, jsize_DownTouchInputToGameKeyEventAction)
    DownTouchInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_d8700c4c26cc1ef0 "Down Action"

