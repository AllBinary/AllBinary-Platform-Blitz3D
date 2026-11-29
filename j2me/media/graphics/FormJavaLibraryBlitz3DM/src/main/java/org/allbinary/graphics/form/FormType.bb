; jpackage org.allbinary.graphics.form
; jclass FormType extends Object
; jfield FormType name
Global FormType__sinit% = 0
Function FormType__clinit%()
    If (FormType__sinit <> 0) Then
        Return 0
    EndIf
    FormType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FormType__initFields%(this%)
    Return 0
    Return 0
End Function
Function FormType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormType__initFields(this)
    FormType__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function FormType__new_1%(p_name%)
    Local this%
    FormType__clinit()
    this = jnew(jcid_FormType, jsize_FormType)
    FormType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FormType__m_toString_0%(this%)
    Return FormType__uget_name(this)
    Return 0
    Return 0
End Function

