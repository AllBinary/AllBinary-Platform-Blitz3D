; jpackage org.platform
; jclass OpenGLResources extends Object
Global OpenGLResources__sinit% = 0
Global OpenGLResources__sv_instance% = 0
Function OpenGLResources__sget_instance%()
    OpenGLResources__clinit()
    Return OpenGLResources__sv_instance
    Return 0
End Function
Function OpenGLResources__sset_instance%(v%)
    OpenGLResources__clinit()
    OpenGLResources__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLResources__clinit%()
    If (OpenGLResources__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLResources__sinit = 1
    Object__clinit()
    OpenGLResources__sv_instance = OpenGLResources__new_0()
    Return 0
    Return 0
End Function
Function OpenGLResources__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLResources__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLResources__initFields(this)
    Return 0
End Function
Function OpenGLResources__new_0%()
    Local this%
    OpenGLResources__clinit()
    this = jnew(jcid_OpenGLResources, jsize_OpenGLResources)
    OpenGLResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLResources__s_getInstance_0%()
    OpenGLResources__clinit()
    Return OpenGLResources__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLResources__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function OpenGLResources__m_isExcluded_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLResources__m_getIdentifier_3__pSSS%(this%, p_name%, p_defType%, p_defPackage%)
    Local l_name%, l_defType%, l_defPackage%
    l_name = p_name
    l_defType = p_defType
    l_defPackage = p_defPackage
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLResources__m_openRawResource_1__pI%(this%, p_id%)
    Local l_id%
    l_id = p_id
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLResources__m_openRawResourceFromName_1__pS%(this%, p_resourceName%)
    Local l_resourceName%
    l_resourceName = p_resourceName
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLResources__m_getResourceAsStream_1__pS%(this%, p_resourceName%)
    Local l_resourceName%
    l_resourceName = p_resourceName
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLResources__m_getPackageName_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

