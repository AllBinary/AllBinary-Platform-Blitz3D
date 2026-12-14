; jpackage org.allbinary.image.opengles
; jclass OpenGLESDeviceImageTranslate extends OpenGLESImageTranslate
; jfield OpenGLESDeviceImageTranslate translateX translateY translateX2 translateY2
Global OpenGLESDeviceImageTranslate__sinit% = 0
Function OpenGLESDeviceImageTranslate__clinit%()
    If (OpenGLESDeviceImageTranslate__sinit <> 0) Then
        Return 0
    EndIf
    OpenGLESDeviceImageTranslate__sinit = 1
    OpenGLESImageTranslate__clinit()
    Return 0
    Return 0
End Function
Function OpenGLESDeviceImageTranslate__initFields%(this%)
    OpenGLESDeviceImageTranslate__uset_translateX(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESDeviceImageTranslate__uset_translateY(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESDeviceImageTranslate__uset_translateX2(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OpenGLESDeviceImageTranslate__uset_translateY2(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESDeviceImageTranslate__init_0%(this%)
    OpenGLESImageTranslate__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return OpenGLESDeviceImageTranslate__initFields(this)
    Return 0
End Function
Function OpenGLESDeviceImageTranslate__new_0%()
    Local this%
    OpenGLESDeviceImageTranslate__clinit()
    this = jnew(jcid_OpenGLESDeviceImageTranslate, jsize_OpenGLESDeviceImageTranslate)
    OpenGLESDeviceImageTranslate__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OpenGLESDeviceImageTranslate__m_translate_4__pOODD%(this%, p_gl%, p_openGLESImage%, p_x%, p_y%)
    Local l_gl%, l_openGLESImage%, l_x%, l_y%
    l_gl = p_gl
    l_openGLESImage = p_openGLESImage
    l_x = p_x
    l_y = p_y
    jm_translate_3__hODD__xGL10_float_float(jgetf_imageProcessor(l_openGLESImage), l_gl, jd((jf(OpenGLESDeviceImageTranslate__uget_translateX(this)) + jf((jd((jf(jgetf_scaleX(jgetf_openGLESImageProperties(l_openGLESImage))) * jf(l_x))))))), jd((jf(OpenGLESDeviceImageTranslate__uget_translateY(this)) + jf((jd((jf(jgetf_scaleY(jgetf_openGLESImageProperties(l_openGLESImage))) * jf(l_y))))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OpenGLESDeviceImageTranslate__m_translate2_2__pOO%(this%, p_gl%, p_openGLESImage%)
    Local l_gl%, l_openGLESImage%
    l_gl = p_gl
    l_openGLESImage = p_openGLESImage
    jm_translate_3__hODD__xGL10_float_float(jgetf_imageProcessor(l_openGLESImage), l_gl, OpenGLESDeviceImageTranslate__uget_translateX2(this), OpenGLESDeviceImageTranslate__uget_translateY2(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

