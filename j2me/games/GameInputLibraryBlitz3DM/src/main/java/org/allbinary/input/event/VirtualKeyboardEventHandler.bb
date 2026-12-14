; jpackage org.allbinary.input.event
; jclass VirtualKeyboardEventHandler extends BasicEventHandler
; jfield VirtualKeyboardEventHandler SHOW_EVENT HIDE_EVENT
Global VirtualKeyboardEventHandler__sinit% = 0
Global VirtualKeyboardEventHandler__sv_gameKeyEventHandler% = 0
Function VirtualKeyboardEventHandler__sget_gameKeyEventHandler%()
    VirtualKeyboardEventHandler__clinit()
    Return VirtualKeyboardEventHandler__sv_gameKeyEventHandler
    Return 0
End Function
Function VirtualKeyboardEventHandler__sset_gameKeyEventHandler%(v%)
    VirtualKeyboardEventHandler__clinit()
    VirtualKeyboardEventHandler__sv_gameKeyEventHandler = v
    Return v
    Return 0
End Function
Function VirtualKeyboardEventHandler__clinit%()
    If (VirtualKeyboardEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardEventHandler__sinit = 1
    BasicEventHandler__clinit()
    VirtualKeyboardEventHandler__sv_gameKeyEventHandler = VirtualKeyboardEventHandler__new_0()
    Return 0
    Return 0
End Function
Function VirtualKeyboardEventHandler__initFields%(this%)
    VirtualKeyboardEventHandler__uset_SHOW_EVENT(this, VirtualKeyboardEvent__new_1(jgetf_TRUE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardEventHandler__uset_HIDE_EVENT(this, VirtualKeyboardEvent__new_1(jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VirtualKeyboardEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function VirtualKeyboardEventHandler__new_0%()
    Local this%
    VirtualKeyboardEventHandler__clinit()
    this = jnew(jcid_VirtualKeyboardEventHandler, jsize_VirtualKeyboardEventHandler)
    VirtualKeyboardEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VirtualKeyboardEventHandler__s_getInstance_0%()
    VirtualKeyboardEventHandler__clinit()
    Return VirtualKeyboardEventHandler__sget_gameKeyEventHandler()
    Return 0
    Return 0
End Function
Function VirtualKeyboardEventHandler__m_process_2__pOO%(this%, p_eventObject%, p_eventListenerInterface%)
    Local l_eventObject%, l_eventListenerInterface%, l_virtualKeyboardEventListenerInterface%
    l_eventObject = p_eventObject
    l_eventListenerInterface = p_eventListenerInterface
    l_virtualKeyboardEventListenerInterface = l_eventListenerInterface
    jm_onVirtualKeyboardEvent_1__hO__xVirtualKeyboardEvent(l_virtualKeyboardEventListenerInterface, l_eventObject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VirtualKeyboardEventHandler__m_open_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Thread__s_sleep_1__hI(120)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEvent_1__hO(this, VirtualKeyboardEventHandler__uget_SHOW_EVENT(this))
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
        jm_put_4__hSOSU(VirtualKeyboardEventHandler__uget_logUtil(this), jgetf_EXCEPTION(VirtualKeyboardEventHandler__uget_commonStrings(this)), this, jr_str(jls_7cef8a734855777c), l_e)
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
Function VirtualKeyboardEventHandler__m_close_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Thread__s_sleep_1__hI(120)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEvent_1__hO(this, VirtualKeyboardEventHandler__uget_HIDE_EVENT(this))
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
        jm_put_4__hSOSU(VirtualKeyboardEventHandler__uget_logUtil(this), jgetf_EXCEPTION(VirtualKeyboardEventHandler__uget_commonStrings(this)), this, jgetf_CLOSE(VirtualKeyboardEventHandler__uget_commonStrings(this)), l_e)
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
; jstr jls_7cef8a734855777c "open"

