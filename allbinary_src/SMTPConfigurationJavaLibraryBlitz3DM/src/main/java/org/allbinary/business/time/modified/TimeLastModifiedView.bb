; jpackage org.allbinary.business.time.modified
; jclass TimeLastModifiedView extends Object implements DomNodeInterface
; jfield TimeLastModifiedView timeLastModified
Global TimeLastModifiedView__sinit% = 0
Function TimeLastModifiedView__clinit%()
    If (TimeLastModifiedView__sinit <> 0) Then
        Return 0
    EndIf
    TimeLastModifiedView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TimeLastModifiedView__initFields%(this%)
    Return 0
    Return 0
End Function
Function TimeLastModifiedView__init_1%(this%, p_timeLastModified%)
    Local l_timeLastModified%
    l_timeLastModified = p_timeLastModified
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeLastModifiedView__initFields(this)
    jm_setTimeLastModified_1__hO(this, l_timeLastModified)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeLastModifiedView__new_1%(p_timeLastModified%)
    Local this%
    TimeLastModifiedView__clinit()
    this = jnew(jcid_TimeLastModifiedView, jsize_TimeLastModifiedView)
    TimeLastModifiedView__init_1(this, p_timeLastModified)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeLastModifiedView__init_b_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeLastModifiedView__initFields(this)
    jm_setTimeLastModified_1__hO(this, TimeLastModified__new_1(DomNodeHelper__s_getTextNodeValue_1__hO(l_node)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeLastModifiedView__new_b_1%(p_node%)
    Local this%
    TimeLastModifiedView__clinit()
    this = jnew(jcid_TimeLastModifiedView, jsize_TimeLastModifiedView)
    TimeLastModifiedView__init_b_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeLastModifiedView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return ModDomHelper__s_createTextNode_3__hOSS(l_document, jgetf_TIMECREATED(EntryData__s_getInstance_0()), jm_toString_0(jm_getTimeLastModified_0(this)))
    Return 0
    Return 0
End Function
Function TimeLastModifiedView__m_getTimeLastModified_0%(this%)
    Return TimeLastModifiedView__uget_timeLastModified(this)
    Return 0
    Return 0
End Function
Function TimeLastModifiedView__m_setTimeLastModified_1__pO%(this%, p_timeLastModified%)
    Local l_timeLastModified%
    l_timeLastModified = p_timeLastModified
    TimeLastModifiedView__uset_timeLastModified(this, l_timeLastModified)
    Return 0
    Return 0
End Function

