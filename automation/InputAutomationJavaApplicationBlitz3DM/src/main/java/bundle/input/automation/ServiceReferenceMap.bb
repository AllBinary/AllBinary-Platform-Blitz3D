; jpackage bundle.input.automation
; jclass ServiceReferenceMap extends Object implements Map
; jfield ServiceReferenceMap serviceReference
Global ServiceReferenceMap__sinit% = 0
Function ServiceReferenceMap__clinit%()
    If (ServiceReferenceMap__sinit <> 0) Then
        Return 0
    EndIf
    ServiceReferenceMap__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__initFields%(this%)
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__init_1%(this%, p_serviceReference%)
    Local l_serviceReference%
    l_serviceReference = p_serviceReference
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ServiceReferenceMap__initFields(this)
    ServiceReferenceMap__uset_serviceReference(this, l_serviceReference)
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__new_1%(p_serviceReference%)
    Local this%
    ServiceReferenceMap__clinit()
    this = jnew(jcid_ServiceReferenceMap, jsize_ServiceReferenceMap)
    ServiceReferenceMap__init_1(this, p_serviceReference)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ServiceReferenceMap__m_size_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__m_isEmpty_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__m_containsKey_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return 0
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__m_containsValue_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__m_get_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return jm_getProperty_1__hO(ServiceReferenceMap__uget_serviceReference(this), l_key)
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__m_put_2__pOO%(this%, p_key%, p_value%)
    Local l_key%, l_value%
    l_key = p_key
    l_value = p_value
    Return 0
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__m_remove_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return 0
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__m_putAll_1__pO%(this%, p_m%)
    Local l_m%
    l_m = p_m
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__m_clear_0%(this%)
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__m_keySet_0%(this%)
    Local l_keyStringArray%
    l_keyStringArray = jm_getPropertyKeys_0(ServiceReferenceMap__uget_serviceReference(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__m_values_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__m_entrySet_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ServiceReferenceMap__s_toString_1__pO%(p_map%)
    Local l_map%, l_stringBuffer%
    ServiceReferenceMap__clinit()
    l_map = p_map
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function

