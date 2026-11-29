; jpackage org.allbinary.input.motion.trackball.action
; jclass UpTrackballInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global UpTrackballInputToGameKeyEventAction__sinit% = 0
Global UpTrackballInputToGameKeyEventAction__sv_instance% = 0
Function UpTrackballInputToGameKeyEventAction__sget_instance%()
    UpTrackballInputToGameKeyEventAction__clinit()
    Return UpTrackballInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function UpTrackballInputToGameKeyEventAction__sset_instance%(v%)
    UpTrackballInputToGameKeyEventAction__clinit()
    UpTrackballInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function UpTrackballInputToGameKeyEventAction__clinit%()
    If (UpTrackballInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    UpTrackballInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    UpTrackballInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function UpTrackballInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function UpTrackballInputToGameKeyEventAction__s_getInstance_0%()
    UpTrackballInputToGameKeyEventAction__clinit()
    If (UpTrackballInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        UpTrackballInputToGameKeyEventAction__sset_instance(UpTrackballInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return UpTrackballInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function UpTrackballInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_b79919741fffdce1), jgetf_UP(TrackballMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpTrackballInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function UpTrackballInputToGameKeyEventAction__new_0%()
    Local this%
    UpTrackballInputToGameKeyEventAction__clinit()
    this = jnew(jcid_UpTrackballInputToGameKeyEventAction, jsize_UpTrackballInputToGameKeyEventAction)
    UpTrackballInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_b79919741fffdce1 "Up Action"

