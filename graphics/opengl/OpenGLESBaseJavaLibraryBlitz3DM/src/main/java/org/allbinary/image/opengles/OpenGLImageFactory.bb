; jpackage org.allbinary.image.opengles
; jclass OpenGLImageFactory extends Object
Global OpenGLImageFactory__sinit% = 0
Global OpenGLImageFactory__sv_NULL_OPENGL_IMAGE_FACTORY% = 0
Function OpenGLImageFactory__sget_NULL_OPENGL_IMAGE_FACTORY%()
    OpenGLImageFactory__clinit()
    Return OpenGLImageFactory__sv_NULL_OPENGL_IMAGE_FACTORY
    Return 0
End Function
Function OpenGLImageFactory__sset_NULL_OPENGL_IMAGE_FACTORY%(v%)
    OpenGLImageFactory__clinit()
    OpenGLImageFactory__sv_NULL_OPENGL_IMAGE_FACTORY = v
    Return v
    Return 0
End Function
Function OpenGLImageFactory__clinit%()
    If (OpenGLImageFactory__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLImageFactory__sinit = 1
    Object__clinit()
    OpenGLImageFactory__sv_NULL_OPENGL_IMAGE_FACTORY = OpenGLImageFactory__new_0()
    Return 0
    Return 0
End Function
Function OpenGLImageFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OpenGLImageFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLImageFactory__initFields(this)
    Return 0
End Function
Function OpenGLImageFactory__new_0%()
    Local this%
    OpenGLImageFactory__clinit()
    this = jnew(jcid_OpenGLImageFactory, jsize_OpenGLImageFactory)
    OpenGLImageFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLImageFactory__m_getInstance_3__pOOO%(this%, p_image%, p_bitmapFactory%, p_textureFactory%)
    Local l_image%, l_bitmapFactory%, l_textureFactory%
    l_image = p_image
    l_bitmapFactory = p_bitmapFactory
    l_textureFactory = p_textureFactory
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

