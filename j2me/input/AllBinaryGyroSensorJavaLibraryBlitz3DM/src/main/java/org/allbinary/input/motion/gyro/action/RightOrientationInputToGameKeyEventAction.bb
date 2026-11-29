; jpackage org.allbinary.input.motion.gyro.action
; jclass RightOrientationInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global RightOrientationInputToGameKeyEventAction__sinit% = 0
Global RightOrientationInputToGameKeyEventAction__sv_instance% = 0
Function RightOrientationInputToGameKeyEventAction__sget_instance%()
    RightOrientationInputToGameKeyEventAction__clinit()
    Return RightOrientationInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function RightOrientationInputToGameKeyEventAction__sset_instance%(v%)
    RightOrientationInputToGameKeyEventAction__clinit()
    RightOrientationInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function RightOrientationInputToGameKeyEventAction__clinit%()
    If (RightOrientationInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    RightOrientationInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    RightOrientationInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function RightOrientationInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function RightOrientationInputToGameKeyEventAction__s_getInstance_0%()
    RightOrientationInputToGameKeyEventAction__clinit()
    If (RightOrientationInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        RightOrientationInputToGameKeyEventAction__sset_instance(RightOrientationInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return RightOrientationInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function RightOrientationInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_0022d06be852f207), jgetf_RIGHT(OrientationMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RightOrientationInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function RightOrientationInputToGameKeyEventAction__new_0%()
    Local this%
    RightOrientationInputToGameKeyEventAction__clinit()
    this = jnew(jcid_RightOrientationInputToGameKeyEventAction, jsize_RightOrientationInputToGameKeyEventAction)
    RightOrientationInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0022d06be852f207 "Right Action"

