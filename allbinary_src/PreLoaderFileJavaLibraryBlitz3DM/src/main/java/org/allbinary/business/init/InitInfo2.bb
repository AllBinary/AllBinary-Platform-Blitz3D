; jpackage org.allbinary.business.init
; jclass InitInfo2 extends Object
; jfield InitInfo2 directory
Global InitInfo2__sinit% = 0
Global InitInfo2__sv_instance% = 0
Function InitInfo2__sget_instance%()
    InitInfo2__clinit()
    Return InitInfo2__sv_instance
    Return 0
End Function
Function InitInfo2__sset_instance%(v%)
    InitInfo2__clinit()
    InitInfo2__sv_instance = v
    Return v
    Return 0
End Function
Function InitInfo2__clinit%()
    If (InitInfo2__sinit <> 0) Then
        Return 0
    EndIf
    InitInfo2__sinit = 1
    Object__clinit()
    InitInfo2__sv_instance = InitInfo2__new_0()
    Return 0
    Return 0
End Function
Function InitInfo2__initFields%(this%)
    InitInfo2__uset_directory(this, Directory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitInfo2__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InitInfo2__initFields(this)
    Return 0
End Function
Function InitInfo2__new_0%()
    Local this%
    InitInfo2__clinit()
    this = jnew(jcid_InitInfo2, jsize_InitInfo2)
    InitInfo2__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitInfo2__s_getInstance_0%()
    InitInfo2__clinit()
    Return InitInfo2__sget_instance()
    Return 0
    Return 0
End Function
Function InitInfo2__m_isTestHtmlPathValid_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return jm_create_1__hO(InitInfo2__uget_directory(this), l_value)
    Return 0
    Return 0
End Function
Function InitInfo2__m_isMainPathValid_1__pO%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return jm_create_1__hO(InitInfo2__uget_directory(this), l_value)
    Return 0
    Return 0
End Function

