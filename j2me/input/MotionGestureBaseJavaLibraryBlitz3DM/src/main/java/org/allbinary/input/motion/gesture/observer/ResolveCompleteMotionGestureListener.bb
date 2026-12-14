; jpackage org.allbinary.input.motion.gesture.observer
; jclass ResolveCompleteMotionGestureListener extends Object implements CompleteMotionGestureListenerInterface
; jfield ResolveCompleteMotionGestureListener logUtil
Global ResolveCompleteMotionGestureListener__sinit% = 0
Function ResolveCompleteMotionGestureListener__clinit%()
    If (ResolveCompleteMotionGestureListener__sinit <> 0) Then
        Return 0
    EndIf
    ResolveCompleteMotionGestureListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ResolveCompleteMotionGestureListener__initFields%(this%)
    ResolveCompleteMotionGestureListener__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResolveCompleteMotionGestureListener__init_0%(this%)
    Local l_commonStrings%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResolveCompleteMotionGestureListener__initFields(this)
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ResolveCompleteMotionGestureListener__uget_logUtil(this), jr_str(jls_b504d752ea1bc925), this, jgetf_CONSTRUCTOR(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListener_1__hO__xGameKeyFromMotionGestureEventListener(CompleteMotionGestureInputEventHandler__s_getInstance_0(), GameKeyFromMotionGestureEventListener__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResolveCompleteMotionGestureListener__new_0%()
    Local this%
    ResolveCompleteMotionGestureListener__clinit()
    this = jnew(jcid_ResolveCompleteMotionGestureListener, jsize_ResolveCompleteMotionGestureListener)
    ResolveCompleteMotionGestureListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResolveCompleteMotionGestureListener__m_onMotionGestureCompleted_1__pO%(this%, p_list%)
    Local l_list%, l_configuration%, l_commandActionsList%, l_size%, l_index%, jfirst_N69522%
    Local l_association%, l_completeMotionGestureInputEvent%
    l_list = p_list
    l_configuration = MotionGestureConfigurationFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commandActionsList = jm_getAssociateCommandActionsList_0(l_configuration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_commandActionsList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (l_size - 1)
    jfirst_N69522 = 1
    Repeat
        If (Not jfirst_N69522) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N69522 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_association = jr_aget(jgetf_objectArray(l_commandActionsList), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isMotionGestureArrayEquals_1__hO__xBasicArrayList(l_association, l_list) = 1) Then
            l_completeMotionGestureInputEvent = jm_getCommandAction_0(l_association)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_fireEvent_1__hO__xGameKeyCompleteMotionGestureInputEvent(CompleteMotionGestureInputEventHandler__s_getInstance_0(), l_completeMotionGestureInputEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_b504d752ea1bc925 "MotionGesture to CompleteMotionGesture Reciever"

