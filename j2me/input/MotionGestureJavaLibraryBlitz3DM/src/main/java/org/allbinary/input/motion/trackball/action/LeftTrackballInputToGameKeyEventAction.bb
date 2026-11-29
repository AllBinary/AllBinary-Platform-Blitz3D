; jpackage org.allbinary.input.motion.trackball.action
; jclass LeftTrackballInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global LeftTrackballInputToGameKeyEventAction__sinit% = 0
Global LeftTrackballInputToGameKeyEventAction__sv_instance% = 0
Function LeftTrackballInputToGameKeyEventAction__sget_instance%()
    LeftTrackballInputToGameKeyEventAction__clinit()
    Return LeftTrackballInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function LeftTrackballInputToGameKeyEventAction__sset_instance%(v%)
    LeftTrackballInputToGameKeyEventAction__clinit()
    LeftTrackballInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function LeftTrackballInputToGameKeyEventAction__clinit%()
    If (LeftTrackballInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    LeftTrackballInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    LeftTrackballInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function LeftTrackballInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function LeftTrackballInputToGameKeyEventAction__s_getInstance_0%()
    LeftTrackballInputToGameKeyEventAction__clinit()
    If (LeftTrackballInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        LeftTrackballInputToGameKeyEventAction__sset_instance(LeftTrackballInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return LeftTrackballInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function LeftTrackballInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_c8663ed11174d69f), jgetf_LEFT(TrackballMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LeftTrackballInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function LeftTrackballInputToGameKeyEventAction__new_0%()
    Local this%
    LeftTrackballInputToGameKeyEventAction__clinit()
    this = jnew(jcid_LeftTrackballInputToGameKeyEventAction, jsize_LeftTrackballInputToGameKeyEventAction)
    LeftTrackballInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_c8663ed11174d69f "Left Action"

