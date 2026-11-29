; jpackage org.allbinary.logic.communication.smtp.event
; jclass EmailEvent extends EventObject
; jfield EmailEvent emailInfo userEmailEventNameData attempts
Global EmailEvent__sinit% = 0
Function EmailEvent__clinit%()
    If (EmailEvent__sinit <> 0) Then
        Return 0
    EndIf
    EmailEvent__sinit = 1
    EventObject__clinit()
    Return 0
    Return 0
End Function
Function EmailEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function EmailEvent__init_4%(this%, p_emailEventHandler%, p_userEmailEventNameData%, p_emailInfo%, p_attempts%)
    Local l_emailEventHandler%, l_userEmailEventNameData%, l_emailInfo%, l_attempts%
    l_emailEventHandler = p_emailEventHandler
    l_userEmailEventNameData = p_userEmailEventNameData
    l_emailInfo = p_emailInfo
    l_attempts = p_attempts
    EventObject__init_1(this, l_emailEventHandler)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailEvent__initFields(this)
    EmailEvent__uset_userEmailEventNameData(this, l_userEmailEventNameData)
    EmailEvent__uset_emailInfo(this, l_emailInfo)
    Return 0
    Return 0
End Function
Function EmailEvent__new_4%(p_emailEventHandler%, p_userEmailEventNameData%, p_emailInfo%, p_attempts%)
    Local this%
    EmailEvent__clinit()
    this = jnew(jcid_EmailEvent, jsize_EmailEvent)
    EmailEvent__init_4(this, p_emailEventHandler, p_userEmailEventNameData, p_emailInfo, p_attempts)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmailEvent__m_getEmailInfo_0%(this%)
    Return EmailEvent__uget_emailInfo(this)
    Return 0
    Return 0
End Function
Function EmailEvent__m_getAttempts_0%(this%)
    Return EmailEvent__uget_attempts(this)
    Return 0
    Return 0
End Function
Function EmailEvent__m_setAttempts_1__pI%(this%, p_attempts%)
    Local l_attempts%
    l_attempts = p_attempts
    EmailEvent__uset_attempts(this, l_attempts)
    Return 0
    Return 0
End Function
Function EmailEvent__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_e35e491649006ad2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_296b258c1ed108ce))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(EmailEvent__uget_userEmailEventNameData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getEmailInfo_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_0ddd8d3917ce447e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getAttempts_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_0ddd8d3917ce447e "~000ANumber of Attempts: "
; jstr jls_296b258c1ed108ce "Event Name: "
; jstr jls_e35e491649006ad2 "EmailEvent Log: ~000A"

