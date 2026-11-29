; jpackage org.allbinary.animation
; jclass ShapeType extends Object
; jfield ShapeType name
Global ShapeType__sinit% = 0
Function ShapeType__clinit%()
    If (ShapeType__sinit <> 0) Then
        Return 0
    EndIf
    ShapeType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ShapeType__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShapeType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShapeType__initFields(this)
    ShapeType__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function ShapeType__new_1%(p_name%)
    Local this%
    ShapeType__clinit()
    this = jnew(jcid_ShapeType, jsize_ShapeType)
    ShapeType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShapeType__m_getName_0%(this%)
    Return ShapeType__uget_name(this)
    Return 0
    Return 0
End Function

