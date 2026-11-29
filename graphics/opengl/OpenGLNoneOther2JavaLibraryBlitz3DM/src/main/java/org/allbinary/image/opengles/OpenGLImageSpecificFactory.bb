; jpackage org.allbinary.image.opengles
; jclass OpenGLImageSpecificFactory extends Object
; jfield OpenGLImageSpecificFactory updating
Global OpenGLImageSpecificFactory__sinit% = 0
Global OpenGLImageSpecificFactory__sv_instance% = 0
Function OpenGLImageSpecificFactory__sget_instance%()
    OpenGLImageSpecificFactory__clinit()
    Return OpenGLImageSpecificFactory__sv_instance
    Return 0
End Function
Function OpenGLImageSpecificFactory__sset_instance%(v%)
    OpenGLImageSpecificFactory__clinit()
    OpenGLImageSpecificFactory__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLImageSpecificFactory__clinit%()
    If (OpenGLImageSpecificFactory__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLImageSpecificFactory__sinit = 1
    Object__clinit()
    OpenGLImageSpecificFactory__sv_instance = OpenGLImageSpecificFactory__new_0()
    Return 0
    Return 0
End Function
Function OpenGLImageSpecificFactory__initFields%(this%)
    OpenGLImageSpecificFactory__uset_updating(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLImageSpecificFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLImageSpecificFactory__initFields(this)
    Return 0
End Function
Function OpenGLImageSpecificFactory__new_0%()
    Local this%
    OpenGLImageSpecificFactory__clinit()
    this = jnew(jcid_OpenGLImageSpecificFactory, jsize_OpenGLImageSpecificFactory)
    OpenGLImageSpecificFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLImageSpecificFactory__s_getInstance_0%()
    OpenGLImageSpecificFactory__clinit()
    Return OpenGLImageSpecificFactory__sget_instance()
    Return 0
    Return 0
End Function

