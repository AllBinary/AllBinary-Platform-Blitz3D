; jpackage org.allbinary.device
; jclass OpenGLESGraphicsCompositeFactory extends Object
; jfield OpenGLESGraphicsCompositeFactory openGLESGraphicsFactory
Global OpenGLESGraphicsCompositeFactory__sinit% = 0
Global OpenGLESGraphicsCompositeFactory__sv_instance% = 0
Function OpenGLESGraphicsCompositeFactory__sget_instance%()
    OpenGLESGraphicsCompositeFactory__clinit()
    Return OpenGLESGraphicsCompositeFactory__sv_instance
    Return 0
End Function
Function OpenGLESGraphicsCompositeFactory__sset_instance%(v%)
    OpenGLESGraphicsCompositeFactory__clinit()
    OpenGLESGraphicsCompositeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function OpenGLESGraphicsCompositeFactory__clinit%()
    If (OpenGLESGraphicsCompositeFactory__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESGraphicsCompositeFactory__sinit = 1
    Object__clinit()
    OpenGLESGraphicsCompositeFactory__sv_instance = OpenGLESGraphicsCompositeFactory__new_0()
    Return 0
    Return 0
End Function
Function OpenGLESGraphicsCompositeFactory__initFields%(this%)
    OpenGLESGraphicsCompositeFactory__uset_openGLESGraphicsFactory(this, OpenGLESGraphicsFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESGraphicsCompositeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLESGraphicsCompositeFactory__initFields(this)
    Return 0
End Function
Function OpenGLESGraphicsCompositeFactory__new_0%()
    Local this%
    OpenGLESGraphicsCompositeFactory__clinit()
    this = jnew(jcid_OpenGLESGraphicsCompositeFactory, jsize_OpenGLESGraphicsCompositeFactory)
    OpenGLESGraphicsCompositeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESGraphicsCompositeFactory__s_getInstance_0%()
    OpenGLESGraphicsCompositeFactory__clinit()
    Return OpenGLESGraphicsCompositeFactory__sget_instance()
    Return 0
    Return 0
End Function
Function OpenGLESGraphicsCompositeFactory__m_set_1__pO%(this%, p_openGLESGraphicsFactory%)
    Local l_openGLESGraphicsFactory%
    l_openGLESGraphicsFactory = p_openGLESGraphicsFactory
    OpenGLESGraphicsCompositeFactory__uset_openGLESGraphicsFactory(this, l_openGLESGraphicsFactory)
    Return 0
    Return 0
End Function
Function OpenGLESGraphicsCompositeFactory__m_get_0%(this%)
    Return OpenGLESGraphicsCompositeFactory__uget_openGLESGraphicsFactory(this)
    Return 0
    Return 0
End Function

