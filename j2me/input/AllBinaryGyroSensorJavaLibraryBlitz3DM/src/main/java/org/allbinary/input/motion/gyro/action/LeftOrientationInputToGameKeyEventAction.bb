; jpackage org.allbinary.input.motion.gyro.action
; jclass LeftOrientationInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global LeftOrientationInputToGameKeyEventAction__sinit% = 0
Global LeftOrientationInputToGameKeyEventAction__sv_instance% = 0
Function LeftOrientationInputToGameKeyEventAction__sget_instance%()
    LeftOrientationInputToGameKeyEventAction__clinit()
    Return LeftOrientationInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function LeftOrientationInputToGameKeyEventAction__sset_instance%(v%)
    LeftOrientationInputToGameKeyEventAction__clinit()
    LeftOrientationInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function LeftOrientationInputToGameKeyEventAction__clinit%()
    If (LeftOrientationInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    LeftOrientationInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    LeftOrientationInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function LeftOrientationInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function LeftOrientationInputToGameKeyEventAction__s_getInstance_0%()
    LeftOrientationInputToGameKeyEventAction__clinit()
    If (LeftOrientationInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        LeftOrientationInputToGameKeyEventAction__sset_instance(LeftOrientationInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return LeftOrientationInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function LeftOrientationInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_c8663ed11174d69f), jgetf_LEFT(OrientationMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LeftOrientationInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function LeftOrientationInputToGameKeyEventAction__new_0%()
    Local this%
    LeftOrientationInputToGameKeyEventAction__clinit()
    this = jnew(jcid_LeftOrientationInputToGameKeyEventAction, jsize_LeftOrientationInputToGameKeyEventAction)
    LeftOrientationInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_c8663ed11174d69f "Left Action"

