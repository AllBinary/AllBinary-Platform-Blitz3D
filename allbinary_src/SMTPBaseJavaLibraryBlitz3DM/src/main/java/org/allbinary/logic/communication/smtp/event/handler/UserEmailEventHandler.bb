; jpackage org.allbinary.logic.communication.smtp.event.handler
; jclass UserEmailEventHandler extends Object
; jfield UserEmailEventHandler emailVector emailInfo userEmailEventNameData
Global UserEmailEventHandler__sinit% = 0
Function UserEmailEventHandler__clinit%()
    If (UserEmailEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventHandler__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserEmailEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserEmailEventHandler__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventHandler__initFields(this)
    UserEmailEventHandler__uset_emailVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventHandler__new_0%()
    Local this%
    UserEmailEventHandler__clinit()
    this = jnew(jcid_UserEmailEventHandler, jsize_UserEmailEventHandler)
    UserEmailEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventHandler__m_receiveEmailInfo_2__pOO%(this%, p_userEmailEventNameData%, p_emailInfo%)
    Local l_userEmailEventNameData%, l_emailInfo%
    l_userEmailEventNameData = p_userEmailEventNameData
    l_emailInfo = p_emailInfo
    UserEmailEventHandler__uset_userEmailEventNameData(this, l_userEmailEventNameData)
    UserEmailEventHandler__uset_emailInfo(this, l_emailInfo)
    jm_fireEmailEvent_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventHandler__m_addListener_1__pO%(this%, p_vector%)
    Local l_vector%, l_size%, l_index%, jfirst_N68325%, l_userEmailEventListenerInterface%
    l_vector = p_vector
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68325 = 1
    Repeat
        If (Not jfirst_N68325) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68325 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_userEmailEventListenerInterface = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addListener_1__hO(this, l_userEmailEventListenerInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventHandler__m_addListener_1__pO%(this%, p_emailEventListenerInterface%)
    Local l_emailEventListenerInterface%
    l_emailEventListenerInterface = p_emailEventListenerInterface
    jm_add_1__hO(UserEmailEventHandler__uget_emailVector(this), l_emailEventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventHandler__m_removeListener_1__pO%(this%, p_emailEventListenerInterface%)
    Local l_emailEventListenerInterface%
    l_emailEventListenerInterface = p_emailEventListenerInterface
    jm_remove_1__hO(UserEmailEventHandler__uget_emailVector(this), l_emailEventListenerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventHandler__m_fireEmailEvent_0%(this%)
    Local l_emailEvent%, l_size%, l_index%, jfirst_N68826%, l_emailEventListenerInterface%
    l_emailEvent = EmailEvent__new_4(this, UserEmailEventHandler__uget_userEmailEventNameData(this), UserEmailEventHandler__uget_emailInfo(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(UserEmailEventHandler__uget_emailVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68826 = 1
    Repeat
        If (Not jfirst_N68826) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68826 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_emailEventListenerInterface = jm_get_1__hI(UserEmailEventHandler__uget_emailVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_onEmailSendRequest_1__hO(l_emailEventListenerInterface, l_emailEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

