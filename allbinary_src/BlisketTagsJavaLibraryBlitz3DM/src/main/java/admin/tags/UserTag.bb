; jpackage admin.tags
; jclass UserTag extends TableTag
; jfield UserTag role enable
Global UserTag__sinit% = 0
Function UserTag__clinit%()
    If (UserTag__sinit <> 0) Then
        Return 0
    EndIf
    UserTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function UserTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, UserHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, UserHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserTag__new_0%()
    Local this%
    UserTag__clinit()
    this = jnew(jcid_UserTag, jsize_UserTag)
    UserTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserTag__m_setRole_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    UserTag__uset_role(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), UserRoleData__sget_NAME(), UserTag__uget_role(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserTag__m_setEnable_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    UserTag__uset_enable(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), jgetf_ENABLE(EntryData__s_getInstance_0()), UserTag__uget_enable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_isEnabled_0(this) <> 0) Then
            Return TableTag__m_doStartTag_0(this)
        EndIf
        Return UserTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(UserTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return UserTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

