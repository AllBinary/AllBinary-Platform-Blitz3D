; jpackage org.allbinary.input.motion.gyro.action
; jclass DownOrientationInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global DownOrientationInputToGameKeyEventAction__sinit% = 0
Global DownOrientationInputToGameKeyEventAction__sv_instance% = 0
Function DownOrientationInputToGameKeyEventAction__sget_instance%()
    DownOrientationInputToGameKeyEventAction__clinit()
    Return DownOrientationInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function DownOrientationInputToGameKeyEventAction__sset_instance%(v%)
    DownOrientationInputToGameKeyEventAction__clinit()
    DownOrientationInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function DownOrientationInputToGameKeyEventAction__clinit%()
    If (DownOrientationInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    DownOrientationInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    DownOrientationInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function DownOrientationInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function DownOrientationInputToGameKeyEventAction__s_getInstance_0%()
    DownOrientationInputToGameKeyEventAction__clinit()
    If (DownOrientationInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        DownOrientationInputToGameKeyEventAction__sset_instance(DownOrientationInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return DownOrientationInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function DownOrientationInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_d8700c4c26cc1ef0), jgetf_DOWN(OrientationMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownOrientationInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function DownOrientationInputToGameKeyEventAction__new_0%()
    Local this%
    DownOrientationInputToGameKeyEventAction__clinit()
    this = jnew(jcid_DownOrientationInputToGameKeyEventAction, jsize_DownOrientationInputToGameKeyEventAction)
    DownOrientationInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_d8700c4c26cc1ef0 "Down Action"

