; jpackage org.allbinary.image.opengles
; jclass OpenGLImageSpecificFactory extends Object
; jfield OpenGLImageSpecificFactory imageFactory updating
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
    OpenGLImageSpecificFactory__uset_imageFactory(this, OpenGLImageFactory__sget_NULL_OPENGL_IMAGE_FACTORY())
    If (jexc <> 0) Then
        Return 0
    EndIf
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
Function OpenGLImageSpecificFactory__m_setImageFactory_1__pO%(this%, p_imageFactory%)
    Local l_imageFactory%
    l_imageFactory = p_imageFactory
    OpenGLImageSpecificFactory__uset_imageFactory(this, l_imageFactory)
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_f6ee2e37d12df1f7)), jm_toString_1__hO(StringUtil__s_getInstance_0(), OpenGLImageSpecificFactory__uget_imageFactory(this)))), this, jr_str(jls_75099b4de20dab88))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLImageSpecificFactory__m_getImageFactory_0%(this%)
    Return OpenGLImageSpecificFactory__uget_imageFactory(this)
    Return 0
    Return 0
End Function
; jstr jls_75099b4de20dab88 "setImageFactory"
; jstr jls_f6ee2e37d12df1f7 "Selected Image Factory: "

