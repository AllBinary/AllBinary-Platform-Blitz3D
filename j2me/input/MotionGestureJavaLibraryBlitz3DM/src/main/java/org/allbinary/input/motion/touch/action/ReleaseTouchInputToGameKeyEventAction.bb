; jpackage org.allbinary.input.motion.touch.action
; jclass ReleaseTouchInputToGameKeyEventAction extends GameKeyCompleteMotionGestureInputEvent
; jfield ReleaseTouchInputToGameKeyEventAction NONE
Global ReleaseTouchInputToGameKeyEventAction__sinit% = 0
Global ReleaseTouchInputToGameKeyEventAction__sv_instance% = 0
Function ReleaseTouchInputToGameKeyEventAction__sget_instance%()
    ReleaseTouchInputToGameKeyEventAction__clinit()
    Return ReleaseTouchInputToGameKeyEventAction__sv_instance
    Return 0
End Function
Function ReleaseTouchInputToGameKeyEventAction__sset_instance%(v%)
    ReleaseTouchInputToGameKeyEventAction__clinit()
    ReleaseTouchInputToGameKeyEventAction__sv_instance = v
    Return v
    Return 0
End Function
Function ReleaseTouchInputToGameKeyEventAction__clinit%()
    If (ReleaseTouchInputToGameKeyEventAction__sinit <> 0) Then
        Return 0
    EndIf
    ReleaseTouchInputToGameKeyEventAction__sinit = 1
    GameKeyCompleteMotionGestureInputEvent__clinit()
    ReleaseTouchInputToGameKeyEventAction__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function ReleaseTouchInputToGameKeyEventAction__initFields%(this%)
    ReleaseTouchInputToGameKeyEventAction__uset_NONE(this, jgetf_NONE(GameKeyFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseTouchInputToGameKeyEventAction__s_getInstance_0%()
    ReleaseTouchInputToGameKeyEventAction__clinit()
    If (ReleaseTouchInputToGameKeyEventAction__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        ReleaseTouchInputToGameKeyEventAction__sset_instance(ReleaseTouchInputToGameKeyEventAction__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return ReleaseTouchInputToGameKeyEventAction__sget_instance()
    Return 0
    Return 0
End Function
Function ReleaseTouchInputToGameKeyEventAction__init_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    GameKeyCompleteMotionGestureInputEvent__init_3(this, jr_str(jls_72eead3df97123be), jgetf_RELEASED(TouchMotionGestureFactory__s_getInstance_0()), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ReleaseTouchInputToGameKeyEventAction__initFields(this)
    Repeat
        jm_setGameKey_1__hO(this, ReleaseTouchInputToGameKeyEventAction__uget_NONE(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setGameKeyEvent_1__hU(this, jm_getInstanceForInput_2__hOO(GameKeyEventFactory__s_getInstance_0(), this, ReleaseTouchInputToGameKeyEventAction__uget_NONE(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(ReleaseTouchInputToGameKeyEventAction__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ReleaseTouchInputToGameKeyEventAction__new_0%()
    Local this%
    ReleaseTouchInputToGameKeyEventAction__clinit()
    this = jnew(jcid_ReleaseTouchInputToGameKeyEventAction, jsize_ReleaseTouchInputToGameKeyEventAction)
    ReleaseTouchInputToGameKeyEventAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ReleaseTouchInputToGameKeyEventAction__m_update_0%(this%)
    Return 0
    Return 0
End Function
; jstr jls_72eead3df97123be "Release Action"

