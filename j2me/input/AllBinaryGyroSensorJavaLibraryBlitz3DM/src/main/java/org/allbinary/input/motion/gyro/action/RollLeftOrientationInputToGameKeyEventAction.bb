; jpackage org.allbinary.input.motion.gyro.action
; jclass RollLeftOrientationInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global RollLeftOrientationInputToGameKeyEventAction__sinit% = 0
Global RollLeftOrientationInputToGameKeyEventAction__sv_instance% = 0
Function RollLeftOrientationInputToGameKeyEventAction__sget_instance%()
    RollLeftOrientationInputToGameKeyEventAction__clinit()
    Return RollLeftOrientationInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function RollLeftOrientationInputToGameKeyEventAction__sset_instance%(v%)
    RollLeftOrientationInputToGameKeyEventAction__clinit()
    RollLeftOrientationInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function RollLeftOrientationInputToGameKeyEventAction__clinit%()
    If (RollLeftOrientationInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    RollLeftOrientationInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    RollLeftOrientationInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function RollLeftOrientationInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function RollLeftOrientationInputToGameKeyEventAction__s_getInstance_0%()
    RollLeftOrientationInputToGameKeyEventAction__clinit()
    If (RollLeftOrientationInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        RollLeftOrientationInputToGameKeyEventAction__sset_instance(RollLeftOrientationInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return RollLeftOrientationInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function RollLeftOrientationInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_44f0e0a5fe403f71), jgetf_ROLL_LEFT(OrientationMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RollLeftOrientationInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function RollLeftOrientationInputToGameKeyEventAction__new_0%()
    Local this%
    RollLeftOrientationInputToGameKeyEventAction__clinit()
    this = jnew(jcid_RollLeftOrientationInputToGameKeyEventAction, jsize_RollLeftOrientationInputToGameKeyEventAction)
    RollLeftOrientationInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_44f0e0a5fe403f71 "Roll Left Action"

