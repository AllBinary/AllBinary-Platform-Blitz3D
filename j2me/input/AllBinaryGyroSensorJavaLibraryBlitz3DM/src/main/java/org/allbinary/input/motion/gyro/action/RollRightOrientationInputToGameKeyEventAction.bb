; jpackage org.allbinary.input.motion.gyro.action
; jclass RollRightOrientationInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global RollRightOrientationInputToGameKeyEventAction__sinit% = 0
Global RollRightOrientationInputToGameKeyEventAction__sv_instance% = 0
Function RollRightOrientationInputToGameKeyEventAction__sget_instance%()
    RollRightOrientationInputToGameKeyEventAction__clinit()
    Return RollRightOrientationInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function RollRightOrientationInputToGameKeyEventAction__sset_instance%(v%)
    RollRightOrientationInputToGameKeyEventAction__clinit()
    RollRightOrientationInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function RollRightOrientationInputToGameKeyEventAction__clinit%()
    If (RollRightOrientationInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    RollRightOrientationInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    RollRightOrientationInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function RollRightOrientationInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function RollRightOrientationInputToGameKeyEventAction__s_getInstance_0%()
    RollRightOrientationInputToGameKeyEventAction__clinit()
    If (RollRightOrientationInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        RollRightOrientationInputToGameKeyEventAction__sset_instance(RollRightOrientationInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return RollRightOrientationInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function RollRightOrientationInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_c34ad958f9a65511), jgetf_ROLL_RIGHT(OrientationMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RollRightOrientationInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function RollRightOrientationInputToGameKeyEventAction__new_0%()
    Local this%
    RollRightOrientationInputToGameKeyEventAction__clinit()
    this = jnew(jcid_RollRightOrientationInputToGameKeyEventAction, jsize_RollRightOrientationInputToGameKeyEventAction)
    RollRightOrientationInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_c34ad958f9a65511 "Roll Right Action"

