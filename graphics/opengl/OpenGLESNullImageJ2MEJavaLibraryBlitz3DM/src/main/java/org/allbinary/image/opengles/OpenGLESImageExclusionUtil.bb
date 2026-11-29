; jpackage org.allbinary.image.opengles
; jclass OpenGLESImageExclusionUtil extends Object
; jfield OpenGLESImageExclusionUtil list
Global OpenGLESImageExclusionUtil__sinit% = 0
Global OpenGLESImageExclusionUtil__sv_instance% = 0
Function OpenGLESImageExclusionUtil__sget_instance%()
    OpenGLESImageExclusionUtil__clinit()
    Return OpenGLESImageExclusionUtil__sv_instance
    Return 0
End Function
Function OpenGLESImageExclusionUtil__sset_instance%(v%)
    OpenGLESImageExclusionUtil__clinit()
    OpenGLESImageExclusionUtil__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLESImageExclusionUtil__clinit%()
    If (OpenGLESImageExclusionUtil__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESImageExclusionUtil__sinit = 1
    Object__clinit()
    OpenGLESImageExclusionUtil__sv_instance = OpenGLESImageExclusionUtil__new_0()
    Return 0
    Return 0
End Function
Function OpenGLESImageExclusionUtil__initFields%(this%)
    OpenGLESImageExclusionUtil__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESImageExclusionUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLESImageExclusionUtil__initFields(this)
    Return 0
End Function
Function OpenGLESImageExclusionUtil__new_0%()
    Local this%
    OpenGLESImageExclusionUtil__clinit()
    this = jnew(jcid_OpenGLESImageExclusionUtil, jsize_OpenGLESImageExclusionUtil)
    OpenGLESImageExclusionUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESImageExclusionUtil__s_getInstance_0%()
    OpenGLESImageExclusionUtil__clinit()
    Return OpenGLESImageExclusionUtil__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLESImageExclusionUtil__m_isCustomScaling_1__pO%(this%, p_image%)
    Local l_image%
    l_image = p_image
    Return 0
    Return 0
    Return 0
End Function

