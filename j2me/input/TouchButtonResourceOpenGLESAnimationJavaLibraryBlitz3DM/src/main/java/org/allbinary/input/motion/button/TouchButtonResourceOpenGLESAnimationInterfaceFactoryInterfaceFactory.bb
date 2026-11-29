; jpackage org.allbinary.input.motion.button
; jclass TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory extends TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory
Global TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__sinit% = 0
Function TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__clinit%()
    If (TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__sinit = 1
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__clinit()
    Return 0
    Return 0
End Function
Function TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__init_0%(this%)
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__init_1(this, jr_str(jls_f1a2e73964028d60))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__new_0%()
    Local this%
    TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__clinit()
    this = jnew(jcid_TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory, jsize_TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory)
    TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__m_init_1__pI%(this%, p_level%)
    Local l_level%
    l_level = p_level
    TouchButtonResourceAnimationInterfaceFactoryInterfaceFactory__m_initImageCache_2__hUI(this, OpenGLImageCacheFactory__s_getInstance_0(), l_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonResourceOpenGLESAnimationInterfaceFactoryInterfaceFactory__m_isFeature_0%(this%)
    If (jm_isDefault_1__hU(Features__s_getInstance_0(), jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) <> 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_f1a2e73964028d60 "OpenGL TouchButton Animations"

