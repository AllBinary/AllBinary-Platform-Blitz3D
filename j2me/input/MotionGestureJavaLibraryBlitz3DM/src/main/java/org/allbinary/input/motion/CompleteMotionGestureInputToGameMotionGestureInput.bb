; jpackage org.allbinary.input.motion
; jclass CompleteMotionGestureInputToGameMotionGestureInput extends Object
; jfield CompleteMotionGestureInputToGameMotionGestureInput logUtil
Global CompleteMotionGestureInputToGameMotionGestureInput__sinit% = 0
Global CompleteMotionGestureInputToGameMotionGestureInput__sv_instance% = 0
Function CompleteMotionGestureInputToGameMotionGestureInput__sget_instance%()
    CompleteMotionGestureInputToGameMotionGestureInput__clinit()
    Return CompleteMotionGestureInputToGameMotionGestureInput__sv_instance
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__sset_instance%(v%)
    CompleteMotionGestureInputToGameMotionGestureInput__clinit()
    CompleteMotionGestureInputToGameMotionGestureInput__sv_instance = v
    Return v
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__clinit%()
    If (CompleteMotionGestureInputToGameMotionGestureInput__sinit <> 0) Then
        Return 0
    EndIf
    CompleteMotionGestureInputToGameMotionGestureInput__sinit = 1
    Object__clinit()
    CompleteMotionGestureInputToGameMotionGestureInput__sv_instance = CompleteMotionGestureInputToGameMotionGestureInput__new_0()
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__initFields%(this%)
    CompleteMotionGestureInputToGameMotionGestureInput__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CompleteMotionGestureInputToGameMotionGestureInput__initFields(this)
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__new_0%()
    Local this%
    CompleteMotionGestureInputToGameMotionGestureInput__clinit()
    this = jnew(jcid_CompleteMotionGestureInputToGameMotionGestureInput, jsize_CompleteMotionGestureInputToGameMotionGestureInput)
    CompleteMotionGestureInputToGameMotionGestureInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__s_getInstance_0%()
    CompleteMotionGestureInputToGameMotionGestureInput__clinit()
    Return CompleteMotionGestureInputToGameMotionGestureInput__sget_instance()
    Return 0
    Return 0
End Function
Function CompleteMotionGestureInputToGameMotionGestureInput__m_init_0%(this%)
    Local l_commonStrings%, l_motionGestureConfiguration%, l_touchMotionGestureFactory%, l_list%
    Local jt_0%, l_e%
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        PreLogUtil__s_put_3__hSOS(jr_str(jls_0eead5602c3697b2), this, jgetf_INIT(l_commonStrings))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_motionGestureConfiguration = MotionGestureConfigurationFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_touchMotionGestureFactory = TouchMotionGestureFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_list, jgetf_DIAGONAL_DOWN_LEFT(l_touchMotionGestureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addMotionGestureAction_2__hOU(l_motionGestureConfiguration, l_list, DiagonalDownLeftTouchInputToGameKeyEventAction__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_list, jgetf_DIAGONAL_DOWN_RIGHT(l_touchMotionGestureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addMotionGestureAction_2__hOU(l_motionGestureConfiguration, l_list, DiagonalDownRightTouchInputToGameKeyEventAction__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_list, jgetf_DIAGONAL_UP_LEFT(l_touchMotionGestureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addMotionGestureAction_2__hOU(l_motionGestureConfiguration, l_list, DiagonalUpLeftTouchInputToGameKeyEventAction__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_list, jgetf_DIAGONAL_UP_RIGHT(l_touchMotionGestureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addMotionGestureAction_2__hOU(l_motionGestureConfiguration, l_list, DiagonalUpRightTouchInputToGameKeyEventAction__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_list, jgetf_LEFT(l_touchMotionGestureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addMotionGestureAction_2__hOU(l_motionGestureConfiguration, l_list, LeftTouchInputToGameKeyEventAction__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_list, jgetf_RIGHT(l_touchMotionGestureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addMotionGestureAction_2__hOU(l_motionGestureConfiguration, l_list, RightTouchInputToGameKeyEventAction__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_list, jgetf_DOWN(l_touchMotionGestureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addMotionGestureAction_2__hOU(l_motionGestureConfiguration, l_list, DownTouchInputToGameKeyEventAction__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_list, jgetf_UP(l_touchMotionGestureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addMotionGestureAction_2__hOU(l_motionGestureConfiguration, l_list, UpTouchInputToGameKeyEventAction__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_list, jgetf_RELEASED(l_touchMotionGestureFactory))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addMotionGestureAction_2__hOU(l_motionGestureConfiguration, l_list, ReleaseTouchInputToGameKeyEventAction__s_getInstance_0())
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
        jm_put_4__hSOSU(CompleteMotionGestureInputToGameMotionGestureInput__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_INIT(l_commonStrings), l_e)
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
; jstr jls_0eead5602c3697b2 "Compound Motion Gestures"

