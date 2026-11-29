; jpackage org.allbinary.image.opengles
; jclass OpenGLStrings extends Object
; jfield OpenGLStrings GL_ERROR_LABEL SET
Global OpenGLStrings__sinit% = 0
Global OpenGLStrings__sv_instance% = 0
Function OpenGLStrings__sget_instance%()
    OpenGLStrings__clinit()
    Return OpenGLStrings__sv_instance
    Return 0
End Function
Function OpenGLStrings__sset_instance%(v%)
    OpenGLStrings__clinit()
    OpenGLStrings__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLStrings__clinit%()
    If (OpenGLStrings__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLStrings__sinit = 1
    Object__clinit()
    OpenGLStrings__sv_instance = OpenGLStrings__new_0()
    Return 0
    Return 0
End Function
Function OpenGLStrings__initFields%(this%)
    OpenGLStrings__uset_GL_ERROR_LABEL(this, jr_str(jls_36e3f0e78730b71a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLStrings__uset_SET(this, jr_str(jls_839b26ed39eb52ad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLStrings__initFields(this)
    Return 0
End Function
Function OpenGLStrings__new_0%()
    Local this%
    OpenGLStrings__clinit()
    this = jnew(jcid_OpenGLStrings, jsize_OpenGLStrings)
    OpenGLStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLStrings__s_getInstance_0%()
    OpenGLStrings__clinit()
    Return OpenGLStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_36e3f0e78730b71a "GLError: "
; jstr jls_839b26ed39eb52ad "set(GL10)"

