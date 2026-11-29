; jpackage org.allbinary.logic.communication.log.config.type
; jclass LogConfigType extends Object
; jfield LogConfigType logUtil name description
Global LogConfigType__sinit% = 0
Global LogConfigType__sv_availableLogConfigTypes% = 0
Function LogConfigType__sget_availableLogConfigTypes%()
    LogConfigType__clinit()
    Return LogConfigType__sv_availableLogConfigTypes
    Return 0
End Function
Function LogConfigType__sset_availableLogConfigTypes%(v%)
    LogConfigType__clinit()
    LogConfigType__sv_availableLogConfigTypes = v
    Return v
    Return 0
End Function
Function LogConfigType__clinit%()
    If (LogConfigType__sinit <> 0) Then
        Return 0
    EndIf
    LogConfigType__sinit = 1
    Object__clinit()
    LogConfigType__sv_availableLogConfigTypes = BasicArrayListD__new_0()
    Return 0
    Return 0
End Function
Function LogConfigType__initFields%(this%)
    LogConfigType__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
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
    jm_add_1__hO(LogConfigType__sget_availableLogConfigTypes(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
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

