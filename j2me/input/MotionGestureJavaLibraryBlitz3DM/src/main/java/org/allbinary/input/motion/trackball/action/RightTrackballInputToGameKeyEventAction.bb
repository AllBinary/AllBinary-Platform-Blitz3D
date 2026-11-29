; jpackage org.allbinary.input.motion.trackball.action
; jclass RightTrackballInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global RightTrackballInputToGameKeyEventAction__sinit% = 0
Global RightTrackballInputToGameKeyEventAction__sv_instance% = 0
Function RightTrackballInputToGameKeyEventAction__sget_instance%()
    RightTrackballInputToGameKeyEventAction__clinit()
    Return RightTrackballInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function RightTrackballInputToGameKeyEventAction__sset_instance%(v%)
    RightTrackballInputToGameKeyEventAction__clinit()
    RightTrackballInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function RightTrackballInputToGameKeyEventAction__clinit%()
    If (RightTrackballInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    RightTrackballInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    RightTrackballInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function RightTrackballInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function RightTrackballInputToGameKeyEventAction__s_getInstance_0%()
    RightTrackballInputToGameKeyEventAction__clinit()
    If (RightTrackballInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        RightTrackballInputToGameKeyEventAction__sset_instance(RightTrackballInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return RightTrackballInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function RightTrackballInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_0022d06be852f207), jgetf_RIGHT(TrackballMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RightTrackballInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function RightTrackballInputToGameKeyEventAction__new_0%()
    Local this%
    RightTrackballInputToGameKeyEventAction__clinit()
    this = jnew(jcid_RightTrackballInputToGameKeyEventAction, jsize_RightTrackballInputToGameKeyEventAction)
    RightTrackballInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0022d06be852f207 "Right Action"

