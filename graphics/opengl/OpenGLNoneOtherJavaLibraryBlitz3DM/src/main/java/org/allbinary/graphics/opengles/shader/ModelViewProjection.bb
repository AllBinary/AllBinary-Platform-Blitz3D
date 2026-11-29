; jpackage org.allbinary.graphics.opengles.shader
; jclass ModelViewProjection extends Object
Global ModelViewProjection__sinit% = 0
Global ModelViewProjection__sv_instance% = 0
Function ModelViewProjection__sget_instance%()
    ModelViewProjection__clinit()
    Return ModelViewProjection__sv_instance
    Return 0
End Function
Function ModelViewProjection__sset_instance%(v%)
    ModelViewProjection__clinit()
    ModelViewProjection__sv_instance = v
    Return v
    Return 0
End Function
Function ModelViewProjection__clinit%()
    If (ModelViewProjection__sinit <> 0) Then
        Return 0
    EndIf
    ModelViewProjection__sinit = 1
    Object__clinit()
    ModelViewProjection__sv_instance = ModelViewProjection__new_0()
    Return 0
    Return 0
End Function
Function ModelViewProjection__initFields%(this%)
    Return 0
    Return 0
End Function
Function ModelViewProjection__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ModelViewProjection__initFields(this)
    Return 0
End Function
Function ModelViewProjection__new_0%()
    Local this%
    ModelViewProjection__clinit()
    this = jnew(jcid_ModelViewProjection, jsize_ModelViewProjection)
    ModelViewProjection__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ModelViewProjection__s_getInstance_0%()
    ModelViewProjection__clinit()
    Return ModelViewProjection__sget_instance()
    Return 0
    Return 0
End Function
Function ModelViewProjection__m_get_0%(this%)
    Return jgetf_NULL_FLOAT_ARRAY(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

