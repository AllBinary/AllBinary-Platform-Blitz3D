; jpackage org.allbinary.logic.communication.log.config.type
; jclass LogConfigType extends Object
; jfield LogConfigType name description
Global LogConfigType__sinit% = 0
Function LogConfigType__clinit%()
    If (LogConfigType__sinit <> 0) Then
        Return 0
    EndIf
    LogConfigType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LogConfigType__initFields%(this%)
    Return 0
    Return 0
End Function
Function LogConfigType__init_2%(this%, p_name%, p_description%)
    Local l_name%, l_description%
    l_name = p_name
    l_description = p_description
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogConfigType__initFields(this)
    LogConfigType__uset_name(this, l_name)
    LogConfigType__uset_description(this, l_description)
    Return 0
    Return 0
End Function
Function LogConfigType__new_2%(p_name%, p_description%)
    Local this%
    LogConfigType__clinit()
    this = jnew(jcid_LogConfigType, jsize_LogConfigType)
    LogConfigType__init_2(this, p_name, p_description)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogConfigType__m_getName_0%(this%)
    Return LogConfigType__uget_name(this)
    Return 0
    Return 0
End Function
Function LogConfigType__m_getDescription_0%(this%)
    Return LogConfigType__uget_description(this)
    Return 0
    Return 0
End Function
Function LogConfigType__m_setName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    LogConfigType__uset_name(this, l_value)
    Return 0
    Return 0
End Function
Function LogConfigType__m_setDescription_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    LogConfigType__uset_description(this, l_value)
    Return 0
    Return 0
End Function

