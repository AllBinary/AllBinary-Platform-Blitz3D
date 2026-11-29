; jpackage org.allbinary.business.time.created
; jclass TimeCreatedView extends Object implements DomNodeInterface
; jfield TimeCreatedView timeCreated
Global TimeCreatedView__sinit% = 0
Function TimeCreatedView__clinit%()
    If (TimeCreatedView__sinit <> 0) Then
        Return 0
    EndIf
    TimeCreatedView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TimeCreatedView__initFields%(this%)
    Return 0
    Return 0
End Function
Function TimeCreatedView__init_1%(this%, p_timeCreated%)
    Local l_timeCreated%
    l_timeCreated = p_timeCreated
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeCreatedView__initFields(this)
    jm_setTimeCreated_1__hO(this, l_timeCreated)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeCreatedView__new_1%(p_timeCreated%)
    Local this%
    TimeCreatedView__clinit()
    this = jnew(jcid_TimeCreatedView, jsize_TimeCreatedView)
    TimeCreatedView__init_1(this, p_timeCreated)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeCreatedView__init_b_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeCreatedView__initFields(this)
    jm_setTimeCreated_1__hO(this, TimeCreated__new_1(DomNodeHelper__s_getTextNodeValue_1__hO(l_node)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeCreatedView__new_b_1%(p_node%)
    Local this%
    TimeCreatedView__clinit()
    this = jnew(jcid_TimeCreatedView, jsize_TimeCreatedView)
    TimeCreatedView__init_b_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeCreatedView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return ModDomHelper__s_createTextNode_3__hOSS(l_document, jgetf_TIMECREATED(EntryData__s_getInstance_0()), jm_toString_0(jm_getTimeCreated_0(this)))
    Return 0
    Return 0
End Function
Function TimeCreatedView__m_getTimeCreated_0%(this%)
    Return TimeCreatedView__uget_timeCreated(this)
    Return 0
    Return 0
End Function
Function TimeCreatedView__m_setTimeCreated_1__pO%(this%, p_timeCreated%)
    Local l_timeCreated%
    l_timeCreated = p_timeCreated
    TimeCreatedView__uset_timeCreated(this, l_timeCreated)
    Return 0
    Return 0
End Function

