; jpackage org.allbinary.input.motion.trackball.action
; jclass DownTrackballInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
Global DownTrackballInputToGameKeyEventAction__sinit% = 0
Global DownTrackballInputToGameKeyEventAction__sv_instance% = 0
Function DownTrackballInputToGameKeyEventAction__sget_instance%()
    DownTrackballInputToGameKeyEventAction__clinit()
    Return DownTrackballInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function DownTrackballInputToGameKeyEventAction__sset_instance%(v%)
    DownTrackballInputToGameKeyEventAction__clinit()
    DownTrackballInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function DownTrackballInputToGameKeyEventAction__clinit%()
    If (DownTrackballInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    DownTrackballInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    DownTrackballInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function DownTrackballInputToGameKeyEventAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function DownTrackballInputToGameKeyEventAction__s_getInstance_0%()
    DownTrackballInputToGameKeyEventAction__clinit()
    If (DownTrackballInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        DownTrackballInputToGameKeyEventAction__sset_instance(DownTrackballInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return DownTrackballInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function DownTrackballInputToGameKeyEventAction__init_0%(this%)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_d8700c4c26cc1ef0), jgetf_DOWN(TrackballMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownTrackballInputToGameKeyEventAction__initFields(this)
    Return 0
    Return 0
End Function
Function DownTrackballInputToGameKeyEventAction__new_0%()
    Local this%
    DownTrackballInputToGameKeyEventAction__clinit()
    this = jnew(jcid_DownTrackballInputToGameKeyEventAction, jsize_DownTrackballInputToGameKeyEventAction)
    DownTrackballInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_d8700c4c26cc1ef0 "Down Action"

