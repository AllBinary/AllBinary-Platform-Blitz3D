; jpackage org.allbinary.logic.system.hardware.components
; jclass Component extends Object
; jfield Component name
Global Component__sinit% = 0
Function Component__clinit%()
    If (Component__sinit <> 0) Then
        Return 0
    EndIf
    Component__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Component__initFields%(this%)
    Return 0
    Return 0
End Function
Function Component__init_1%(this%, p_componentName%)
    Local l_componentName%
    l_componentName = p_componentName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Component__initFields(this)
    Component__uset_name(this, l_componentName)
    Return 0
    Return 0
End Function
Function Component__new_1%(p_componentName%)
    Local this%
    Component__clinit()
    this = jnew(jcid_Component, jsize_Component)
    Component__init_1(this, p_componentName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Component__m_toString_0%(this%)
    Return Component__uget_name(this)
    Return 0
    Return 0
End Function

