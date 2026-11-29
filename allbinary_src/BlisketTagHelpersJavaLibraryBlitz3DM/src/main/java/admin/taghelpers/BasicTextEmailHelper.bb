; jpackage admin.taghelpers
; jclass BasicTextEmailHelper extends TagHelper
; jfield BasicTextEmailHelper abeClientInformation hashMap pageContext
Global BasicTextEmailHelper__sinit% = 0
Function BasicTextEmailHelper__clinit%()
    If (BasicTextEmailHelper__sinit <> 0) Then
        Return 0
    EndIf
    BasicTextEmailHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function BasicTextEmailHelper__initFields%(this%)
    BasicTextEmailHelper__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTextEmailHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTextEmailHelper__initFields(this)
    BasicTextEmailHelper__uset_pageContext(this, l_pageContext)
    BasicTextEmailHelper__uset_hashMap(this, l_hashMap)
    Return 0
    Return 0
End Function
Function BasicTextEmailHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    BasicTextEmailHelper__clinit()
    this = jnew(jcid_BasicTextEmailHelper, jsize_BasicTextEmailHelper)
    BasicTextEmailHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTextEmailHelper__m_send_0%(this%)
    Local l_adminEmailSubject%, l_adminEmailTextBody%, l_adminBasicEmailInfo%, l_adminEmailInfo%
    Local l_adminUserEmailEventHandler%
    l_adminEmailSubject = jm_get_1__hS(BasicTextEmailHelper__uget_hashMap(this), jr_str(jls_c7892ebbb1398866))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_adminEmailTextBody = jm_get_1__hS(BasicTextEmailHelper__uget_hashMap(this), jr_str(jls_ac101b32dda4448c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_adminBasicEmailInfo = AdminEmailInfo__new_2(l_adminEmailSubject, l_adminEmailTextBody)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_adminEmailInfo = EmailInfo__new_1(l_adminBasicEmailInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_adminUserEmailEventHandler = jm_getInstance_2__hOU(AdminUserEmailEventHandlerSingletons__s_getInstance_0(), BasicTextEmailHelper__uget_abeClientInformation(this), UserEmailEventNameData__sget_INSTALLER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_receiveEmailInfo_2__hUO(l_adminUserEmailEventHandler, UserEmailEventNameData__sget_INSTALLER(), l_adminEmailInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_ac101b32dda4448c "Body"
; jstr jls_c7892ebbb1398866 "Subject"

